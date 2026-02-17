package com.inventorysystem.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.inventorysystem.entity.Product;
import com.inventorysystem.entity.Vendor;
import com.inventorysystem.repository.ProductRepository;
import com.inventorysystem.repository.VendorRepository;

@Service
public class ProductService {

	private final ProductRepository productRepository;
	private final VendorRepository vendorRepository;
	
	public ProductService(ProductRepository productRepository,VendorRepository vendorRepository) {
		this.productRepository = productRepository;
		this.vendorRepository = vendorRepository;
	}
	
	public Product createProduct(Product product) {
		if (product.getVendor() == null || product.getVendor().getId() == null) {
			throw new RuntimeException("vendor id is required");
		}
		
		Long vendorId = product.getVendor().getId();
		
		Vendor vendor = vendorRepository.findById(vendorId).orElseThrow(() -> new RuntimeException("vendor not found with id : " + vendorId));
		
		product.setVendor(vendor);
		
		return productRepository.save(product);
	}
	
	public List<Product> getAllProduct() {
		return productRepository.findAll();
	}
	
	public Product getProductById(Long id) {
		return productRepository.findById(id).orElseThrow(() -> new RuntimeException("product not found with id: " + id));
	}
	
	public Product updateProduct(Long id, Product updatedProduct) {
		Product existingProduct = productRepository.findById(id).orElseThrow(() -> new RuntimeException("product found with id: " + id));
		existingProduct.setName(updatedProduct.getName());
		existingProduct.setPrice(updatedProduct.getPrice());
		existingProduct.setQuantity(updatedProduct.getQuantity());
		existingProduct.setDescription(updatedProduct.getDescription());
		
		
		if(updatedProduct.getVendor() != null) {
			Long vendorId = updatedProduct.getVendor().getId();
			
			Vendor vendor = vendorRepository.findById(vendorId).orElseThrow(() -> new RuntimeException("vendor not found with id: " + id));
			
			existingProduct.setVendor(vendor);
		}
		
		return productRepository.save(existingProduct);
	}
	
	public void deleteProduct(Long id) {
		Product product = productRepository.findById(id).orElseThrow(() -> new RuntimeException("roduct not found with id; " + id));
		productRepository.delete(product);
	}
	
	
}
