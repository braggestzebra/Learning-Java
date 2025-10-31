package FunctionalInterface;


import java.util.List;
import java.util.function.Supplier;

public class SupplierFunction {
    public static void main(String[] args){
        Supplier<List<Integer>> supplier = () -> {
            return List.of(1,2,3,4,5);
        };
       List<Integer> list = supplier.get();
        System.out.println(list);
    }
}
