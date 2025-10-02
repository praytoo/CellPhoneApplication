package com.pluralsight;

import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class CellPhoneApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CellPhone CellPhone = new CellPhone(){
        };
        System.out.println("What is the serial number?");
        CellPhone.setSerialNumber(scanner.nextInt());
        scanner.nextLine();
        System.out.println("What model is the phone?");
        CellPhone.setModel(scanner.nextLine());
        System.out.println("Who is the carrier?");
        CellPhone.setCarrier(scanner.nextLine());
        System.out.println("What is the phone number?");
        CellPhone.setPhoneNumber(scanner.nextLine());
        System.out.println("Who is the owner of the phone?");
        CellPhone.setOwner(scanner.nextLine());
        System.out.println("Serial Number: " + CellPhone.getSerialNumber());
        System.out.println("Model: " + CellPhone.getModel());
        System.out.println("Carrier: " + CellPhone.getCarrier());
        System.out.println("Phone Number: " + CellPhone.getPhoneNumber());
        System.out.println("Owner: " + CellPhone.getOwner());
    }

}
