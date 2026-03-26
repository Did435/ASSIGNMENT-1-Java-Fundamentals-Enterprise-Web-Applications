
package com.shopwave.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {

    @Id @GeneratedValue
    private Long id;

    private String name;
    private String description;

    private BigDecimal price;
    private Integer stock;

    @ManyToOne
    private Category category;
}
