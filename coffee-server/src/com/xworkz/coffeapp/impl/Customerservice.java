package com.xworkz.coffeapp.impl;

import com.xworkz.coffeapp.dto.CustomerDto;
import com.xworkz.coffeeapp.dto.CafeteriaDto;

public interface Customerservice {
    void validateAndSave(CustomerDto customerDto);
}
