package com.stschool.architecture.controller;

import com.stschool.architecture.model.Customer;

public class CustomerController {

    public void register(Customer  customer){
        System.out.println("Controller  Called ");
        System.out.println("Name : " + customer.name);
        System.out.println("Age : " + customer.age);
        System.out.println("Gender : "  +customer.gender);
        System.out.println("Email : " + customer.email);
        System.out.println("Phone : " + customer.phone);
        System.out.println("Address : " + customer.address);
        System.out.println("City : "  + customer.city);
        System.out.println("Country : " + customer.country);
    }
}
