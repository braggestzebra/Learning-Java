package exception;

public class ExceptionDemo {
    public static void main(String[] args) {
        int num1= 5, num2= 0;
        String name = null;
        System.out.println("program Started");
      //  System.out.println(5/0); //pre-termination as there is error on this line
        // we will use try as an example
        try {
            System.out.println (num1/num2);
            System.out.println(name.length());
                    } catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {
            e.printStackTrace();
            System.out.println("Exception caught" + e.getMessage());
             }catch (NullPointerException e) {
            e.printStackTrace();
            System.out.println("New exception caught " + e.getMessage());
            }catch (Exception e) {
            System.out.println("Global Exception caught" + e.getMessage());

             } finally {
            System.out.println("Finally block is executed");
        }
        System.out.println("program ended");
        // as the user doesn't understand the error and as the error is handled it is called exception handling
    }
}
