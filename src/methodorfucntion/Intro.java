package methodorfucntion;
// methods is a block of code that performs specific task. there are two types of method-() paranthesis is method
// 1. in-build or pre-defined method - eg:.toLowerCase()
// 2. User defined or custom method : eg: CheckEvenOdd()
import java.util.Scanner;

public class Intro {

    public static void CheckEvenOdd(int num) { //method signature
        if ( num % 2 == 0) { //method body or method definition
            System.out.println("The number" +num+" is even");
        }else {
            System.out.println("The number " +num+" is odd");
        }
    }
    public static void main(String[] args) {
        Scanner in= new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num1 = in.nextInt();
        CheckEvenOdd(num1);


    }
}
