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

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public abstract class CustomerMapper {

    public CustomerMapper() {
    }

    /**
     * Maps userId from ECommerceEvent to User entity
     * @param event Source Avro event
     * @return User entity with userId mapped
     */
    @Mapping(source = "userId17", target = "userId")
    public abstract User toUser(ECommerceEvent event);

    /**
     * Maps customerId and userId from ECommerceEvent to CustomerInfo entity
     * @param event Source Avro event
     * @return CustomerInfo entity with customerId and userId mapped
     */
    @Mapping(source = "customerId03", target = "customerId")
    @Mapping(source = "userId17", target = "userId")
    public abstract CustomerInfo toCustomerInfo(ECommerceEvent event);
}

