package com.oiab.products.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;

/**
 * Model class representing a product entity.
 */
@Document( value = "product")
@AllArgsConstructor     // Generates a constructor with 1 parameter for each field in your class.
@NoArgsConstructor      // Generates a constructor with no parameters.
@Builder                // Produces complex builder APIs for your classes.
@Data                   // Generates getters for all fields, a useful toString method, and hashCode and equals implementations.
public class Product{
	@Id
	private String id;
	private String name;
	private String description;
	private BigDecimal price;

}
