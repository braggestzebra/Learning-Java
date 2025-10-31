package methodorfucntion;

import java.util.Scanner;

public class MethodVariations {
    //1. Return type
    //2. Parameter, argument - input

    // Variation
    //1. No return (void), No input (parameter)
     public static void addNumber1(){
         int num1 = 10, num2 = 20;
         int sum = num1 + num2;
         System.out.println("\nThe sum of two numbers is " +sum);
     }
    //2. No return (void) , Having input (parameter)
    public static void addNumber2(int num1, int num2){
        int sum = num1 + num2;
        System.out.println("\nThe sum of two numbers is " +sum);
    }
    //3. Has return (other than void) , no input
    public static int addNumber3(){
        int num1 = 10, num2 = 91;
        int total = num1 + num2;
        return total;
    }

    //4. Has return (other than void), having parameter
    public static double addNumber4(double num1, double num2,double num3){
         double total = num1 + num2 + num3;
         return total;
    }

    public static void main(String[] args) {
       addNumber1();
        Scanner in = new Scanner(System.in);
        System.out.print("\nEnter first number: ");
        int num1 = in.nextInt();
        System.out.print("Enter second number: ");
        int num2 = in.nextInt();
        addNumber2(num1,num2);
        int result = addNumber3();
        System.out.println("The sum of two numbers is " +result);

        System.out.print("\nEnter first number: ");
        double num11 = in.nextDouble();
        System.out.print("Enter second number: ");
        double num22 = in.nextDouble();
        System.out.print("Enter third number: ");
        double num33 = in.nextDouble();
        double result1 = addNumber4(10,20,30);
        System.out.println("The sum of three numbers is " +result1);
    }
}
//using method return arrays, string, boolean