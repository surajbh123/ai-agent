package com.example.dbcommon;

import lombok.Data;

import java.util.List;

@Data
public class CustomerInfo {

    private String customerId;
    private String userId;
    List<Address> address;
}

