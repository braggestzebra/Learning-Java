import java.util.Scanner;

public class MathOpr {
    public static void main(String[] args) {
        int x,y,multi,sum,sub;
        double div,pow;
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the value of x: ");
        x = in.nextInt();
        System.out.println("Enter the value of y: ");
        y = in.nextInt();
        multi = x * y;
        sum = x + y;
        div = (double)x / y;
        sub = x - y;
        pow = Math.pow(x,y);
        double rm = x % y;
        System.out.println("The multiplication of "+ x  +" & " + y + " is " + multi);
        System.out.println("The addition of "+ x  +" & " + y + " is " + sum);
        System.out.println("The division of "+ x  +" & " + y + " is " + div);
        System.out.println("The subtraction of "+ x  +" & " + y + " is " + sub);
        System.out.println("The power of "+ x  +" to " + y + " is " + pow);
        System.out.println("The remainder of "+ x  +" to " + y + " is " + rm);
    }
}
