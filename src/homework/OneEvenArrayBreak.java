package homework;

import java.util.Scanner;

public class OneEvenArrayBreak {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the size of the array");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Please enter the elements of the array");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Here are the even elements of the array");
        for (int i = 0; i < n; i++) {
            if (arr[i] % 2 == 0) {
                break;
            }
            System.out.println(arr[i]);
        }

    }
}
