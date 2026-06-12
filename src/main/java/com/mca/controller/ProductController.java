package com.mca.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mca.entity.Product;
import com.mca.repo.ProductRepo;

@RestController
public class ProductController {
	
	@Autowired
	private ProductRepo repo;
	
	@GetMapping("/all")
	public Iterable<Product> fetchAll(){
	    return repo.findAll();
	}
	
	@GetMapping("/byId")
	public Product fetchById(@RequestParam Integer id) {
		Optional<Product> opt = repo.findById(id);
		
		if(opt.isPresent()) {
			Product product = opt.get();
			return product;
		}
		
		throw new RuntimeException("Product not found");
	}
}
