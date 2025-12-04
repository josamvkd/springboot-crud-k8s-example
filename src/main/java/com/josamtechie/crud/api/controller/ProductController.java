package com.josamtechie.crud.api.controller;

import com.josamtechie.crud.api.model.Product;
import com.josamtechie.crud.api.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController
{
    private ProductService service;

    public ProductController(ProductService service)
    {
        this.service = service;
    }

    @PostMapping
    public Product saveProduct(@RequestBody Product product)
    {
        return service.saveProduct(product);
    }

    @GetMapping
    public List<Product> getProducts()
    {
        return service.getProducts();
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable int id)
    {
        return service.getProductById(id);
    }
}
