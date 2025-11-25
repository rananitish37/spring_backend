package com.fresco.ecommerce.controller;


import com.fresco.ecommerce.models.Product;
import com.fresco.ecommerce.repository.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// Import required Annotations and implement the  business logics
@RequestMapping("/api/public")
public class PublicController {

	ProductRepo productRepo;

	UserInfoRepository userRepo;

	private AuthenticationManager authenticationManager;

	@GetMapping("/product/search{keyword}")
	public List<Product> getProducts(@RequestParam String keyword) {
		return productRepo.findByProductNameContainingIgnoreCaseOrCategoryCategoryNameContainingIgnoreCase();

	}
}