package com.mixa.ecommerce.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    // PK nueva → Long/BIGINT está bien
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(unique=true, nullable=false)
    private Long productId;

    // FK comentadas → ajustar cuando exista tabla Artesano/Category
    // @ManyToOne @JoinColumn(name = "artesanoId") private Artesano artesano;
    // @ManyToOne @JoinColumn(name = "categoryId") private Category category;

    @Column(nullable = false)
    private String productName;

    @Column(nullable = false)
    private String productDescription;

    @Column(nullable = false)
    private Double productPrice;

    @Column(nullable = false)
    private Integer productStock;

    @Column(nullable = false)
    private String productSpecs;

    @Column(nullable = false)
    private String productImgUrl;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProductStatus productStatus;
}