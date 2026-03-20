package com.example.commonapi.model;

import java.util.List;

public class TrackingInfo {
    public String trackingNumber;
    public String carrier;
    public String status;
    public String estimatedDeliveryDate;
    public List<TrackingEvent> events;
}
