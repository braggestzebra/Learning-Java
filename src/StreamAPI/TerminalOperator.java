package StreamAPI;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class TerminalOperator {
    public static void main(String[] args){
        List<String> states = List.of("Texas", "Minnesota","Ohio","California", "Florida", "New York", "Utah","Vermont","Virginia","Washington",
               "Arizona","Alaska");

        boolean anyMatch = states.stream()
               //.allMatch(state -> state.startsWith("V")); //allmatch is on boolean (boolean allmatch = states.stream())
        .anyMatch(state -> state.startsWith("V")); // any one state start with V
        //.noneMatch(state -> state.startsWith("V")); //none match is on boolean
        System.out.println(anyMatch);

        //Optional <String> st = states.stream()
               // .filter(state -> state.startsWith("V"))
                //.FindFirst();
                //.FindAny()
                //.collect(Collectors.toList());

       // System.out.println(st.get());


  //      List<String> newStates = states.stream()
        //states.stream()
  //              .filter(state -> state.startsWith("V"))
   //             .distinct()
     //           .collect(Collectors.toList()); //collects the data to list (collectors is a class)
       //         System.out.println(newStates);
    }
}
