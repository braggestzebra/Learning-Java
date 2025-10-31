package exception;

import java.util.Scanner;

public class UnderageToDrinkNSmoke {
    public static void InvalidDrinkingORSmokingAge(byte age) throws InvalidDrinkNSmokeException {
        if (age < 21) {
            throw new InvalidDrinkNSmokeException("Invalid age to drink or smoke");
        } else {
            System.out.println("Choose a drink or smoke");
        }
    }
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            System.out.println("Please enter your age:");
            byte age = in.nextByte();
            try {
                InvalidDrinkingORSmokingAge(age);
            } catch (InvalidDrinkNSmokeException e) {
                System.out.println(e.getMessage());
            } finally {
                System.out.println("Age validation completed");
                 }
        }
}
