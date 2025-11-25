package com.fresco.ecommerce.controller;


import com.fresco.ecommerce.models.Category;
import com.fresco.ecommerce.models.Product;
import com.fresco.ecommerce.models.UserInfo;
import com.fresco.ecommerce.repository.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.security.Principal;
import java.util.Optional;

// Import required Annotations and implement the  business logics
@RequestMapping("/api/auth/seller")
public class SellerController {

	ProductRepo productRepo;

	UserInfoRepository userRepo;

	CategoryRepo categoryRepo;

	@PostMapping("/product")
	public ResponseEntity<Object> postProduct(Principal principal, Product product) {
		return null;
	}

	@GetMapping("/product")
	public ResponseEntity<Object> getAllProducts(Principal principal) {

		return null;
	}

	@GetMapping("/product/{productId}")
	public ResponseEntity<Object> getProduct(Principal principal,  Integer productId) {
		return null;
	}

	@PutMapping("/product")
	public ResponseEntity<Object> putProduct(Principal principal,  Product updatedProduct) {
		return null;
	}

	@DeleteMapping("/product/{productId}")
	public ResponseEntity<Product> deleteProduct(Principal principal,  Integer productId) {
		return null;
	}

}