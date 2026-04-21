package com.pharmacy.demo;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

@Entity
@Data
@Table(name = "medicines")
public class Medicine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Medicine name is required")
    private String name;

    @NotBlank(message = "Category is required")
    private String category;

    @DecimalMin(value = "0.0", message = "Price must be positive")
    private double price;

    @Min(value = 0, message = "Stock must be positive")
    private int stock;

    private String manufacturer;
    private String description;
}