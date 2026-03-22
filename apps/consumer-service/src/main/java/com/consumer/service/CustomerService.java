package com.consumer.service;

import com.consumer.service.mapper.CustomerMapper;
import com.example.avro.ECommerceEvent;
import com.example.dbcommon.Address;
import com.example.dbcommon.CustomerInfo;
import com.example.dbcommon.User;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class CustomerService {

    private final CustomerMapper customerMapper;

    public CustomerService(CustomerMapper customerMapper) {
        this.customerMapper = customerMapper;
    }


    public User createUser(ECommerceEvent event) {
        return customerMapper.toUser(event);
    }


    public CustomerInfo createCustomerInfo(ECommerceEvent event) {
        return customerMapper.toCustomerInfo(event);
    }


    public CustomerInfo createCustomerInfoWithAddresses(ECommerceEvent event) {
        if (event == null) {
            return null;
        }
        
        CustomerInfo customerInfo = customerMapper.toCustomerInfo(event);
        
        // Map addresses from Avro event
        if (event.getAddresses08() != null && !event.getAddresses08().isEmpty()) {
            List<Address> addresses = customerMapper.toAddressList(event.getAddresses08());
            customerInfo.setAddress(addresses);
        }
        
        return customerInfo;
    }


    public List<Address> createAddresses(ECommerceEvent event) {
        if (event == null || event.getAddresses08() == null) {
            return null;
        }
        return customerMapper.toAddressList(event.getAddresses08());
    }


    public CustomerData createAllEntities(ECommerceEvent event) {
        if (event == null) {
            return null;
        }

        User user = customerMapper.toUser(event);
        CustomerInfo customerInfo = createCustomerInfoWithAddresses(event);
        List<Address> addresses = customerMapper.toAddressList(event.getAddresses08());

        return new CustomerData(user, customerInfo, addresses);
    }


    public static class CustomerData {
        private final User user;
        private final CustomerInfo customerInfo;
        private final List<Address> addresses;

        public CustomerData(User user, CustomerInfo customerInfo, List<Address> addresses) {
            this.user = user;
            this.customerInfo = customerInfo;
            this.addresses = addresses;
        }

        public User getUser() {
            return user;
        }

        public CustomerInfo getCustomerInfo() {
            return customerInfo;
        }

        public List<Address> getAddresses() {
            return addresses;
        }
    }
}
