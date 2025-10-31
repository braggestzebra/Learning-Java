import java.util.Scanner;

public class RelationalOp {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Enter the value of x: ");
        int x = in.nextInt();
        System.out.println("Enter the value of y: ");
        int y = in.nextInt();

        System.out.println(x + " is greater than " + y + ": " + (x > y));
        System.out.println(x + " is less than " + y + ": " + (x < y));
        System.out.println(x + " is equal to " + y + ": " + (x == y));
        System.out.println(x + " is greater than and equal to" + y + ": " + (x >= y));
        System.out.println(x + " is less than and equal to " + y + ": " + (x <= y));
    }
}
