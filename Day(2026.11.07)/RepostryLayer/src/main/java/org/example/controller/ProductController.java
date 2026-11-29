package org.example.controller;

import org.example.model.Product;
import org.example.services.ProductServicesImpl;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController //@controller,@component,@Responces Body
public class ProductController {

    ProductServicesImpl services = new ProductServicesImpl();

    @PostMapping ("product/create")
    public void createProduct(@RequestBody Product product){
        services.createProduct(product);
    }


    @GetMapping("/product/all")
    List<Product> getProduct(){
        return services.getProducts();
    }
}
