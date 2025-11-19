package com.xworkz.coffeapp.dto;

import java.io.Serializable;
import java.util.Objects;

public class CustomerDto implements Serializable,Comparable<String> {

    private String name;
    private String mobile;
    private String flavour;
    private String qty;
    private String pay;

    public CustomerDto(String name,String mobile,String flavour,String qty,String pay){
        this.name=name;
        this.mobile=mobile;
        this.flavour=flavour;
        this.qty=qty;
        this.flavour=pay;
    }


    @Override
    public String toString() {
        return "CustomerDto{" +
                "name='" + name + '\'' +
                ", mobile='" + mobile + '\'' +
                ", flavour='" + flavour + '\'' +
                ", qty='" + qty + '\'' +
                ", pay='" + pay + '\'' +
                '}';
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CustomerDto that = (CustomerDto) o;
        return Objects.equals(name, that.name) && Objects.equals(mobile, that.mobile) && Objects.equals(flavour, that.flavour) && Objects.equals(qty, that.qty) && Objects.equals(pay, that.pay);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, mobile, flavour, qty, pay);
    }

    @Override
    public int compareTo(String o) {
        return 0;
    }
}
