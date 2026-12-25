package com.example.db_pro;

import java.sql.Date;

public class Admin {

    private int uid;
    private String FirstName;
    private String LastName;
    private String name;      // full name for JavaFX display
    private String email;
    private String phone;
    private String location;  // maps to 'adress' column
    private String password;  // maps to 'p' column
    private String gender;
    private Date bd;

    public Admin() {}

    public Admin(int uid, String firstName, String lastName, String email,
                 String phone, String location, String password, String gender, Date bd) {
        this.uid = uid;
        this.FirstName = firstName;
        this.LastName = lastName;
        this.name = firstName + " " + lastName;
        this.email = email;
        this.phone = phone;
        this.location = location;
        this.password = password;
        this.gender = gender;
        this.bd = bd;
    }
    public Admin(String first, String last, Date bd, String email, String phone, String address, String password, String gender) {
        this.FirstName = first;
        this.LastName = last;
        this.name = first+ " " + last;
        this.email = email;
        this.phone = phone;
        this.location = address;
        this.password = password;
        this.gender = gender;
        this.bd = bd;
    }
    // uid
    public int getUid() { return uid; }
    public void setUid(int uid) { this.uid = uid; }

    // firstName
    public String getFirstName() { return FirstName; }
    public void setFirstName(String firstName) {
        this.FirstName = firstName;
        updateFullName();
    }

    // lastName
    public String getLastName() { return LastName; }
    public void setLastName(String lastName) {
        this.LastName = lastName;
        updateFullName();
    }

    // name (full name)
    public String getName() { return name; }
    public void setName(String name) {
        this.name = name;
        splitFullName(name);
    }

    private void updateFullName() {
        if (FirstName != null && LastName != null) {
            this.name = FirstName + " " + LastName;
        }
    }

    private void splitFullName(String fullName) {
        if (fullName != null && fullName.contains(" ")) {
            int index = fullName.lastIndexOf(" ");
            this.FirstName = fullName.substring(0, index).trim();
            this.LastName = fullName.substring(index + 1).trim();
        } else {
            this.FirstName = fullName;
            this.LastName = "";
        }
    }

    // email
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    // phone
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    // location / adress
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    // password / p
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    // gender
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    // birth date
    public Date getBd() { return bd; }
    public void setBd(Date bd) { this.bd = bd; }
}
