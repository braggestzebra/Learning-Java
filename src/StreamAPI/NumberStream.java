package StreamAPI;

import java.util.List;
import java.util.Optional;

public class NumberStream {
    public static void main(String[] args){
        List<Integer> nums = List.of(10,23,400,123,3,45);
        var total = nums.stream()
        .reduce(0, (n1 , n2) -> n1 + n2);
        System.out.println(total);
       // var total = nums.stream().count()
       // System.out.println(total);

        // Integer min = nums.stream()
                //Optional  min = nums.stream() if you want to use optional

             //   .min(Integer::compareTo).get(); // then you can use //.min(Integer::compareTo);
        //.max(Integer::compareTo).get(); for max (compare to compare all the elements to the list
        //System.out.println("min is " +min);

    }
}
