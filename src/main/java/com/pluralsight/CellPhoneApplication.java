package com.pluralsight;

import java.util.Scanner;

public class CellPhoneApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CellPhone cp1 = new CellPhone ();
        CellPhone cp2 = new CellPhone ();
        //new object and instantiated by calling overloaded constructor
        CellPhone cp3 = new CellPhone (1000000,"iPhone", "T-mobile", "612-000-0000","Bob" );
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

        System.out.println("What is the serial number?");
        int serialNumber2 = scanner.nextInt();
        System.out.println("What is the phone model?");
        scanner.nextLine();
        String model2 = scanner.nextLine();
        System.out.println("Who is the carrier?");
        String carrier2 = scanner.nextLine();
        System.out.println("What is the phone number?");
        String phoneNumber2 = scanner.nextLine();
        System.out.println("Who is the owner of the phone?");
        String owner2 = scanner.nextLine();

        cp1.setSerialNumber(serialNumber);
        cp1.setModel(model);
        cp1.setCarrier(carrier);
        cp1.setPhoneNumber(phoneNumber);
        cp1.setOwner(owner);

        cp2.setSerialNumber(serialNumber2);
        cp2.setModel(model2);
        cp2.setCarrier(carrier2);
        cp2.setPhoneNumber(phoneNumber2);
        cp2.setOwner(owner2);

        display(cp1);
        display(cp2);
        //called displace() of new cell phone
        display(cp3);

        //System.out.println("Serial Number: " + cp1.getSerialNumber());
        //System.out.println("Model: " + cp1.getModel());
        //System.out.println("Carrier: " + cp1.getCarrier());
        //System.out.println("Phone Number: " + cp1.getPhoneNumber());
        //System.out.println("Owner: " + cp1.getOwner());

        cp1.dial(cp2.getPhoneNumber());
        cp2.dial(cp1.getPhoneNumber());
        //dailing new phone from one of the other phones
        cp1.dial(cp3.getPhoneNumber());

    }
    public static void display(CellPhone phone) {
        System.out.println("Serial Number: " + phone.getSerialNumber());
        System.out.println("Model: " + phone.getModel());
        System.out.println("Carrier: " + phone.getCarrier());
        System.out.println("Phone Number: " + phone.getPhoneNumber());
        System.out.println("Owner: " + phone.getOwner());
    //
    }
}
