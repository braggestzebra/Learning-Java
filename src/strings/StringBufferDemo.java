package strings;

public class StringBufferDemo {
    public static void main(String[] args) {
        //Stringbuffer is Synchronous
        // one at a time use due to which it is slow
        // low chances of data corruption as it can be access one at a time
        StringBuffer sb = new StringBuffer();
        sb.append("Ram");
        System.out.println(sb.hashCode());
        sb.insert(3," kaji ");
        //sb.delete(0,3); will delete
        sb.append(" thapa");
        System.out.println(sb.hashCode());

        //if you want to print the vaule
        System.out.println(sb);

        // imagine you want string buffer to string variable
        String fullName = sb.toString();
    }
}
