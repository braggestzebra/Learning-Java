package OOP;

public class WrapperClass {
    // Primitive -> Wrapper -> defaultValue
      //byte -> Byte -> null
      //short -> Short -> null
      //int -> Integer
      // 0 //long -> Long
      // 0.0//float -> Float
      //double -> Double
      //char -> Character
      //boolean -> Boolean


    public static void main(String[] args){
        int num = 5;
        //boxing -> process of converting primitive type to coresponding wrapper class
        //eg:
        Integer wrapperNum = Integer.valueOf(num);
        Integer autoBoxing = num; //this is do auto boxing for the num

        //unboxing = process of converting wrapper class to primitive class
        //eg:
        int n =autoBoxing;
       //if manual conversiom is required
        int unbox = autoBoxing.intValue();
        System.out.println("num is " +unbox +" & " + autoBoxing);
    }
}
