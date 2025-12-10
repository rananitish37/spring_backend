package com.fresco.ecommerce.controller;


import com.fresco.ecommerce.models.Category;
import com.fresco.ecommerce.models.Product;
import com.fresco.ecommerce.models.UserInfo;
import com.fresco.ecommerce.repository.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.security.Principal;
import java.util.Map;
import java.util.Optional;

// Import required Annotations and implement the  business logics
@RestController
@RequestMapping("/api/auth/seller")
public class SellerController {

	@Autowired
	ProductRepo productRepo;

	@Autowired
	UserInfoRepository userRepo;

	@Autowired
	CategoryRepo categoryRepo;

	@Autowired
	CartProductRepo cpRepo;

	@PostMapping("/product")
	public ResponseEntity<Object> postProduct(Principal principal,
											  @RequestBody Product product) {
		String username = principal.getName();
		UserInfo seller = userRepo.findByUsername(username).orElseThrow();

		// Always clear whatever Category came from JSON
		Category incoming = product.getCategory();
		product.setCategory(null);

		// If client sent a categoryId and it exists, reattach *managed* Category
		if (incoming != null && incoming.getCategoryId() != 0) {
			categoryRepo.findById(incoming.getCategoryId())
					.ifPresent(product::setCategory);
		}

		product.setSeller(seller);

		Product saved = productRepo.save(product);

		URI location = ServletUriComponentsBuilder
				.fromCurrentRequest()
				.path("/{id}")
				.buildAndExpand(saved.getProductId())
				.toUri();

		return ResponseEntity.created(location).body(saved);
	}

	@GetMapping("/product")
	public ResponseEntity<Object> getAllProducts(Principal principal) {
		String username = principal.getName();
		Optional<UserInfo> seller = userRepo.findByUsername(username);
		return ResponseEntity.ok(productRepo.findBySellerUserId(seller.get().getUserId()));
	}

	@GetMapping("/product/{productId}")
	public ResponseEntity<Object> getProduct(Principal principal, @PathVariable  Integer productId) {
		String username = principal.getName();
		Optional<UserInfo> seller = userRepo.findByUsername(username);
		if (seller.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Seller not found");
		}
		Optional<Product> productOptional = productRepo.findBySellerUserIdAndProductId(seller.get().getUserId(),productId);
		if(productOptional.isPresent()){
			return ResponseEntity.ok(productOptional.get());
		}
		return ResponseEntity.notFound().build();
	}

//	@PutMapping("/product")
//	public ResponseEntity<Object> putProduct(Principal principal,
//											 @RequestBody Product updatedProduct) {
//		String username = principal.getName();
//		Optional<UserInfo> sellerOpt = userRepo.findByUsername(username);
//		if (sellerOpt.isEmpty()) {
//			return ResponseEntity.status(HttpStatus.NOT_FOUND)
//					.body(Map.of("error", "Seller not found"));
//		}
//		int sellerId = sellerOpt.get().getUserId();
//
//		Optional<Product> existingOpt =
//				productRepo.findBySellerUserIdAndProductId(sellerId, updatedProduct.getProductId());
//
//		if (existingOpt.isEmpty()) {
//			// this is what sellerUpdateProductWithWrongProductId expects
//			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
//		}
//
//		Product existing = existingOpt.get();
//		existing.setProductName(updatedProduct.getProductName());
//		existing.setPrice(updatedProduct.getPrice());
//
//		// handle category as in postProduct
//		if (updatedProduct.getCategory() != null &&
//				updatedProduct.getCategory().getCategoryId() != 0) {
//
//			Category category = categoryRepo.findById(
//					updatedProduct.getCategory().getCategoryId()).orElse(null);
//
//			if (category != null) {
//				existing.setCategory(category);
//			}
//		}
//
//		Product saved = productRepo.save(existing);
//		return ResponseEntity.ok(saved);
//	}
@PutMapping("/product")
public ResponseEntity<Object> putProduct(Principal principal,
										 @RequestBody Product updatedProduct) {
	String username = principal.getName();
	Optional<UserInfo> sellerOpt = userRepo.findByUsername(username);
	if (sellerOpt.isEmpty()) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.body(Map.of("error", "Seller not found"));
	}
	int sellerId = sellerOpt.get().getUserId();

	Optional<Product> existingOpt =
			productRepo.findBySellerUserIdAndProductId(sellerId, updatedProduct.getProductId());

	if (existingOpt.isEmpty()) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
	}

	Product existing = existingOpt.get();
	existing.setProductName(updatedProduct.getProductName());
	existing.setPrice(updatedProduct.getPrice());

	if (updatedProduct.getCategory() != null &&
			updatedProduct.getCategory().getCategoryId() != 0) {

		Category category = categoryRepo.findById(
				updatedProduct.getCategory().getCategoryId()).orElse(null);

		if (category != null) {
			existing.setCategory(category);
		}
	}

	Product saved = productRepo.save(existing);
	return ResponseEntity.ok(saved);
}

	@DeleteMapping("/product/{productId}")
	public ResponseEntity<Void> deleteProduct(Principal principal,
											  @PathVariable Integer productId) {
		String username = principal.getName();
		UserInfo seller = userRepo.findByUsername(username).orElseThrow();

		Optional<Product> productOpt =
				productRepo.findBySellerUserIdAndProductId(seller.getUserId(), productId);

		if (productOpt.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}

		Product product = productOpt.get();

		// Remove cart-product rows first to satisfy FK
		cpRepo.findByProductProductId(product.getProductId())
				.forEach(cpRepo::delete);

		productRepo.delete(product);
		return ResponseEntity.ok().build();
	}


}