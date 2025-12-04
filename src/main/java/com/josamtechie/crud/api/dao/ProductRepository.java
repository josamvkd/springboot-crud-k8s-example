package com.josamtechie.crud.api.dao;

import com.josamtechie.crud.api.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ProductRepository extends JpaRepository<Product,Integer>
{
}
