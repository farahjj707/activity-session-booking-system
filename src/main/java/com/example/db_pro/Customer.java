package com.example.db_pro;

import javafx.scene.control.DatePicker;

import java.time.LocalDate;

public class Customer {

    private int id;
    private String firstName;
    private String lastName;
    private LocalDate birth;

    private String email;
    private String phone;
    private String address;
    private String gender;
    private String password;

    public Customer(String firstName, String lastName, LocalDate birth,
                    String email, String phone, String address,String pass ,  String gender) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.birth = birth;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.gender = gender;
        this.password = pass ;
    }

    // Getters + Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public LocalDate getBirth() { return birth; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }
    public String getGender() { return gender; }
    public String getPassword() { return password; }


    public void setFirstName(String fisrtName) { this.firstName = fisrtName; }
    public void setLastName(String LastName) { this.lastName = LastName; }
    public void setBirth(LocalDate birth) { this.birth = birth ; }
    public void setEmail(String e ) { this.email = e ; }
    public void setPhone(String phone) { this.phone = phone ; }
    public void setAddress(String address) { this.address= address; }
    public void setGender(String g ) { this.gender = g ; }
    public void setPassword(String pass) { this.password = pass ; }



}
