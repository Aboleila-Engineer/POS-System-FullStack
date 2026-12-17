package com.saad.pos.Service;


import com.saad.pos.Entity.ProductEntity;
import com.saad.pos.Repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepo productRepo;


    public ProductEntity adduser(ProductEntity productEntity) {
        return productRepo.save(productEntity);
    }


    public List<ProductEntity> allproducts() {
        return productRepo.findAll();
    }


    public Page<ProductEntity>findbypage(int pagenumber ,int pagesize){
        Pageable pageable=PageRequest.of(pagenumber,pagesize);
        return productRepo.findAll(pageable);
    }




    // the first way for Delete
    public void deleteproduct(Integer product_id) {
        Optional<ProductEntity> product = this.productRepo.findById(product_id);
        if (product.isPresent()) {
            this.productRepo.deleteById(product_id);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "the product is not found: ");
        }

    }


    // the Second way for Delete
    public void deleteproduct2(Integer product_id) {
        this.productRepo.deleteById(product_id);
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "this product not found");
    }


    //update product

    public ProductEntity updateproduct(ProductEntity productEntity, Integer product_id) {
        Optional<ProductEntity> oldpro = this.productRepo.findById(product_id);
        if (oldpro.isPresent()) {
            productEntity.setproduct_id(product_id); // or whatever the id setter is called
            return this.productRepo.save(productEntity);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "not found");
        }

    }


    public ProductEntity getproductByBarcode(String barcode) {
        Optional<ProductEntity> Barcode = Optional.ofNullable
                (this.productRepo.findByBarcode(barcode));
        return Barcode.isPresent() ? Barcode.get() : null; // meaning: if the barcode is found, return that product
        // if it is not found, return null
    }



    public ProductEntity getproductbyid(Integer product_id){
        Optional<ProductEntity>productid=this.productRepo.findById(product_id);
         return productid.isPresent() ? productid.get() : null;

    }















}
