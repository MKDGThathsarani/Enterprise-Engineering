package org.example.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class Product {

    private String name;
    private String discription;
    private Double price;
    private boolean isActive;
}
