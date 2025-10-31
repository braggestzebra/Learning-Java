package loop;

import java.math.BigInteger;

public class WhileProdHuN {
    public static void main(String[] args) {
        int i = 1;
        BigInteger product = BigInteger.ONE;

        while (i <= 100) {
            product = product.multiply(BigInteger.valueOf(i));
            i++;
        }
            System.out.println("The product of  1st hundred natural numbers  is " + product);
    }
}
