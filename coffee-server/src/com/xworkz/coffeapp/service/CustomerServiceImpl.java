package com.xworkz.coffeapp.service;

import com.xworkz.coffeapp.dto.CustomerDto;
import com.xworkz.coffeapp.impl.Customerservice;

public class CustomerServiceImpl implements Customerservice {
    @Override
    public void validateAndSave(CustomerDto customerDto) {
        System.out.println("customer service info... ");
    }
}
