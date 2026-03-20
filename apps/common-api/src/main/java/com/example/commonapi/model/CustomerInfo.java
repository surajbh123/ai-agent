package com.example.commonapi.model;

import java.util.List;

public class CustomerInfo {
    public String customerId;
    public String firstName;
    public String lastName;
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
