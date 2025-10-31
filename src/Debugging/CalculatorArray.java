package Debugging;


public class CalculatorArray {
    public static void printState(String state){
        System.out.println(state);
        System.out.println("test");
        System.out.println("completed");
    }
    public static void main(String[] args) {
        String[] states = {"Virginia", "Texas", "Ohio", "California", "Minnesota", "New York", "Wyoming"};
        for (String state : states) {
            String s = state.toUpperCase();
            printState(s);
        }
    }
}
