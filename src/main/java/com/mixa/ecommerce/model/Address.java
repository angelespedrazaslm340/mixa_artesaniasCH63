package com.mixa.ecommerce.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "address")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Address {

    // PK nueva → con Long/BIGINT está bien
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(unique = true, nullable = false, name = "address_id")
    private Long addressId;

    @Column(nullable = false, name = "street_name")
    private String streetName;

    @Column(nullable = false, name = "ext_num")
    private String extNum;

    @Column(name = "int_num")
    private String intNum;

    @Column(nullable = false)
    private String neighborhood;

    @Column(nullable = false, name = "zip_code")
    private String zipCode;

    @Column(nullable = false)
    private String city;

    //  Escapamos palabra reservada `references`
    @Column(name = "`references`")
    private String references;

    //  FK existente en MySQL INT → Integer
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    @JsonIgnore
    private User user;

    //  FK existente en MySQL INT → Integer
    @ManyToOne
    @JoinColumn(name = "state_id", nullable = false)
    @JsonIgnore
    private State state;
}