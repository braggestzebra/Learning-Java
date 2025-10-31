package homework;

import java.util.Scanner;

public class OddArray {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int size = in.nextInt();

        int[] arr = new int[size];
        System.out.println("Enter the " + size + " elements of the array");
        for (int i = 0; i < size; i++) {
            arr[i] = in.nextInt();
        }
        System.out.println("Here are the odd elements of the array");
        for (int i = 0; i < size; i++) {
            if (arr[i] % 2 != 0) {
               continue;
            }
            System.out.print(arr[i] + " ");
        }
    }
}
