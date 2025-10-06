package com.oiab.products.service;

import com.oiab.products.dto.ProductRequest;
import com.oiab.products.dto.ProductResponse;
import com.oiab.products.model.Product;
import com.oiab.products.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService{
	private final ProductRepository productRepository;

	public void createProduct( ProductRequest productRequest ) {
		// Map ProductRequest to Product entity
		log.debug("-> Mapping ProductRequest to Product entity: {}", productRequest);
		Product product = Product.builder()
								.name( productRequest.getName() )
								.description( productRequest.getDescription() )
								.price( productRequest.getPrice() )
								.build();

		// Save the product entity to the database
		productRepository.save(product);
		log.info("-> Product {} has been saved successfully.", product.getId());
	}

	public List<ProductResponse> getAllProducts() {
		// Retrieve all products from the database
		List<Product> productsList = productRepository.findAll();

		// Map Product entities to ProductResponse DTOs
		log.info("-> Mapping {} Product entities to ProductResponse DTOs.", productsList.size());
		return productsList.stream().map(this::mapToProductResponse).toList();
	}

	/**
	 * Helper method to map Product entity to ProductResponse DTO
	 * @param product the product entity to be mapped
	 * @return the mapped ProductResponse DTO
	 */
	private ProductResponse mapToProductResponse( Product product ) {
		return ProductResponse.builder()
							.id( product.getId() )
							.name( product.getName() )
							.description( product.getDescription() )
							.price( product.getPrice() )
							.build();
	}

}
