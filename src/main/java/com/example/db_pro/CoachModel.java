package com.example.db_pro;
import javafx.scene.control.CheckBox;

public class CoachModel {




        private CheckBox select;
        private int uid;
        private String firstname;
        private String lastname;
        private String phone;
        private String email;

        public CoachModel(int uid, String firstname, String lastname, String phone, String email) {
            this.uid = uid;
            this.firstname = firstname;
            this.lastname = lastname;
            this.phone = phone;
            this.email = email;
            this.select = new CheckBox();
        }

        public CheckBox getSelect() { return select; }
        public int getUid() { return uid; }
        public String getFullname() { return firstname + " " + lastname; }
        public String getPhone() { return phone; }
        public String getEmail() { return email; }
    }



