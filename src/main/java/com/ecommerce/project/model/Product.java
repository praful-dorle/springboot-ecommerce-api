package com.ecommerce.project.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


// Product entity mapped to "product" table.
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "product_seq")
    @SequenceGenerator(
            name = "product_seq",
            sequenceName = "product_seq",
            allocationSize = 1
    )
    private Long productId;

    @NotBlank
    @Size(min = 3, message = "Product name must contain at least 3 characters")
    private String productName;
    private String image;

    @NotBlank
    @Size(min = 6, message = "Product name must contain at least 6 characters")
    private String description;
    private Integer quantity;
    private Double price;    //if 100
    private Double discount;   //and 25%
    private Double specialPrice;  //then 75  = 100-(25/100)*100

    // Many products belong to one category
    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;


}
