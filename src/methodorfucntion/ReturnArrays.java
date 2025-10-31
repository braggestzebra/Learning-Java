package methodorfucntion;

import java.util.Scanner;

public class ReturnArrays {
    public static int arrays (int[] a, int[] b) {
        int totalsum = 0;

        for (int num : a) {
            totalsum += num;
        }
        for (int num : b) {
            totalsum += num;
        }
        return totalsum;

    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Please enter the first array size: ");
        byte ArrSize1 = in.nextByte();
        System.out.println("Please enter the second array size: ");
        byte ArrSize2 = in.nextByte();
        int[] arr1 = new int[ArrSize1];
        int[] arr2 = new int[ArrSize2];
        System.out.println("Please enter the "+ ArrSize1 + "elements of the arrays: ");
        for (int i = 0; i < ArrSize1; i++) {
            arr1[i] = in.nextInt();
        }
        System.out.println("Please enter the "+ ArrSize2 +"elements of the arrays: ");
        for (int i = 0; i < ArrSize2; i++) {
            arr2[i] = in.nextInt();
        }
       int result = arrays(arr1,arr2);
        System.out.println("The sum of the two arrays is " +result);
    
    }
    
}
