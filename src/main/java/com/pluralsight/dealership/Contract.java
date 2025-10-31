package com.pluralsight.dealership;

public abstract class Contract {
    private String contract;
    private String name;
    private String email;
    private Vehicle vehicleSold;
    private double totalPrice;
    private double monthlyPayment;

    public Contract(String contract, String name, String email, Vehicle vehicleSold) {
        this.contract = contract;
        this.name = name;
        this.email = email;
        this.vehicleSold = vehicleSold;
    }

    public String getContract() {
        return contract;
    }

    public void setContract(String contract) {
        this.contract = contract;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Vehicle getVehicleSold() {
        return vehicleSold;
    }

    public void setVehicleSold(Vehicle vehicleSold) {
        this.vehicleSold = vehicleSold;
    }
    public abstract double getTotalPrice();

    public abstract double getMonthlyPayment();
}
