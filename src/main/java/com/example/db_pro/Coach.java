package com.example.db_pro;

import javafx.beans.property.*;

public class Coach {

    private IntegerProperty uid = new SimpleIntegerProperty();
    private StringProperty firstname = new SimpleStringProperty();
    private StringProperty lastname = new SimpleStringProperty();
    private ObjectProperty<java.sql.Date> bd = new SimpleObjectProperty<>();
    private StringProperty email = new SimpleStringProperty();
    private StringProperty phone = new SimpleStringProperty();
    private StringProperty address = new SimpleStringProperty();
    private StringProperty password = new SimpleStringProperty();
    private StringProperty gender = new SimpleStringProperty();
    private IntegerProperty coachSpeciality = new SimpleIntegerProperty();
    private StringProperty coachSpecialityName = new SimpleStringProperty();

    public Coach() {}

    public Coach(int uid, String firstname, String lastname, java.sql.Date bd, String email,
                 String phone, String address, String password, String gender, int coachSpeciality) {
        this.uid.set(uid);
        this.firstname.set(firstname);
        this.lastname.set(lastname);
        this.bd.set(bd);
        this.email.set(email);
        this.phone.set(phone);
        this.address.set(address);
        this.password.set(password);
        this.gender.set(gender);
        this.coachSpeciality.set(coachSpeciality);
    }

    public Coach(String firstname, String lastname, java.sql.Date bd, String email,
                 String phone, String address, String password, String gender, int coachSpeciality) {
        this.firstname.set(firstname);
        this.lastname.set(lastname);
        this.bd.set(bd);
        this.email.set(email);
        this.phone.set(phone);
        this.address.set(address);
        this.password.set(password);
        this.gender.set(gender);
        this.coachSpeciality.set(coachSpeciality);
    }

    // --- Getters & Setters ---
    public int getUid() { return uid.get(); }
    public void setUid(int uid) { this.uid.set(uid); }
    public IntegerProperty uidProperty() { return uid; }

    public String getFirstname() { return firstname.get(); }
    public void setFirstname(String firstname) { this.firstname.set(firstname); }
    public StringProperty firstnameProperty() { return firstname; }

    public String getLastname() { return lastname.get(); }
    public void setLastname(String lastname) { this.lastname.set(lastname); }
    public StringProperty lastnameProperty() { return lastname; }

    public java.sql.Date getBd() { return bd.get(); }
    public void setBd(java.sql.Date bd) { this.bd.set(bd); }
    public ObjectProperty<java.sql.Date> bdProperty() { return bd; }

    public String getEmail() { return email.get(); }
    public void setEmail(String email) { this.email.set(email); }
    public StringProperty emailProperty() { return email; }

    public String getPhone() { return phone.get(); }
    public void setPhone(String phone) { this.phone.set(phone); }
    public StringProperty phoneProperty() { return phone; }

    public String getAddress() { return address.get(); }
    public void setAddress(String address) { this.address.set(address); }
    public StringProperty addressProperty() { return address; }

    public String getPassword() { return password.get(); }
    public void setPassword(String password) { this.password.set(password); }
    public StringProperty passwordProperty() { return password; }

    public String getGender() { return gender.get(); }
    public void setGender(String gender) { this.gender.set(gender); }
    public StringProperty genderProperty() { return gender; }

    public int getCoachSpeciality() { return coachSpeciality.get(); }
    public void setCoachSpeciality(int coachSpeciality) { this.coachSpeciality.set(coachSpeciality); }
    public IntegerProperty coachSpecialityProperty() { return coachSpeciality; }

    public String getCoachSpecialityName() { return coachSpecialityName.get(); }
    public void setCoachSpecialityName(String name) { this.coachSpecialityName.set(name); }
    public StringProperty coachSpecialityNameProperty() { return coachSpecialityName; }

    public String getFullName() { return getFirstname() + " " + getLastname(); }
}



