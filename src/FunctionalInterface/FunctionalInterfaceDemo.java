package FunctionalInterface;

// it needs to have only one abstraction method
@FunctionalInterface // you can have this or not (but having this will, just mark)

public interface FunctionalInterfaceDemo {

    //abstract methods
    public void test(String name);

    public default void display() { //you can multiple one with body
        System.out.println("test");
    }
}
