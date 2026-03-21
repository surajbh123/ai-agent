package com.example.commonapi.model;

import io.swagger.v3.oas.annotations.media.Schema;

public class Address {

    @Schema(description = "refer attribute street_Attr01A_a")
    public String street;
    @Schema(description = "refer attribute city_Attr01A_b")
    public String city;
    @Schema(description = "refer attribute state_Attr01A_c")
    public String state;
    @Schema(description = "refer attribute zip_Attr01A_d")
    public String zipCode;
    @Schema(description = "refer attribute country_Attr01A_e")
    public String country;
    @Schema(description = "refer attribute addressType_Attr01A_f")
    public String addressType;
}
