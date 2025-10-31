package loop;

import java.math.BigInteger;

public class DoProductHuN {
    public static void main(String[] args) {
        BigInteger product = BigInteger.ONE;
        int i= 1;
        do{
            product = product.multiply(BigInteger.valueOf(i));
            i++;
            System.out.println("The product of  1st hundred natural numbers  is " + product);
        }while(i <= 100);
    }
}
