package com.example.commonapi.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Geolocation {
    @JsonProperty("country_code")
    public String countryCode;

    @JsonProperty("city")
    public String city;

    @JsonProperty("latitude")
    public double latitude;

    @JsonProperty("longitude")
    public double longitude;

    @JsonProperty("state")
    public String state;
}
