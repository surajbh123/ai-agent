package com.example.commonapi.model;

import io.swagger.v3.oas.annotations.media.Schema;

public class Address {

    @Schema(description = "Refer Attribute02 from Address01")
    public String street;
    @Schema(description = "Refer Attribute03 from Address01")
    public String city;
    @Schema(description = "Refer Attribute04 from Address01")
    public String state;
    @Schema(description = "Refer Attribute05 from Address01")
    public String zipCode;
    @Schema(description = "Refer Attribute06 from Address01")
    public String country;
    @Schema(description = "Refer Attribute07 from Address01")
    public String addressType;
}
