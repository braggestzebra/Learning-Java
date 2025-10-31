package methodorfucntion;

import java.util.Scanner;

public class ReturnString {
    public static String returnString(String A , String B) {
        return A +" "+ B;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Please enter the first Name: ");
        String name1 = in.nextLine();
        System.out.println("Please enter the last Name: ");
        String name2 = in.nextLine();
        String result = returnString(name1,name2);
        System.out.println("The full name is " + result);

    }
}
