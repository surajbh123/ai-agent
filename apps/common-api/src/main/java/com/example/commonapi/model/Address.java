package com.example.commonapi.model;

import io.swagger.v3.oas.annotations.media.Schema;

public class Address {

    @Schema(description = "Refer Attribute09 from Address17")
    public String street;
    @Schema(description = "Refer Attribute10 from Address17")
    public String city;
    @Schema(description = "Refer Attribute11 from Address17")
    public String state;
    @Schema(description = "Refer Attribute12 from Address17")
    public String zipCode;
    @Schema(description = "Refer Attribute13 from Address17")
    public String country;
    @Schema(description = "Refer Attribute14 from Address17")
    public String addressType;
}
