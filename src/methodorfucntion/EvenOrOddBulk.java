package methodorfucntion;

import java.util.Scanner;

public class EvenOrOddBulk {

    public static void CheckEvenOddBulk(int [] nums) {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] % 2 == 0) {
                System.out.println("The number " + nums[i] + " is even");
            }else {
                System.out.println("The number " + nums[i] + " is odd");
            }
        }
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("please enter the size of the array");
        int size = in.nextInt();
        System.out.println("please enter the elements of the array");
        int [] num = new int[size];
        CheckEvenOddBulk(num);

    }
}
