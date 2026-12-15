package com.saad.pos.Controller;


import com.saad.pos.Entity.ProductEntity;
import com.saad.pos.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RequestMapping(path = "/products")
@RestController
public class ProductController {
    @Autowired
    private ProductService productService;


    @PostMapping(path = "/adduser")
    public ProductEntity adduser(@RequestBody ProductEntity productEntity) {
        return productService.adduser(productEntity);
    }


    @GetMapping(path = "/allproducts")
    public List<ProductEntity> allproducts() {
        return productService.allproducts();
    }


    @GetMapping(path = "/getbypage")
    public Page<ProductEntity>GETbypage(@RequestParam (defaultValue = "0")int pagenumber,
                                        @RequestParam (defaultValue = "5")int pagesize
                                        ){

        return productService.findbypage(pagenumber ,pagesize);
    }



    // the first way for Delete
    @DeleteMapping(path = "/deleteproduct/{product_id}")
    public ResponseEntity<Void> deleteproduct(@PathVariable Integer product_id) {
        this.productService.deleteproduct(product_id);
        return ResponseEntity.noContent().build();
    }


    // the Second way for Delete
    @DeleteMapping(path = "/deleteproduct2")
    public ResponseEntity<Void> deleteproduct2(@RequestParam Integer product_id) {
        this.productService.deleteproduct2(product_id);
        return ResponseEntity.noContent().build();
    }


    @PatchMapping(path = "/update/{product_id}")
    public ProductEntity updateproduct(@RequestBody ProductEntity productEntity
            , @PathVariable Integer product_id) {
        return productService.updateproduct(productEntity, product_id);
    }


    @GetMapping(path = "getproductbyBarcode")
    public ProductEntity getbybarcode(@RequestParam String barcode) {
        return productService.getproductByBarcode(barcode);
    }


    @GetMapping(path = "/getbyproductid/{product_id}")
    public ProductEntity getproductbyid(@PathVariable Integer product_id) {
        return this.productService.getproductbyid(product_id);
    }


}
