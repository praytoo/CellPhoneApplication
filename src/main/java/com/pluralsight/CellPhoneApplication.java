package com.pluralsight;

import java.util.Scanner;

public class CellPhoneApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CellPhone cellPhone = new CellPhone();
        System.out.println("What is the serial number?");
        cellPhone.setSerialNumber(scanner.nextInt());
        scanner.nextLine();
        System.out.println("What model is the phone?");
        cellPhone.setModel(scanner.nextLine());
        System.out.println("Who is the carrier?");
        cellPhone.setCarrier(scanner.nextLine());
        System.out.println("What is the phone number?");
        cellPhone.setPhoneNumber(scanner.nextLine());
        System.out.println("Who is the owner of the phone?");
        cellPhone.setOwner(scanner.nextLine());
        System.out.println("Serial Number: "+cellPhone.getSerialNumber());
        System.out.println("Model: "+cellPhone.getModel());
        System.out.println("Carrier: "+cellPhone.getCarrier());
        System.out.println("Phone Number: "+cellPhone.getPhoneNumber());
        System.out.println("Owner: "+cellPhone.getOwner());

        CellPhone cellPhone1 = new CellPhone();
        System.out.println(cellPhone1.setSerialNumber(1111111));
        System.out.println(cellPhone1.setModel("iPhone 13"));
        System.out.println(cellPhone1.setCarrier("Verizon"));
        System.out.println(cellPhone1.setPhoneNumber("323-456-7890"));
        System.out.println(cellPhone1.setOwner("Sandra"));

        display(cellPhone1);
        display(cellPhone);

        cellPhone1.dial(cellPhone.getPhoneNumber() );
        cellPhone.dial(cellPhone1.getPhoneNumber() );

    }
    public static void display(CellPhone X) {
        System.out.println("Owner: " + X.getOwner());
        System.out.println("Phone Number: " + X.getPhoneNumber());

    }
}
