package com.example.commonapi.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class CustomFields {
    @JsonProperty("purchase_id")
    public String purchaseId;

    @JsonProperty("items")
    public List<Object> items; // You might want to replace Object with a more specific class
}
