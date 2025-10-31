package OOP;

public class VariableScope {
    static int n; //this needs to be static( static means the variable is accessible from anywhere in the class

    int instance; //

    public void test(){

    }
    public static void main(String[] args){
        boolean check = true;
        // if we add int num = 5 then the bottom S.O.P will print 2 different int
        int num = 5;
        if(check){
//            int num = 2; //number is declare inside the block of it is local variable for this block
//            System.out.println(num);
        }
        System.out.println(num);
        System.out.println(n);
        System.out.println(new VariableScope().instance);
    }
}
