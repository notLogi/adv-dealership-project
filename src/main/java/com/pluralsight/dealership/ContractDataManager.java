package com.pluralsight.dealership;

import java.io.*;

public class ContractDataManager {
    private static final String FILE_NAME = "contracts.csv";

    public void saveContract(Contract contract){

        try(BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))){
            if(contract instanceof SalesContract){
                String financialOptionString = (((SalesContract) contract).isFinanceOption()) ? "YES" : "NO";

                writer.write("SALE|" + contract.getContractDate() + "|" + contract.getName() + "|" + contract.getEmail() + "|" + contract.getVehicleSold().getVin() + "|" + contract.getVehicleSold().getYear() + "|" + contract.getVehicleSold().getMake()
                + "|" + contract.getVehicleSold().getModel() + "|" + contract.getVehicleSold().getVehicleType() + "|" + contract.getVehicleSold().getColor() + "|" + contract.getVehicleSold().getOdometer() + "|" + contract.getVehicleSold().getPrice() + "|"
                + ((SalesContract) contract).getSalesTaxAmount() + "|" + ((SalesContract) contract).getRecordingFee() + "|" + ((SalesContract) contract).getProcessingFee() + "|" + String.format("%.2f", contract.getTotalPrice()) + "|" + financialOptionString + "|" + String.format("%.2f", contract.getMonthlyPayment()) + "\n");

                System.out.println("Vehicle " + contract.getVehicleSold().getVin() + " sold!");
            }
            else if(contract instanceof LeaseContract){
                writer.write("LEASE|" + contract.getContractDate() + "|" + contract.getName() + "|" + contract.getEmail() + "|" + contract.getVehicleSold().getVin() + "|" + contract.getVehicleSold().getYear() + "|" + contract.getVehicleSold().getMake()
                        + "|" + contract.getVehicleSold().getModel() + "|" + contract.getVehicleSold().getVehicleType() + "|" + contract.getVehicleSold().getColor() + "|" + contract.getVehicleSold().getOdometer() + "|" + contract.getVehicleSold().getPrice() + "|"
                        + ((LeaseContract) contract).getExpectedEndingValue() + "|" + ((LeaseContract) contract).getLeaseFee() + "|" + contract.getTotalPrice() + "|" + contract.getMonthlyPayment() + "\n");

                System.out.println("Vehicle " + contract.getVehicleSold().getVin() + " leased!");
            }
        } catch (Exception e) {
            System.err.println("Contract file not detected.");
        }
    }
}
