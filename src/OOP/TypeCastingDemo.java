package OOP;

public class TypeCastingDemo {
    public static void  main(String[] args){
        //Implicit/widening casting => automatically handled by compiler
        int num = 5;
        double d = num;
//        byte -> short -> int -> long -> float -> double

        //Explicit/Narrowing casting => Programmer
        double d1 = 5.2;
       // int i1 = d1; //as the data is gonna be lost the system doesnot automatically convert
        // we force the casting
        int i1 = (int) d1;
        System.out.println("i1 is " +i1);
    }
}
