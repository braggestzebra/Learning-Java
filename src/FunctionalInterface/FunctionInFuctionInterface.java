package FunctionalInterface;
import java.util.function.Function;

public class FunctionInFuctionInterface {
    public static void main(String[] args) {
        //Function<String, String> function = (state) -> state.toUpperCase();
        // if you do want to see return ( -> {return state.toUpperCase() };)
        //String result = function.apply("Wisconsin");
        //System.out.println(result);

        //example for 2
        Function<String, Integer> function = (state) -> {
            int num = 5;
            return 100;
        };
        Integer result = function.apply("Wisconsin");
        System.out.println("state is " + result);


    }
}
