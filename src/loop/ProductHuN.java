package loop;

import java.math.BigInteger;

public class ProductHuN {
    public static void main(String[] args) {
        BigInteger product = BigInteger.ONE ;
        for (int i = 1 ; i < 100 ; i++){
            product = product.multiply(BigInteger.valueOf(i));
            System.out.println("The product of  1st hundred natural numbers  is " + product);
        }

    }
}
