package Debugging;


public class Calculator {
    public static void main(String[] args) {
        int num1 = 80;
        int num2 = 9;
//        System.out.println(num1);
//                System.out.println(num2);
//                int sum = num1 - num2; //the red dot is breakpoint
//        System.out.println("sum is " +sum);
        //lets do else if
        if (num1 > num2) {
            System.out.println(num1 + " is greater than " + num2);
        } else {
            System.out.println(num2 + " is less than " + num1);
        }
    }

}
//the breakpoint will make the system stop if there is an error while debugging, it is done by coder the breakpoint will not
//debug the error or fix the error, coder uses it when there is a doubt (mute breakpoint will run the system without stopping)
//
