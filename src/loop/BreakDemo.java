package loop;

public class BreakDemo {
    public static void main(String[] args) {
        int years[] = {11,2,3,4,4,12};
        for (int i = 0; i <= 6; i++) {
            System.out.println("I is "+i);
            if (years[i] > 5) {
                System.out.println("Your year is " +years[i]);
                break;

            }
        }
    }
}
