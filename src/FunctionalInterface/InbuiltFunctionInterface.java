package FunctionalInterface;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class InbuiltFunctionInterface {
    public static void main(String[] args) {
        Consumer<String> consumer = (name) -> System.out.println(name.toUpperCase());
        consumer.accept("ram");

        BiConsumer<String, Integer> biConsumer = (name, age) -> System.out.println(name.toUpperCase() + " " + age);
        biConsumer.accept("raju", 20);
    }
}
