package com.fresco.ecommerce.controller;


import com.fresco.ecommerce.errorBean.CustomException;
import com.fresco.ecommerce.models.Product;
import com.fresco.ecommerce.repository.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// Import required Annotations and implement the  business logics
@RestController
@RequestMapping("/api/public")
public class PublicController {

	@Autowired
	ProductRepo productRepo;

	@Autowired
	UserInfoRepository userRepo;

	@Autowired
	private AuthenticationManager authenticationManager;

	@GetMapping("/product/search")
	public List<Product> getProducts(@RequestParam String keyword) {
		if(keyword == null || keyword.isEmpty() || keyword.length() ==0 ){
			throw new CustomException(HttpStatus.BAD_REQUEST, "Invalid Keyword");
		}
		return productRepo.findByProductNameContainingIgnoreCaseOrCategoryCategoryNameContainingIgnoreCase(keyword,keyword);

	}
}