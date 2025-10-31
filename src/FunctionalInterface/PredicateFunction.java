package FunctionalInterface;
import java.util.function.BiPredicate;
import java.util.function.Predicate;

public class PredicateFunction {
    public static void main(String[] args){
        Predicate<Integer> Predicate = (n) -> n%2==0;
        System.out.println("is even " +Predicate.test(100));

        BiPredicate<String,String> BiPredicate = (s1,s2) -> s1.length() == s2.length();
        boolean result = BiPredicate.test("Ram", "Krishna");
        System.out.println("S1 is longer than S2 is " +result);
    }
}
