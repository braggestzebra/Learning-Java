package strings;

public class StringBuilderDemo {
    public static void main(String[] args) {
        //StringBuilder is same as StringBuffer
        // StringBuilder is fast as it asynchronous
        StringBuilder builder = new StringBuilder();
        builder.append("Ram");
        System.out.println(builder.hashCode());
        builder.append(" thapa");
        System.out.println(builder.hashCode());
        System.out.println("Name is "+builder.toString());


    }
}
