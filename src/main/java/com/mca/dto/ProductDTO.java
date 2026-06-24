package com.mca.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@ToString
@EqualsAndHashCode
@RequiredArgsConstructor
@Builder

//@Data
public class ProductDTO {
	private String name;
	private Double price;
	private String description;
	private Integer units;
	
	public void test() {
		ProductDTO prod = ProductDTO.builder()
									.name("Samsung S21")
									.price(55000.0)
									.description("6GB fhdiosaj fdpsaf ")
									.units(10)
									.build();
	}
	
}
