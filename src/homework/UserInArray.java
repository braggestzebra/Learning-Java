package homework;

import java.util.Scanner;

public class UserInArray {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Please enter the size of the array");
        int n = in.nextInt();

        int[] arr = new int[n];

        System.out.println("Please enter the " +n +" elements for your the array");
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }
        System.out.println("Here is you array" );
        for (int i = 0; i < n; i++) {
            System.out.println("arr["+i+"] = "+arr[i]);
        }


    }
}
