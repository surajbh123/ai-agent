package com.example.dbcommon;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Address {

    private Long userId;
    private Long addressId;
    private String street;
    private String city;
    private String state;
    private String zipCode;
    private String country;
    private String addressType;
    public String countryCode;
    public double latitude;
    public double longitude;

}


