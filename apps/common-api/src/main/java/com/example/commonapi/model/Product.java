package com.example.commonapi.model;

import java.util.List;
import java.util.Map;

public class Product {
    public String productId;
    public String productName;
    public String sku;
    public String gtin;
    public String brand;
    public String category;
    public double price;
    public int quantity;
    public double weight;
    public Dimensions dimensions;
    public String color;
    public String size;
    public String material;
    public boolean isPersonalizable;
    public String personalizationText;
    public String imageUrl;
    public String productUrl;
    public Map<String, String> attributes;
    public List<Review> reviews;
    public SupplierInfo supplierInfo;
    public WarehouseInfo warehouseInfo;
    public List<String> tags;
    public String countryOfOrigin;
    public String warrantyInfo;
    public String returnPolicy;
    public double taxRate;
    public boolean isDigital;
    public String downloadUrl;
}
