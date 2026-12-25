package com.example.db_pro;


import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

public class FeedBack {

    private final SimpleStringProperty text;
    private final SimpleIntegerProperty rate;


    public FeedBack(String text, int rate) {
        this.text = new SimpleStringProperty(text);
        this.rate = new SimpleIntegerProperty(rate);
    }

    // getters
    public String getText() {
        return text.get();
    }

    public int getRate() {
        return rate.get();
    }

    public SimpleStringProperty textProperty() {
        return text;
    }

    public SimpleIntegerProperty rateProperty() {
        return rate;
    }
}
