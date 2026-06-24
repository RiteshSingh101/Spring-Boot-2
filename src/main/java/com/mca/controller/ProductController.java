package com.mca.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mca.dto.FilterDTO;
import com.mca.dto.ProductDTO;
import com.mca.entity.Product;
import com.mca.repo.ProductRepo;

@RestController
@RequestMapping("/product")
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
		
//		if(opt.isPresent()) {
//			Product product = opt.get();
//			return product;
//		}
//		
//		throw new RuntimeException("Product not found");
		
		return repo.findById(id).orElseThrow(() -> new RuntimeException("Product Not found "));
	}
	
	@PostMapping("/save")
	public Product saveProduct(@RequestBody Product product) {
		Product saved = repo.save(product);
		
//		ResponseEntity<Product> re = ResponseEntity.status(HttpStatus.CREATED).body(product);
//
//		ResponseEntity<Product> ok = ResponseEntity.ok(product);
		return saved;
	}
	
	
	@PutMapping("/update/{id}")
	public String update(@PathVariable Integer id, @RequestBody ProductDTO dto) {
		
		Optional<Product> opt = repo.findById(id);
		
		if(opt.isPresent()) {
			Product product = opt.get();
			product.setName(dto.getName());
			product.setPrice(dto.getPrice());
			product.setDescription(dto.getDescription());
			product.setUnits(dto.getUnits());
			
			repo.save(product);
		}
		return "product updated";
	}
	
	public String delete(@RequestParam Integer pid) {
		repo.deleteById(pid);
		return "Deleted";
	}
	
	@GetMapping("/page")
	public Page<Product> fetchByPage(@RequestParam Integer pageNumber,
			@RequestParam(required = false, defaultValue = "10") Integer pageSize) {

		//pageNumber -1 means Spring Data JPA starts counting pages from 0.
		Pageable pageable = PageRequest.of(pageNumber - 1, pageSize);
		// pageNumber = 2 ---> PageRequest.of(1,5)
		// which means Second page 5 records per page

		Page<Product> all = repo.findAll(pageable);

		return all;
		//Return Page Object
	}
	
	@GetMapping("/sort")
	public List<Product> sortProduct(@RequestParam String sort, 
			@RequestParam(required= false, defaultValue = "asc") String order){
		
		List<Product> products = null;
		//Entity ke field ka naam pass karenge. Jaise id, name, price, units, etc. 
		//Sort.by(sort) us field ke basis par sorting karta hai.
		if(order.equals("desc")) {
			products = repo.findAll(Sort.by(sort).descending());
		} else {
			products = repo.findAll(Sort.by(sort));//ascending
		}
		
		return products;
	}
	
	@GetMapping("/filter")         //Spring sees:@RequestBody FilterDTO dto 
									//and converts JSON into Java object.
	public List<Product> filterProduct(@RequestBody FilterDTO dto){
		
		// Json {    "name":"MacBook Pro"}
//	Java object	FilterDTO dto = new FilterDTO();
//		dto.setName("MacBook Pro");
//		dto.setPrice(null);
//		dto.setUnits(null);
		
		Product product = new Product();
		// before dto.name = MacBook Pro product.name = null
		BeanUtils.copyProperties(dto, product); //BeanUtils.copyProperties(source, target);
		//after product.name = MacBook Pro
		
		Example<Product> of = Example.of(product);
		//Create an Example object using the product object.
		
		List<Product> all = repo.findAll(of);
		
		return all;
		
	}
	
	
	@GetMapping("/byprice")
	public List<Product> fetchByPrice(@RequestParam Double price) {

		List<Product> products = repo.getProductByPrice(price);

		return products;
	}
	
	@GetMapping("/range")
	public List<Product> fetchByPriceRange(@RequestParam Double from, @RequestParam Double to) {

//		List<Product> products = repo.getProductByPriceRange(from,to);

		List<Product> products = repo.findByPriceBetween(from, to);

		return products;
	}

	@GetMapping("/search")
	public List<Product> byName(@RequestParam String s) {

		List<Product> prods = repo.findByNameContainsAllIgnoreCase(s);

		return prods;
	}
	
	
	@PostMapping(value = "/content", produces = {"application/xml","application/json"}, 
			consumes = {"application/xml","application/json"})
	public Product getProduct(@RequestBody Product product) {
		System.out.println(product);
		return product;
	}
	
	@GetMapping("/exc")
	public String exc() {
		int a = 10/10;
		//a.intValue();
		return "Hello World!!!";
	}
	
	@ExceptionHandler(ArithmeticException.class)
	public ResponseEntity<String> handleArithmeticException(ArithmeticException e){
		System.out.println("ArithmeticException Handled");
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
	}
	
	@ExceptionHandler(NullPointerException.class)
	public ResponseEntity<String> handleNullPointerException(NullPointerException e){
		System.out.println("NullPointerException Handled");
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
	}
}
