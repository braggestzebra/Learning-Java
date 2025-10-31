package loop;

public class ContinueDemo {
    public static void main(String[] args) {
        int years[] = {7,2,3,11,5,12};

        for (var year : years) {
            if (year <= 5) {
                continue; //Skips the year that is less or equal to 5
            }
            System.out.println(year);
        }
    }
}
