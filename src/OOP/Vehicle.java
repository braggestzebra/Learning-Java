package OOP;

import java.util.Scanner;

public class Vehicle {

    // Attributes / Properties
    String Make;
    String model;
    int Year;
    String Color;
    String Style;
    String FuelType;
    int NoOfPassengers;
    String EngineNumber;
    Boolean isAutomatic;

    // Method to check if the car is driving
    public void isDriving() {
        boolean Drive;
        System.out.println("Is the car parked in the garage? (true/false)");
        Scanner in = new Scanner(System.in);
        Drive = in.nextBoolean();
        if (Drive == false) {
            System.out.println(this.model + " is out on a drive.");
        } else {
            System.out.println(this.model + " is not in drive.");
        }
    }
    public void applyBrakes() {
        System.out.println("Is the taillight on? (true/false)");
        Scanner in = new Scanner(System.in);
        boolean taillight = in.nextBoolean();
        if (taillight == true) {
            System.out.println("Applying brakes.");
        } else {
            System.out.println("Please turn on the taillight.");
        }
    }
    // Main method
    public static void main(String[] args) {
        Vehicle alinaScar = new Vehicle();
        alinaScar.Make = "Nissan";
        alinaScar.model = "Altima";
        alinaScar.Year = 2018;
        alinaScar.Color = "Silver";
        alinaScar.FuelType = "Gasoline";
        alinaScar.Style = "Sedan";
        alinaScar.NoOfPassengers = 5;
        alinaScar.EngineNumber = "1116756F666K9";
        alinaScar.isAutomatic = true;

        Vehicle bishalScar = new Vehicle();
        bishalScar.Make = "Toyota";
        bishalScar.model = "supra";
        bishalScar.Year = 2002;
        bishalScar.Color = "White";
        bishalScar.FuelType = "Gasoline";
        bishalScar.Style = "2 door";
        bishalScar.NoOfPassengers = 2;
        bishalScar.EngineNumber = "1675H11297J1";
        bishalScar.isAutomatic = false;

        alinaScar.isDriving();
        alinaScar.applyBrakes();
        bishalScar.isDriving();
        bishalScar.applyBrakes();
    }
}
