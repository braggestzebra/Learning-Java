package arrays;

import java.util.Arrays;

public class ArrayDemo {
    public static void main(String[] args) {
        //Array declaration
        // Datatype[] variable_name or Datatype Variable_name[]
        float[] marks;

        marks= new float[5]; //create/occupy memory block
        //Array initializtion
        marks[0] = 71.5f;
        marks[1] = 92.5f;
        marks[2] = 63.5f;
        marks[3] = 74.5f;
        marks[4] = 85.5f;

        System.out.println(Arrays.toString(marks));

        // for (int mark : marks) {
        //System.out.println(mark);
        //}


        //System.out.println("Marks of the Array: " + marks.());
    }

}
