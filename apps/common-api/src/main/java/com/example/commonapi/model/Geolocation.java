package com.example.commonapi.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;


@Data
@Builder
public class Geolocation {
    public String countryCode;
    public String city;
    @Schema(description = "Refer Attribute08 from Address01")
    public double latitude;
    @Schema(description = "Refer Attribute09 from Address01")
    public double longitude;
    public String state;
}
