package com.example.commonapi.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;


@Data
@Builder
public class Geolocation {
    public String countryCode;
    public String city;
    public double latitude;
    public double longitude;
    public String state;
}
