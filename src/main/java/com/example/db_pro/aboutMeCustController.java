package com.example.db_pro;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.time.LocalDate;

//import static javax.management.remote.JMXConnectorFactory.connect;

public class aboutMeCustController {

    @FXML private TextField Fname,Lname , phoneF, emailF, passF, locationF;
    @FXML private RadioButton M, F;
    // @FXML private String BD;
    @FXML private Button update;
    @FXML private DatePicker BD;


    private Customer customer ;

    // Set the admin to display in the pop-up
    public void setCust(Customer customer ) {
        if (customer== null) return;
        this.customer  = customer ;

        if (customer.getBirth() != null) {
            BD.setValue(customer.getBirth());
        }



        Fname.setText(customer.getFirstName());
        Lname.setText(customer.getLastName());
        phoneF.setText(customer.getPhone());
        emailF.setText(customer.getEmail());
        passF.setText(customer.getPassword());
        locationF.setText(customer.getAddress());

        if (customer.getBirth() != null) {
            BD.setValue(customer.getBirth());
        }


        if ("M".equals(customer.getGender())) M.setSelected(true);
        else F.setSelected(true);
    }

    @FXML
    void updateAction() {
        try {
            if (customer == null) throw new Exception("Customer not set!");




            // 2️⃣ Update admin object
            //customer.setName(fullName);     // full name for display
            customer.setFirstName(Fname.getText());
            customer.setLastName(String.valueOf(Lname.getText().trim()));
            customer.setPhone(phoneF.getText().trim());
            customer.setEmail(emailF.getText().trim());
            customer.setPassword(passF.getText());
            customer.setAddress(locationF.getText().trim());
            customer.setGender(M.isSelected() ? "M" : "F");

            if (BD.getValue() != null) {
                customer.setBirth(BD.getValue());
            }


            // 3️⃣ Update in database
            CustomerDAO.updateCustomer(customer);

            // 4️⃣ Close the pop-up
            Stage stage = (Stage) update.getScene().getWindow();
            stage.close();

        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Error saving Customer: " + e.getMessage()).show();
            e.printStackTrace();
        }
    }
}