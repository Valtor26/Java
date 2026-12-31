package com.abhishek.ecom_proj.service;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.abhishek.ecom_proj.model.Product;
import com.abhishek.ecom_proj.repo.ProductRepo;

@Service
public class ProductService {
	@Autowired
	private ProductRepo repo;
	
	public List<Product> getAllProducts() {
		return repo.findAll();
	}

	public Product getProductById(int id) {
		return repo.findById(id).orElse(null);
	}

	public Product addProduct(Product product, MultipartFile imageFile) throws IOException {
		product.setImageName(imageFile.getOriginalFilename());
		product.setImageType(imageFile.getContentType());
		product.setImageData(imageFile.getBytes());
		return repo.save(product);
	}

	public Product updateProduct(Integer id, Product product, MultipartFile imageFile) throws IOException {

	    Product existingProduct = repo.findById(id).orElse(null);

	    if (existingProduct == null) {
	        return null;
	    }

	    existingProduct.setName(product.getName());
	    existingProduct.setBrand(product.getBrand());
	    existingProduct.setDesc(product.getDesc());
	    existingProduct.setPrice(product.getPrice());
	    existingProduct.setCategory(product.getCategory());
	    existingProduct.setStockQuantity(product.getStockQuantity());
	    existingProduct.setReleaseDate(product.getReleaseDate());
	    existingProduct.setAvailable(product.getAvailable());

	    if (imageFile != null && !imageFile.isEmpty()) {
	        existingProduct.setImageName(imageFile.getOriginalFilename());
	        existingProduct.setImageType(imageFile.getContentType());
	        existingProduct.setImageData(imageFile.getBytes());
	    }

	    return repo.save(existingProduct);
	}

	public void deleteProduct(Integer id) {
		repo.deleteById(id);
	}

	public List<Product> searchProducts(String keyword) {
		return repo.searchProducts(keyword);
	}
}
