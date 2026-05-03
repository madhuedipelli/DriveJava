package com.learning.part7.product;

import jakarta.validation.constraints.NotBlank;

public class ProductRequest {

    @NotBlank
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
