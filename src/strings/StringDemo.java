package strings;

public class StringDemo {
    public static void main(String[] args) {
        //1. Using String literal
        // Stores String in String pool
        String name = "Raju thapa";
        String address = "Virginia";
        String Course = "Java";

        //2. using new keyword
        // creates new object whenever new keyword is used everytime
        String name1 = new String("Raju thapa");
        String address1 = new String("Virginia");
        String Course1 = new String("Java");
        //don't use this

    }
}
