package com.fresco.ecommerce.controller;

import com.fresco.ecommerce.config.UserInfoUserDetails;
import com.fresco.ecommerce.models.Cart;
import com.fresco.ecommerce.models.CartProduct;
import com.fresco.ecommerce.models.Product;
import com.fresco.ecommerce.models.UserInfo;
import com.fresco.ecommerce.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.Optional;

// Import required Annotations and implement the  business logics
@RequestMapping("/api/auth/consumer")
public class ConsumerController {

	ProductRepo productRepo;

	CartRepo cartRepo;

	CartProductRepo cpRepo;

	UserInfoRepository userRepo;

	@GetMapping("/cart")
	public ResponseEntity<Object> getCart(Principal principal) {
		return null;
	}

	@PostMapping("/cart")
	public ResponseEntity<Object> postCart(Principal principal, Product product) {
		return null;
	}


	@PutMapping("/cart")
	public ResponseEntity<Object> putCart(Principal principal,  CartProduct cp) {
		return  null;
	}


	@DeleteMapping("/cart")
	public ResponseEntity<Object> deleteCart(Principal principal,  Product product) {

	return null;
	}


}