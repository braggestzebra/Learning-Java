package exception;

import java.util.Scanner;

public class ThrowsDemo {
    public static void VoterValidator(byte age) throws InvalidVoterException {
        if (age < 18){
            throw new InvalidVoterException("Sorry Invalid voter");
                  //System.out.println("Invalid age to vote");
            } else {
                    System.out.println("Valid age to vote");
        }
    }

    public static void main(String[] args) {
    Scanner in = new Scanner(System.in);
    System.out.println("Please enter your age:");
    byte age = in.nextByte();
    try {
        VoterValidator(age); // if there are different area then you need to use throws in those area
        //but if it is inside the same one then we can use the same one
    } catch (InvalidVoterException e) {
        System.out.println(e.getMessage());
    }
    System.out.println("validation completion");
    }

}
