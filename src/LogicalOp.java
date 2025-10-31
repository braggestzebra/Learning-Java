import java.util.Scanner;

public class LogicalOp {
    public static void main(String[] args) {
        //and is used for if 2 or more condition needs to be true
        Scanner sc = new Scanner(System.in);
       // System.out.println("Has money ?");
       //boolean HasMoney = sc.nextBoolean();
       // System.out.println("Parent agreed for this plan ?");
       // boolean parentAgreed = sc.nextBoolean();
       // boolean Isgoing = HasMoney && parentAgreed;
        //System.out.println("Am i going "+ Isgoing);

        //OR is used for
        System.out.println("Enter the age ?");
        int age = sc.nextInt();
        if (age > 40) {
            System.out.println("senior citizen");
        }else{
            System.out.println("not a senior citizen");
        }

        System.out.println("Are you student ?");
        boolean IsStudent = sc.nextBoolean();


        boolean EligibleDiscount = (age>40) || IsStudent;
        System.out.println("Will i get discount "+ EligibleDiscount);

    }
}
// do for the voting assigment and use negation as well
