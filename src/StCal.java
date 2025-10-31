import java.util.Scanner;


public class StCal {
    public static void main(String[] args) {
        int num1,num2;
        char op;

        System.out.println("Please select an Operator that you want to perform");
        System.out.println("1. For Addition = +");
        System.out.println("2. For Subtraction = -");
        System.out.println("3. For Multiplication = *");
        System.out.println("4. For Division = / ");
        System.out.println("5. For power ^ ");
        System.out.println("6. For Square root sqrt ");
        System.out.println("Please enter your choice: ");
        Scanner in = new Scanner(System.in);
        op = in.next().charAt(0);
        System.out.println("Please enter the first number");
        num1 = in.nextInt();
        System.out.println("Please enter the second number");
        num2 = in.nextInt();

        switch (op) {
            case '+':
                System.out.println(num1 + num2);
                break;
            case '-':
                System.out.println(num1 - num2);
                break;
            case '*':
                System.out.println(num1 * num2);
                break;
            case '/':
                if (num2 != 0) {
                    System.out.println(num1 / num2);
                } else {
                    System.out.println(" !!!!!!! ERROR !!!!!!!");
                    System.out.println(" the 2nd number cannot be zero");
                }
                    break;
            case '^':
                System.out.println(Math.pow(num1, num2));
                break;
            default:
                System.out.println(" !!!!!!! ERROR !!!!!!!");
                System.out.println("Please enter a valid choice");
                break;
        }

    }
}
