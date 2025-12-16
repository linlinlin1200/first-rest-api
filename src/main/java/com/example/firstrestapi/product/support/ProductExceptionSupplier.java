package com.example.firstrestapi.product.support;

import com.example.firstrestapi.product.support.exception.ProductNotFoundException;

import java.util.function.Supplier;

public class ProductExceptionSupplier {
    
    public static final Supplier<ProductNotFoundException> productNotFound = 
            ProductNotFoundException::new;
}