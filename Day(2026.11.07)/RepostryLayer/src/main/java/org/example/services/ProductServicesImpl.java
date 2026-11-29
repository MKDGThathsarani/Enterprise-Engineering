package org.example.services;

import org.example.model.Product;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServicesImpl {

    public void createProduct(Product product){
        System.out.println(product);
    }

    public List<Product> getProducts(){
        return null;
    }
}
