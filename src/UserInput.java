import java.util.Scanner;

public class UserInput {
    public static void main(String[] args) {
       String name;
       byte age;

       Scanner in = new Scanner(System.in);
       System.out.println("Enter your name: ");
       name = in.nextLine();
       System.out.println("Enter your age: ");
       age = in.nextByte();
        in.nextLine();
       System.out.println("Please enter your gender: M or F ");
       char gender = in.nextLine().charAt(0);

       if (gender == 'M' || gender == 'F') {
           System.out.println("Your gender is" + gender);
           }
       else {
           System.out.println("Your gender is incorrect, Gender needs to be 'M' or 'F'.");
       }

       System.out.println("Hi " + name + " how are you doing? you are " + age + " years old." + gender);
    }
}
