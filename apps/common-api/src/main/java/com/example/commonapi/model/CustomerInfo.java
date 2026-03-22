package com.example.commonapi.model;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

public class CustomerInfo {
    @Schema(description = "Refer customerId03 from ECommerceEvent")
    public String customerId;
    @Schema(description = "Refer firstName05 from ECommerceEvent")
    public String firstName;
    @Schema(description = "Refer lastName06 from ECommerceEvent")
    public String lastName;
    @Schema(description = "Refer email04 from ECommerceEvent")
    public String email;
    public String phone;
    public Address billingAddress;
    public Address shippingAddress;
    public String loyaltyTier;
    public int loyaltyPoints;
    public String registrationDate;
    public int totalOrders;
    public double totalSpent;
    public String lastLoginDate;
    public boolean isVerified;
    public String dateOfBirth;
    public String gender;
    public List<String> communicationPreferences;
}
