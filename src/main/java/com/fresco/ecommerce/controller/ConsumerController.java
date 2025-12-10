package com.fresco.ecommerce.controller;

import com.fresco.ecommerce.config.UserInfoUserDetails;
import com.fresco.ecommerce.models.Cart;
import com.fresco.ecommerce.models.CartProduct;
import com.fresco.ecommerce.models.Product;
import com.fresco.ecommerce.models.UserInfo;
import com.fresco.ecommerce.repository.*;
import org.aspectj.apache.bcel.classfile.Utility;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.Map;
import java.util.Optional;

// Import required Annotations and implement the  business logics
@RestController
@RequestMapping("/api/auth/consumer")
public class ConsumerController {

	@Autowired
	ProductRepo productRepo;

	@Autowired
	CartRepo cartRepo;

	@Autowired
	CartProductRepo cpRepo;

	@Autowired
	UserInfoRepository userRepo;

	@GetMapping("/cart")
	public ResponseEntity<Object> getCart(Principal principal) {
		String username = principal.getName();
		Optional<UserInfo> userInfoOpt = userRepo.findByUsername(username);
		if (userInfoOpt.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
		}
		UserInfo userInfo = userInfoOpt.get();
		Optional<Cart> cartOpt = cartRepo.findByUserUsername(userInfo.getUsername());
		return cartOpt.map(cart -> (Object) cart)
				.map(ResponseEntity.ok()::body)
				.orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Cart not found")));
	}

	@PostMapping("/cart")
	public ResponseEntity<Object> postCart(Principal principal,
										   @RequestBody Product productReq) {
		String username = principal.getName();
		UserInfo user = userRepo.findByUsername(username).orElseThrow();

		Product product = productRepo.findById(productReq.getProductId()).orElseThrow();

		Cart cart = cartRepo.findByUserUsername(username)
				.orElseGet(() -> {
					Cart c = new Cart();
					c.setUser(user);
					return cartRepo.save(c);
				});

		Optional<CartProduct> existingOpt =
				cpRepo.findByCartUserUserIdAndProductProductId(
						user.getUserId(), product.getProductId());

		if (existingOpt.isPresent()) {
			// second add of same product → 409
			return ResponseEntity.status(HttpStatus.CONFLICT).build();
		}

		CartProduct cp = new CartProduct();
		cp.setCart(cart);
		cp.setProduct(product);
		cp.setQuantity(1);
		cpRepo.save(cp);

		Cart updated = cartRepo.findByUserUsername(username).orElseThrow();
		return ResponseEntity.ok(updated);
	}



	@PutMapping("/cart")
	public ResponseEntity<Object> putCart(Principal principal,
										  @RequestBody CartProduct cpReq) {
		String username = principal.getName();
		UserInfo user = userRepo.findByUsername(username).orElseThrow();
		Cart cart = cartRepo.findByUserUsername(username).orElseThrow();

		Integer productId = cpReq.getProduct().getProductId();

		Optional<CartProduct> existingOpt =
				cpRepo.findByCartUserUserIdAndProductProductId(user.getUserId(), productId);

		if (existingOpt.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}

		CartProduct existing = existingOpt.get();
		if (cpReq.getQuantity() <= 0) {
			// quantity 0 → remove this line item
			cpRepo.delete(existing);
		} else {
			existing.setQuantity(cpReq.getQuantity());
			cpRepo.save(existing);
		}

		Cart updated = cartRepo.findByUserUsername(username).orElseThrow();
		return ResponseEntity.ok(updated);
	}




	@DeleteMapping("/cart")
	public ResponseEntity<Object> deleteCart(Principal principal,
											 @RequestBody Product product) {
		String username = principal.getName();
		UserInfo user = userRepo.findByUsername(username).orElseThrow();

		Optional<CartProduct> existingOpt =
				cpRepo.findByCartUserUserIdAndProductProductId(
						user.getUserId(), product.getProductId());

		if (existingOpt.isEmpty()) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
		}

		cpRepo.delete(existingOpt.get());

		Cart updated = cartRepo.findByUserUsername(username).orElseThrow();
		return ResponseEntity.ok(updated);
	}




}