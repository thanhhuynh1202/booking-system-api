package com.thanhhn.bookingsystem.config;

import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.thanhhn.bookingsystem.dto.BookingRequest;
import com.thanhhn.bookingsystem.entity.Customer;

@Configuration
public class ModelMapperConfig {
    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);
        
        modelMapper.typeMap(BookingRequest.class, Customer.class)
        .addMappings(mapper -> mapper.map(BookingRequest::getCustomerEmail, Customer::setEmail))
        .addMappings(mapper -> mapper.map(BookingRequest::getCustomerFullName, Customer::setFullName))
        .addMappings(mapper -> mapper.map(BookingRequest::getCustomerPhone, Customer::setPhone));
        return modelMapper;
    }
}
