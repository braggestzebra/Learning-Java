package loop;

public class Sumhundow {
    public static void main(String[] args) {
        int sum = 0;
        int i = 0;
        do{
            i++;
            sum += i;
        }
        while (i <= 99);//do while runs 1 first without so deduct one in final
        System.out.println("The sum of 0 to 100 is " + sum);
    }
}
//sum 5151