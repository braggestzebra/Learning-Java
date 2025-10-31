package loop;

public class ForSquareTenNN {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {//you can use var[var automatically detects the data type]
            var square = i * i;//math.pow(1,2)
            System.out.println("The square of  1st 10 natural numbers  is " + square);
        }
    }
}
