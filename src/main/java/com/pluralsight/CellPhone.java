package com.pluralsight;

public class CellPhone {
    private int serialNumber;
    private String model;
    private String carrier;
    private String phoneNumber;
    private String owner;

    public CellPhone() {

    }
    public void dial(String phoneNumber){
        System.out.println(owner + "'s phone is calling " + phoneNumber);
    }
    
    public int getSerialNumber() {
        return serialNumber;
    }

    public int setSerialNumber(int serialNumber) {
        this.serialNumber = serialNumber;
        return serialNumber;
    }

    public String getModel() {
        return model;
    }

    public String setModel(String model) {
        this.model = model;
        return model;
    }

    public String getCarrier() {
        return carrier;
    }

    public String setCarrier(String carrier) {
        this.carrier = carrier;
        return carrier;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
        return phoneNumber;
    }

    public String getOwner() {
        return owner;
    }

    public String setOwner(String owner) {
        this.owner = owner;
        return owner;
    }

    public CellPhone(int serialNumber, String model, String carrier, String phoneNumber, String owner) {
        this.serialNumber = serialNumber;
        this.model = model;
        this.carrier = carrier;
        this.phoneNumber = phoneNumber;
        this.owner = owner;
    }
}
