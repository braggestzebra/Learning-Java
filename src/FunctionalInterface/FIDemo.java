package FunctionalInterface;

public class FIDemo {
    public static void main(String[] args) {
        FunctionalInterfaceDemo fi = (Str) -> System.out.println(Str.toUpperCase());//this is lamba expression
        // (->) this is an arrow fuction (the one behind the arrow is definition)
        fi.test("raju");
        fi.test("ram");

        addFIDemo fi1 = (a,b) -> {
            int sum =a+b;
            return sum;
        };
        System.out.println(fi1.add(10, 20));
    }
}
//for regular interface we did
//@override
//public void test(){
//System.out.primtln("hello");
//}
//Lamba expression - we put the definition of variable in method
