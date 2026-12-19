# POS System — Full Stack

A full-stack point-of-sale web application for a shop or restaurant. A cashier can log in securely, manage products, build an order by searching or entering a barcode, save the invoice, and browse past orders.

**Backend:** Java 17, Spring Boot, Spring Security, JWT, Spring Data JPA, MySQL  
**Frontend:** Angular, TypeScript, RxJS

## Features

- JWT-based cashier login with BCrypt-hashed passwords
- Product management: add, search, and delete products
- Barcode lookup for quickly adding products to an order
- Cart with quantity controls and live order totals
- Save orders and browse order history with item details
- Layered backend architecture: Controller, Service, Repository, Entity, and DTO layers


## Stack

**Backend (`pos/`)**

- Java 17, Spring Boot 4.2.0 (Maven parent), packaged as a WAR
- Spring Web MVC, Spring Data JPA (Hibernate), Spring Security
- MySQL (`mysql-connector-j`), Lombok, JJWT 0.13.0 for the tokens
- Maven wrapper included (`mvnw`, `mvnw.cmd`)

**Front end (`posfrontend/`)**

- Angular 14.2, TypeScript 4.7, RxJS 7.5
- Angular Router, `HttpClient`, `FormsModule`; no UI library, plain CSS
- Node 14, 16 or 18 (the project pins `@types/node` to 16)

## Folder layout

```
POS-System-FullStack/
├── POS_JWT_Proof_of_Concept-3efcd25b.pdf   JWT proof of concept
├── pos/                                    Spring Boot backend
│   ├── pom.xml
│   ├── mvnw, mvnw.cmd
│   ├── src/main/resources/application.properties
│   └── src/main/java/com/saad/pos/
│       ├── PosApplication.java
│       ├── Controller/   REST controllers (Auth, Product, Order, Salse)
│       ├── Service/      business logic, JwtService, PosUserDetailsService
│       ├── Repository/   Spring Data JPA repositories
│       ├── Entity/       JPA entities (the tables)
│       ├── DTO/          request and response objects
│       └── config/       SecurityConfig, JwtFilter, CorsConfig, PasswordConfig, CashierSeed
└── posfrontend/                            Angular front end
    ├── package.json, angular.json
    └── src/app/
        ├── app.module.ts, app-routing.module.ts
        ├── app.component.html            top nav bar + router outlet
        ├── services/api.service.ts       every HTTP call to the backend
        ├── models/                       Product, Order, OrderDetails interfaces
        ├── login/
        ├── products/
        ├── new-order/
        └── orders/
```

## Run the backend

1. Start MySQL on port **3307** and create the database:

   ```sql
   CREATE DATABASE saad_pos;
   ```

2. The connection settings are in `pos/src/main/resources/application.properties`: `jdbc:mysql://localhost:3307/saad_pos`, user `root`, no password. Hibernate creates or updates the tables on start (`spring.jpa.hibernate.ddl-auto=update`).

3. Run it:

   ```bash
   cd pos
   ./mvnw spring-boot:run
   ```

   On Windows: `mvnw.cmd spring-boot:run`. The API listens on `http://localhost:8080`.

## Run the front end

```bash
cd posfrontend
npm install
npm start
```

`npm start` runs `ng serve`; open `http://localhost:4200`. The API base URL is set in `src/app/services/api.service.ts` (`http://localhost:8080`), and the backend CORS config allows exactly `http://localhost:4200`.

## Login and users

Users are rows in the `users` table (`user_id`, `username`, `passwordHash`), and the password is stored as a BCrypt hash.

`config/CashierSeed` creates a user named `cashier` when the app runs with the `local` profile and the environment variable `POS_TEST_PASSWORD` set:

```bash
POS_TEST_PASSWORD=yourpassword ./mvnw spring-boot:run -Dspring-boot.run.profiles=local
```

Otherwise insert a user row yourself with the BCrypt hash of the password you want.

`application.properties` still carries the `spring.security.user.*` entries from the earlier HTTP Basic setup. HTTP Basic is disabled in `SecurityConfig`, so the app does not use them to log in.

## The front end, page by page

The nav bar (`app.component.html`) sits above every page and has three links: **Products**, **New Order**, **Orders**. They are plain router links; the bar itself sends no requests.

### `/login` — `LoginComponent`

| Control | What it does | Request |
| --- | --- | --- |
| **Username** text field | Bound to `username` | – |
| **Password** password field | Bound to `password` | – |
| **Log in** button | Checks that both fields are filled, then calls the API. The button shows "Signing in..." and is disabled while the call runs | `POST /api/auth/login` with `{username, password}` |

On a 200 the token (plain text) is stored in `sessionStorage` under `token`, the password field is cleared, and the app navigates to `/products`. A 401 shows "Wrong username or password."; any other error shows "Could not sign in. Try again."; an empty field shows "Enter your username and password." with no request.

The right half of the page is a static brand panel (the POS logo, "Point of Sale Cashier System" and the three page names). It has no controls.

### `/products` — `ProductsComponent`

Loads once on open with `GET /products/allproducts`.

| Control | What it does | Request |
| --- | --- | --- |
| **Search by name or barcode...** box in the header | Filters the products already loaded, in the browser: case-insensitive match on `product_name` or on `barcode`. It does not call the API | – |
| **Product name** field (add form) | New product name | – |
| **Price** number field (add form) | New product price | – |
| **Barcode** field (add form) | New product barcode | – |
| **Image link** field (add form) | Image URL for the product card | – |
| **Add** button (submit of the add form) | Sends the four fields, then appends the saved product to the grid and clears the form | `POST /products/adduser` with `{product_name, product_price, barcode, imgurl}` |
| **Delete** button on each card | Deletes that product and reloads the whole list | `DELETE /products/deleteproduct/{product_id}`, then `GET /products/allproducts` |

Each product card shows the image (or "No image" when `imgurl` is empty), the name, the price with a `$` sign, the barcode, and the Delete button. Deleting a product that appears in an existing order fails, because `salse.product_id` references it.

### `/new-order` — `NewOrderComponent` (the cashier screen)

Loads once on open with `GET /products/allproducts`. If the call fails the page shows "Could not load products. Make sure the backend is running."

| Control | What it does | Request |
| --- | --- | --- |
| **Search products by name** field | Filters the loaded product cards on every keystroke, by name | – |
| **Scan or type barcode** field | Pressing Enter looks the typed barcode up in the loaded products. Found: the product goes into the cart and the field is cleared. Not found: "No product with barcode ..." | – |
| **Add** button on a product card | Adds the product to the cart, or raises its quantity by one if it is already there | – |
| **-** button on a cart line | Lowers the quantity by one; on a quantity of 1 it removes the line | – |
| **+** button on a cart line | Raises the quantity by one | – |
| **Save Order** button | Disabled while the cart is empty or the save is running. Sends one line per unit and then clears the cart | `POST /orders/saveorder` with `[{product_id, productprice}, ...]` and `Authorization: Bearer <token>` from `sessionStorage` |

The cart panel shows the item count, each line's total, and the order total, all in EGP. After a successful save it shows "Order #n saved. Total ..."; on failure, "Could not save the order."

### `/orders` — `OrdersComponent`

Loads once on open with `GET /orders/getallorders`. The header shows the number of orders.

| Control | What it does | Request |
| --- | --- | --- |
| **Order #n** row in the left list (each row is a button) | Loads that order's details into the right panel and highlights the row | `GET /orders/getordersbyid?order_id=n` |

The right panel shows the order id, the total, and a table with Product / Price / Qty / Total plus a footer total. The lines are grouped by product name and the quantity is counted in the browser, because `getordersbyid` returns one entry per unit. When nothing is selected it says "Select an order to see its items."

## API endpoints

### Auth — `AuthController`, `/api/auth`

| Method | Path | Body | Returns |
| --- | --- | --- | --- |
| POST | `/api/auth/login` | `{"username": "...", "password": "..."}` | 200 with the JWT as plain text; 400 `MISSING CREDENTIALS` if the username or password is missing; 401 `BAD CREDENTIALS` |

### Products — `ProductController`, `/products`

Product JSON fields: `product_id`, `product_name`, `product_price`, `barcode`, `imgurl`.

| Method | Path | Body | Returns |
| --- | --- | --- | --- |
| POST | `/products/adduser` | product JSON | the saved product |
| GET | `/products/allproducts` | – | all products |
| GET | `/products/getbypage?pagenumber=0&pagesize=5` | – | one page of products (`Page<ProductEntity>`: `content`, `totalElements`, `totalPages`, ...). Defaults are page 0, size 5 |
| GET | `/products/getproductbyBarcode?barcode=...` | – | the product, or `null` |
| GET | `/products/getbyproductid/{product_id}` | – | the product, or `null` |
| PATCH | `/products/update/{product_id}` | product JSON | the updated product; 404 if the id does not exist |
| DELETE | `/products/deleteproduct/{product_id}` | – | 204; 404 if the id does not exist |
| DELETE | `/products/deleteproduct2?product_id=...` | – | see Known limitations |

### Orders — `OrderController`, `/orders`

| Method | Path | Body | Returns |
| --- | --- | --- | --- |
| POST | `/orders/saveorder` | `[{"product_id": 1, "productprice": 25.0}, ...]` | the saved order (`order_id`, `total`). **Needs the JWT** |
| GET | `/orders/getallorders` | – | all orders |
| GET | `/orders/getordersbyid?order_id=1` | – | `{"orderId": 1, "total": 25.0, "items": [{"productName": "...", "price": 25.0}]}` |

One item in the `saveorder` body is one unit: the front end sends the same product once per quantity. The order is saved by `SalseService.salseSalse`, which creates the order row and one `salse` row per item inside one transaction.

### Sales — `SalseController`, `/salse`

| Method | Path | Body | Returns |
| --- | --- | --- | --- |
| GET | `/salse/getallsales` | – | every row of the `salse` table |

## Tables

- `products` — `product_id`, `product_name`, `product_price`, `barcode`, `imgurl`
- `orders` — `order_id`, `total`
- `salse` — `salse_id`, `product_id`, `order_id`, `created_date`; one row per product in an order, so it joins `orders` and `products`
- `users` — `user_id`, `username` (unique), `passwordHash`

## How authentication works

1. `AuthController.login` looks the username up in the `users` table, checks the password with `BCryptPasswordEncoder.matches` and returns a token from `JwtService`. A wrong username or password gives 401.
2. `JwtService` builds the token with the username as subject, an issue time and a 30 minute expiry, signed with an HMAC-SHA key made of 32 random bytes generated when the app starts. A restart therefore invalidates the tokens issued before it.
3. `config/JwtFilter` runs once per request. On `Authorization: Bearer <token>` it verifies the signature, loads the user through `PosUserDetailsService` and puts the authentication in the `SecurityContext`. A bad token only clears the context; the request continues and gets rejected later if the route needs a login.
4. `config/SecurityConfig` sets the session policy to `STATELESS`, turns CSRF and HTTP Basic off, enables CORS, and answers an unauthenticated request with a bare 401. The rules are:
   - `OPTIONS /**` — permitted (CORS preflight)
   - `POST /api/auth/login` — permitted
   - `POST /orders/saveorder` — authenticated
   - everything else — permitted
5. In the front end, `LoginComponent` keeps the token in `sessionStorage`, and only `ApiService.saveOrder` sends the `Authorization` header. The other calls go out without a token. The routes have no guard, so every page can be opened directly.

## Known limitations

- The order total is computed in the backend from the `productprice` values the client sends (`OrderService.saveorder` sums them), not from the prices stored in the database.
- The `salse` table has no price column, so order details show each product's current price from `products`, not the price at the time of the sale.
- `DELETE /products/deleteproduct2` deletes the product and then throws a 404, so it always answers with an error. `DELETE /products/deleteproduct/{product_id}` is the one that works.
- The JWT signing key is generated at startup, so restarting the backend logs everyone out.
- `pom.xml` declares two MySQL drivers: `com.mysql:mysql-connector-j` and the old `mysql:mysql-connector-java` 5.1.22.
