package com.oiab.products.controller;

import com.oiab.products.dto.ProductRequest;
import com.oiab.products.dto.ProductResponse;
import com.oiab.products.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProuctController{
	private final ProductService productService;

	@PostMapping
	@ResponseStatus( HttpStatus.CREATED )
	public void createProduct( @RequestBody ProductRequest productRequest ) {
		productService.createProduct( productRequest );
	}

	@GetMapping
	@ResponseStatus( HttpStatus.OK )
	public List<ProductResponse> getProduct() {
		return productService.getAllProducts();
	}

}
