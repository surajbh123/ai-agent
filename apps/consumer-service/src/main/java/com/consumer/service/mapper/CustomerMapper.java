package com.consumer.service.mapper;

import com.example.avro.Address17;
import com.example.avro.ECommerceEvent;
import com.example.dbcommon.Address;
import com.example.dbcommon.CustomerInfo;
import com.example.dbcommon.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public abstract class CustomerMapper {

    public CustomerMapper() {
    }

    @Mapping(source = "userId17", target = "userId")
    public abstract User toUser(ECommerceEvent event);

    @Mapping(source = "customerId03", target = "customerId")
    @Mapping(source = "userId17", target = "userId")
    public abstract CustomerInfo toCustomerInfo(ECommerceEvent event);

    @Mapping(source = "attribute09", target = "street")
    @Mapping(source = "attribute10", target = "city")
    @Mapping(source = "attribute11", target = "state")
    @Mapping(source = "attribute12", target = "zipCode")
    @Mapping(source = "attribute13", target = "country")
    @Mapping(source = "attribute14", target = "addressType")
    @Mapping(source = "attribute15", target = "latitude")
    @Mapping(source = "attribute16", target = "longitude")
    public abstract Address toAddress(Address17 avroAddress);

    public abstract List<Address> toAddressList(List<Address17> avroAddresses);
}

