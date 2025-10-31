package Collection;

import java.util.*;

public class NumberSer {
    public static void main(String[] args) {
        //Set<Integer> num = new HashSet<>(); // does not maintain order
        //Set<Integer> num = new LinkedHashSet<>(); // maintains order
        //Set<Integer> num = new TreeSet<>();// will do acsending order based on the value
        Set<Integer> num = new TreeSet<>(Comparator.reverseOrder());
        num.add(3);
        num.add(5);
        num.add(10);
        num.add(9);
        num.add(6);
        num.add(11);

        Iterator<Integer> iterator = num.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}
