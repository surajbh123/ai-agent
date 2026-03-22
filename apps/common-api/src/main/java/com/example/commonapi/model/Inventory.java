package com.example.commonapi.model;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

public class Inventory {
    @Schema(description = "totalItems is referring to Attribute01")
    public int totalItems;
    @Schema(description = "status is referring to Attribute02")
    public String status;
    @Schema(description = "items is referring to Attribute03")
    public List<InventoryItem> items;
}
