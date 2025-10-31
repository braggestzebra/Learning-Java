package exception;
import java.util.Scanner;

public class VoterValidator {
    public static void main (String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Please enter your age:");
        byte age = in.nextByte();
        try {
        if (age < 18){
            throw new InvalidVoterException("Invalid voter");
            //System.out.println("Invalid age to vote");
        } else {
            System.out.println("Valid age to vote");
        }
        } catch (Exception e) {
            e.printStackTrace();
            }

        System.out.println("validation completion");

    }
}
