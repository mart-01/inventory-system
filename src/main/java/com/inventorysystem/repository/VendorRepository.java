package com.inventorysystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inventorysystem.entity.Vendor;

public interface VendorRepository extends JpaRepository<Vendor, Long>{
	
}
