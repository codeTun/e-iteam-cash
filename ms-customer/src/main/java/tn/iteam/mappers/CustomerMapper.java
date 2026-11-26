package tn.iteam.mappers;

import tn.iteam.dto.CustomerDto;
import tn.iteam.entities.Customers;

public class CustomerMapper {

    public static CustomerDto mapToCustomerDto(Customers customer, CustomerDto customerDto) {
        customerDto.setFirstName(customer.getFirstName());
        customerDto.setLastName(customer.getLastName());
        customerDto.setEmail(customer.getEmail());
        customerDto.setMobileNumber(customer.getMobileNumber());
        //customerDto.setEnvironment(customer.getEnvironment());
        return customerDto;
    }

    public static Customers mapToCustomer(CustomerDto customerDto, Customers customer) {
        customer.setFirstName(customerDto.getFirstName());
        customer.setLastName(customerDto.getLastName());
        customer.setEmail(customerDto.getEmail());
        customer.setMobileNumber(customerDto.getMobileNumber());
        //customer.setEnvironment(customerDto.getEnvironment());
        return customer;
    }
} 

 