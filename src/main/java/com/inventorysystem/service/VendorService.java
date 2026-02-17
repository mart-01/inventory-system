package com.inventorysystem.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.inventorysystem.entity.Vendor;
import com.inventorysystem.repository.VendorRepository;

@Service
public class VendorService {

	private final VendorRepository vendorRepository;
	
	public VendorService(VendorRepository vendorRepository) {
		this.vendorRepository = vendorRepository;
	}
	
	public Vendor createVendor(Vendor vendor) {
		
		if(vendor.getName()==null || vendor.getName().isBlank()) {
			throw new RuntimeException("vendor name required");
		}
		return vendorRepository.save(vendor);
	}
	
	public List<Vendor> getAllVendors() {
		return vendorRepository.findAll();
	}
	
	public Vendor getVendorById(Long id) {
		return vendorRepository.findById(id).orElseThrow(() -> new RuntimeException("vendor not found with id: " + id));
	}
	
	public Vendor updateVendor(Long id, Vendor updatedVendor) {
		Vendor existingVendor = vendorRepository.findById(id).orElseThrow(() -> new RuntimeException("vendor not found with id: " + id));
		
		existingVendor.setName(updatedVendor.getName());
		existingVendor.setEmail(updatedVendor.getEmail());
		existingVendor.setPhone(updatedVendor.getPhone());
		
		return vendorRepository.save(existingVendor);
		
	}
	
	public void deleteVendor(long id) {
		Vendor vendor = vendorRepository.findById(id).orElseThrow(() -> new RuntimeException("vendor not found with id: " + id));
		vendorRepository.delete(vendor);
		
	}
	
}
