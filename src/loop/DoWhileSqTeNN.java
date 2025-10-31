package loop;

public class DoWhileSqTeNN {
    public static void main(String[] args) {
        int i = 0;
        do{
            int square = i*i;
            i++;
            System.out.println("The square of  1st 10 natural numbers  is " + square);
        }while(i <= 10);
    }
}
