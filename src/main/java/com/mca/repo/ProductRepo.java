package com.mca.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

import com.mca.entity.Product;

public interface ProductRepo extends JpaRepository<Product, Integer>{
	
}
