package com.abhishek.simpleWebApp.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.abhishek.simpleWebApp.model.*;

@Service
public class ProductService {
	List<Product> products = new ArrayList(Arrays.asList(
				new Product(101,"Iphone",50000), 
				new Product(102,"Samsung",70000),
				new Product(103,"Sony",40000 )));
	
	public List<Product> getProducts(){
		return products;
	}
	
	public Product getProductById(int prodId) {
		return products.stream()
				.filter(p -> p.getProdId() == prodId)
				.findFirst().orElse(new Product(100,"No Item",0));
	}
	
	public void addProduct(Product prod) {
		products.add(prod);
	}

	public void updateProduct(Product prod) {
		int idx = 0;
		for(int i=0;i<products.size();i++) {
			if(products.get(i).getProdId() == prod.getProdId())
				idx = i;
		}
		products.set(idx,prod);
	}

	public void deleteProduct(int prodId) {
		int idx = 0;
		for(int i=0;i<products.size();i++) {
			if(products.get(i).getProdId() == prodId)
				idx = i;
		}
		products.remove(idx);
	}
}
