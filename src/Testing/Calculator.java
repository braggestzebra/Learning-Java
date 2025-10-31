package Testing;

public class Calculator {

    public int sum(int n1, int n2) {
        int total = n1+n2;
        return total;
    }
    public double product(double n1, double n2, double n3) {
        double prod = n1*n2*n3;
        return prod;
    }
    public boolean checkEvenOrOdd(int num) {
        return num % 2 == 0 ? true : false;
    }
}
//hw
//try unit test
