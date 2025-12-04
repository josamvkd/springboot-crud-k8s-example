package com.josamtechie.crud.api.service;

import com.josamtechie.crud.api.dao.ProductRepository;
import com.josamtechie.crud.api.model.Product;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService
{

    private ProductRepository repository;

    public ProductService(ProductRepository repository)
    {
        this.repository = repository;
    }

    public Product saveProduct(Product product){
        return repository.save(product);
    }

    public List<Product> getProducts()
    {
        return repository.findAll();
    }

    public Product getProductById(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
    }

}
