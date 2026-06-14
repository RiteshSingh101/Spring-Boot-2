package com.mca.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.CrudRepository;

import com.mca.entity.Product;

public interface ProductRepo extends JpaRepository<Product, Integer>{
	
	// Native Custom queries
	
	@Query(value = "select * from product where price<=?1", nativeQuery = true)
	public List<Product> getByPrice(Double Prodprice);
	
	//custom queries
	@Query("select prod from Product prod where prod.price<=:Prodprice")
	public List<Product> getProductByPrice(Double Prodprice);
	
	//custom methods
	
	List<Product> findByPriceBetween(Double fromprice, Double toprice);
	
	List<Product> findByNameContainsAllIgnoreCase(String name);

}
