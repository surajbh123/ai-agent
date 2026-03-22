package com.example.commonapi.model;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;
import java.util.Map;

public class EcommercePayload {
    @Schema(description = "Refer isAdmin01 from ECommerceEvent")
    public boolean isUserAdmin;
    @Schema(description = "Refer userId17 from ECommerceEvent")
    public String userId;
    public String orderId;
    public String sessionId;
    public long timestamp;
    public String channel;
    public String currency;
    public double totalAmount;
    public double taxAmount;
    public double discountAmount;
    public String promotionCode;
    public String shippingMethod;
    public double shippingCost;
    public CustomerInfo customerInfo;
    public PaymentDetails paymentDetails;
    public List<Product> products;
    public Inventory inventory;
    public TrackingInfo trackingInfo;
    public MarketingInfo marketingInfo;
    public SecurityInfo securityInfo;
    public DeviceInfo deviceInfo;
    public Geolocation geolocation;
    public CustomFields customFields;
}
