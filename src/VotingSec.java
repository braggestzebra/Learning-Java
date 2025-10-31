import java.util.Scanner;
import java.time.Year; //calling the Year class from java.time
import java.util.Random;

public class VotingSec {
    public static void main(String[] args) {
        String Fname, Lname;
        int birthYear, age;
        char gender;

        Scanner in = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("Please enter your First name: ");
        Fname = in.nextLine();

        System.out.println("Please enter your Last name: ");
        Lname = in.nextLine();

        System.out.println("Please enter your Gender (M/F/O): ");
        gender = in.nextLine().charAt(0);
        String genderFull;
        if (gender == 'M'|| gender == 'm') {
            genderFull = "Male";
        } else if (gender == 'F' || gender == 'f') {
            genderFull = "Female";
        } else {
            genderFull = "Others";
        }

        System.out.println("Please enter your birth year: ");
        birthYear = in.nextInt();

        // getting the current year
        int currYear = Year.now().getValue(); //Year.now(gets the current year) and get value converts it into int
        //let's calculate the current age
        age = currYear - birthYear;

        //formatting gender


        //Let's generate the Voter ID
        char fInitial = Character.toUpperCase(Fname.charAt(0));
        char lInitial = Character.toUpperCase(Lname.charAt(0));
        int randomNum = rand.nextInt(10_000_000);  // 0 to 9999999
        String sevenDigit = String.format("%07d", randomNum); // ensures leading zeros

        String voterID = "" + fInitial + lInitial + sevenDigit;

        //Displaying the information
        System.out.println("\n--- Voter Info ---");
        System.out.println("Name: " + Fname +" " + Lname );
        System.out.println("Gender: " + genderFull);
        System.out.println("Age: " + age);


        //condition to check the age for voting
        if(age >= 18) {
            System.out.println("You are eligible for voting ✅");
            System.out.println("Please move towards your right");
            System.out.println("Here is your voter ID: " + voterID);
        } else {
            int yearsleft = 18 - age;
            System.out.println("You are still young to vote ");
            System.out.println("Please come after " + yearsleft + " years");
        }

    }
}
