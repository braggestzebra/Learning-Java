package methodorfucntion;

import java.util.Scanner;

public class AddTwoNumb {
    public static void  AddTwoNumb (int num1, int num2){
        int sum = num1 + num2;
        System.out.println("The sum of two numbers is " +sum);
    }
    public static void main(String[] args) {
         Scanner in = new Scanner(System.in);
         System.out.println("Enter the first number: ");
         int num1 = in.nextInt();
         System.out.println("Enter the second number: ");
         int num2 = in.nextInt();
         AddTwoNumb(num1,num2);
    }

}
