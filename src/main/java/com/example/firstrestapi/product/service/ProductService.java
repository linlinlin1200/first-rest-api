package com.example.firstrestapi.product.service;

import com.example.firstrestapi.product.api.request.ProductRequest;
import com.example.firstrestapi.product.api.response.ProductResponse;
import com.example.firstrestapi.product.domain.Product;
import com.example.firstrestapi.product.repository.ProductRepository;
import com.example.firstrestapi.product.support.ProductExceptionSupplier;
import com.example.firstrestapi.product.support.ProductMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ProductRepository repository;
    private final ProductMapper mapper;

    public ProductService(ProductRepository repository, ProductMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public ProductResponse create(ProductRequest request) {
        Product product = mapper.toProduct(request);
        product = repository.save(product);
        return mapper.toItemResponse(product);
    }

    public ProductResponse find(Long id) {
        Product product = repository.findById(id)
                .orElseThrow(ProductExceptionSupplier.productNotFound);
        return mapper.toItemResponse(product);
    }

    public ProductResponse update(Long id, ProductRequest request) {
        Product existingProduct = repository.findById(id)
                .orElseThrow(ProductExceptionSupplier.productNotFound);
        
        Product updatedProduct = mapper.toProduct(request, existingProduct);
        repository.save(updatedProduct);
        
        return mapper.toItemResponse(updatedProduct);
    }

    public List<ProductResponse> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toItemResponse)
                .collect(Collectors.toList());
    }

    public void delete(Long id) {
        repository.findById(id)
                .orElseThrow(ProductExceptionSupplier.productNotFound);
        repository.deleteById(id);
    }
}