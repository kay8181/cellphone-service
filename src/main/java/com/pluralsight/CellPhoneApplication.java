package com.pluralsight;

import java.util.Scanner;

public class CellPhoneApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CellPhone cp1 = new CellPhone ();
        CellPhone cp2 = new CellPhone ();
        CellPhone cp3 = new CellPhone ();
        CellPhone cp4 = new CellPhone ();
        CellPhone cp5 = new CellPhone ();

        System.out.println("What is the serial number?");
        int serialNumber = scanner.nextInt();
        System.out.println("What is the phone model?");
        scanner.nextLine();
        String model = scanner.nextLine();
        System.out.println("Who is the carrier?");
        String carrier = scanner.nextLine();
        System.out.println("What is the phone number?");
        String phoneNumber = scanner.nextLine();
        System.out.println("Who is the owner of the phone?");
        String owner = scanner.nextLine();

        cp1.setSerialNumber(serialNumber);
        cp1.setModel(model);
        cp1.setCarrier(carrier);
        cp1.setPhoneNumber(phoneNumber);
        cp1.setOwner(owner);

        System.out.println("Serial Number: " + cp1.getSerialNumber());
        System.out.println("Model: " + cp1.getModel());
        System.out.println("Carrier: " + cp1.getCarrier());
        System.out.println("Phone Number: " + cp1.getPhoneNumber());
        System.out.println("Owner: " + cp1.getOwner());





    }
}
