package com.mixa.ecommerce.dto;

public record AddressRequest(

        String streetName,

        String extNum,

        String intNum,

        String neighborhood,

        String zipCode,

        String city,

        String references,

        Long stateId

) {}