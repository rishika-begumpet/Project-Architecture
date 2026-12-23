package com.stschool.architecture.ui;

import com.stschool.architecture.controller.CustomerController;
import com.stschool.architecture.model.Customer;
import com.stschool.architecture.util.ScannerUtil;

import java.util.Scanner;

public class CustomerUI {
    public void registerform(){
        Scanner scanner = ScannerUtil.getScanner();
        System.out.print("Enter your name: ");
        String name = scanner.next();
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        System.out.print("Enter your gender: ");
        String gender = scanner.next();
        System.out.print("Enter your address: ");
        String address = scanner.next();
        System.out.print("Enter your city: ");
        String city = scanner.next();
        System.out.print("Enter your country: ");
        String country = scanner.next();
        System.out.print("Enter your phone: ");
        String phone = scanner.next();
        System.out.print("Enter your email: ");
        String email = scanner.next();
        ScannerUtil.closed();
        Customer customer = new Customer(name,age,gender,address,city,country,phone,email);
        CustomerController customerController = new CustomerController();
        customerController.register(customer);
    }
}
