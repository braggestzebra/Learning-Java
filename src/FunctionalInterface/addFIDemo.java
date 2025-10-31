package FunctionalInterface;

@FunctionalInterface
public interface addFIDemo {

    public int add(int a, int b);

    public default void display() {
        System.out.println("test");
    }

}
