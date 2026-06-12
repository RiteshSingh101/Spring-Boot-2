package com.mca.repo;

import org.springframework.data.repository.CrudRepository;

import com.mca.entity.Product;

public interface ProductRepo extends CrudRepository<Product, Integer>{
	
}
