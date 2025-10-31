package loop;

import java.util.Scanner;

public class Loop {
    public static void main(String[] args) {
        String name;
        Scanner in = new Scanner(System.in);
        System.out.print("Enter your name: ");
        name = in.nextLine();
        for (int i = 0; i <= 10; i++){
            System.out.println("My name is "+ name +" " + i);
        }


    }
}
