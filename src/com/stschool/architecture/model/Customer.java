package com.stschool.architecture.model;

public class Customer {
    public String name;
    public String address;
    public String city;
    public String country;
    public String gender;
    public int age;
    public String phone;
    public String email;
    public Customer(String name, int age, String gender, String address, String city, String country, String phone, String email) {
        this.name = name;
        this.address = address;
        this.city = city;
        this.country = country;
        this.gender = gender;
        this.age = age;
        this.phone = phone;
        this.email = email;
    }



}
