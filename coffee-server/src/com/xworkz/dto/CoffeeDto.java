package com.xworkz.dto;

import java.io.Serializable;
import java.util.Objects;

public class CoffeeDto implements Serializable,Comparable<String> {

    private String type;
    private String price;
    private String quantity;
    private String farmer;
    private String location;

    public CoffeeDto(String type,String price,String quantity,String farmer,String location){
        this.type =type;
        this.price =price;
        this.quantity =quantity;
        this.farmer =farmer;
        this.location =location;
    }

    @Override
    public String toString() {
        return "CoffeeDto{" +
                "type='" + type + '\'' +
                ", price='" + price + '\'' +
                ", quantity='" + quantity + '\'' +
                ", farmer='" + farmer + '\'' +
                ", location='" + location + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CoffeeDto coffeeDto = (CoffeeDto) o;
        return Objects.equals(type, coffeeDto.type) && Objects.equals(price, coffeeDto.price) && Objects.equals(quantity, coffeeDto.quantity) && Objects.equals(farmer, coffeeDto.farmer) && Objects.equals(location, coffeeDto.location);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, price, quantity, farmer, location);
    }

    @Override
    public int compareTo(String o) {
        return 0;
    }
}
