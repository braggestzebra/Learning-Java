package StreamAPI;

import java.util.Comparator;
import java.util.List;

public class StringStream {
    public static void main(String[] args){
        List<String> states = List.of("Texas", "Minnesota","Ohio","California", "Florida", "New York", "Utah","Vermont","Virginia","Washington",
                "Arizona","Alaska");
        //var length = states.size(); // taking the length of the list
        states.stream() //Functional Approach
               // .skip(length-2) // last 2 value will be outcome
                .distinct() // will remove the duplicate value from the list


                //.map(state -> state.toUpperCase())
                //.filter(state -> state.startsWith("V"))
                //.skip(2)//will skip 2 value
                //.filter(state -> state.endsWith("a"))
                //.limit(3) //will take 3 value
                .sorted() //(comparator.reverseOrder()) can be used to reverse the order
                .forEach(state-> System.out.println(state));
        //Map take function if you see map has the function
    }
}
