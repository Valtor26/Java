package com.abhishek.simpleWebApp.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.abhishek.simpleWebApp.model.*;

@Service
public class ProductService {
	List<Product> products = Arrays.asList(
				new Product(101,"Iphone",50000), 
				new Product(102,"Samsung",70000),
				new Product(103,"Sony",40000 ));
	
	public List<Product> getProducts(){
		return products;
	}
	
	public Product getProductById(int prodId) {
		return products.stream()
				.filter(p -> p.getProdId() == prodId)
				.findFirst().get();
	}
}
