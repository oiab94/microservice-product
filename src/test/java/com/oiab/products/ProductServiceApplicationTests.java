package com.oiab.products;

import com.oiab.products.dto.ProductRequest;
import com.oiab.products.repository.ProductRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.testcontainers.containers.MongoDBContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.math.BigDecimal;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@Testcontainers
@AutoConfigureMockMvc
class ProductServiceApplicationTests{
	@Container
	static MongoDBContainer mongoDBContainer =
			new MongoDBContainer("mongo:6-jammy");
	@Autowired
	private MockMvc mockMvc;
	@Autowired
	private ObjectMapper objectMapper;
	@Autowired
	private ProductRepository productRepository;

	/**
	 * Sets the properties for the MongoDB container.
	 * @param registry the dynamic property registry
	 */
	@DynamicPropertySource
	static void setProperties( DynamicPropertyRegistry registry ) {
		registry.add(
				"spring.data.mongodb.uri",
				mongoDBContainer::getReplicaSetUrl );
	}

	@Test
	void shouldcreateAProduct() throws Exception {
		ProductRequest productRequest = getProductRequest();
		String productString = objectMapper.writeValueAsString(productRequest);

		mockMvc.perform(MockMvcRequestBuilders
						.post("/api/products")
						.contentType(MediaType.APPLICATION_JSON)
						.content(productString))
						.andExpect(status().isCreated());

		Assertions.assertTrue(productRepository.findAll().size() == 1);
	}

	private ProductRequest getProductRequest() {
		return ProductRequest
				.builder()
				.name("Iphone 14")
				.description("Iphone 14")
				.price(BigDecimal.valueOf(1200))
				.build();
	}
}
