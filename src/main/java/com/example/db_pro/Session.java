
package com.example.db_pro;

import javafx.beans.property.*;

public class Session {
    private IntegerProperty price ;
    private StringProperty adress;
    private IntegerProperty id;
    private StringProperty name;
    private StringProperty coachName;
    private StringProperty time;
    private StringProperty tools;
    private IntegerProperty capacity;
    private IntegerProperty realNum;



    private BooleanProperty selected=new SimpleBooleanProperty(false); // ✅ checkbox

    public Session(int id, String name, String coachName, String time, int capacity, int realNum) {
        this.id = new SimpleIntegerProperty(id);
        this.name = new SimpleStringProperty(name);
        this.coachName = new SimpleStringProperty(coachName);
        this.time = new SimpleStringProperty(time);
        this.tools = new SimpleStringProperty(""); // default (IMPORTANT)
        this.capacity = new SimpleIntegerProperty(capacity);
        this.realNum = new SimpleIntegerProperty(realNum);
        this.selected = new SimpleBooleanProperty(false);
        this.price = new SimpleIntegerProperty(0);
        this.adress = new SimpleStringProperty("");

    }

    public Session() {

            this.id = new SimpleIntegerProperty();
            this.name = new SimpleStringProperty();
            this.coachName = new SimpleStringProperty();
            this.time = new SimpleStringProperty();
            this.tools = new SimpleStringProperty();
            this.capacity = new SimpleIntegerProperty();
            this.realNum = new SimpleIntegerProperty();
            this.selected = new SimpleBooleanProperty(false);
        this.price = new SimpleIntegerProperty(0);
        this.adress = new SimpleStringProperty("");
        


    }

    public Session(int id, String name, String coachName, String time,
                   int capacity, int realNum, int price, String tools, String address) {
        this.id = new SimpleIntegerProperty(id);
        this.name = new SimpleStringProperty(name);
        this.coachName = new SimpleStringProperty(coachName);
        this.time = new SimpleStringProperty(time);
        this.capacity = new SimpleIntegerProperty(capacity);
        this.realNum = new SimpleIntegerProperty(realNum);
        this.price = new SimpleIntegerProperty(price);
        this.tools = new SimpleStringProperty(tools);
        this.adress = new SimpleStringProperty(address);
        this.selected = new SimpleBooleanProperty(false);
    }


    /* ===== Getters ===== */
    public int getId() { return id.get(); }
    public String getName() { return name.get(); }
    public String getCoachName() { return coachName.get(); }
    public String getTime() { return time.get(); }
    public String getTools() { return tools.get(); }
    public int getCapacity() { return capacity.get(); }
    public int getRealNum() { return realNum.get(); }
    public boolean isSelected() { return selected.get(); }

    /* ===== Setters ===== */
    public void setName(String value) { name.set(value); }
    public void setTime(String value) { time.set(value); }
    public void setTools(String value) { tools.set(value); }
    public void setCapacity(int value) { capacity.set(value); }
    public void setSelected(boolean selected) {      this.selected.set(selected);

        }
    public void setRealNum(int value) { realNum.set(value); }

    /* ===== Properties (REQUIRED for TableView) ===== */
    public IntegerProperty idProperty() { return id; }
    public StringProperty nameProperty() { return name; }
    public StringProperty coachNameProperty() { return coachName; }
    public StringProperty timeProperty() { return time; }
    public StringProperty toolsProperty() { return tools; }
    public IntegerProperty capacityProperty() { return capacity; }
    public IntegerProperty realNumProperty() { return realNum; }


    public BooleanProperty selectedProperty() {
        return selected;
    }
    public int getAvailableSeats() {
        return capacity.get() - realNum.get();
    }

    public int getPrice() { return price.get(); }
    public IntegerProperty priceProperty() { return price; }


    public void setAdress(String adresss) { adress.set(adresss);
    }
    public String getAddress() {
        return adress.get();
    }



}
