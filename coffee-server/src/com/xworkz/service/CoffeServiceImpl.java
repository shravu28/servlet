package com.xworkz.service;

import com.xworkz.dto.CoffeeDto;
import com.xworkz.impl.Coffeservice;

public class CoffeServiceImpl implements Coffeservice {

    @Override
    public void validateAndSave(CoffeeDto coffeeDto) {
        System.out.println("Coffee info");
    }
}

