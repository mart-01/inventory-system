package com.inventorysystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inventorysystem.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
