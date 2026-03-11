package com.mixa.ecommerce.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "state")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class State {

    // PK existente en MySQL INT → Integer
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(unique = true, nullable = false, name = "state_id")
    private Integer stateId;

    @Column(nullable = false, name = "state_name")
    private String stateName;

    @Column
    private String region;
}