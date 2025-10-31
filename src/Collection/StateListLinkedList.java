package Collection;

import java.util.Iterator;
import java.util.List;

public class StateListLinkedList {
    public static void main(String[] args) {
        List<String> stateList = new java.util.LinkedList<>();
        stateList.add("Virginia");
        stateList.addAll(List.of("Texas","Minnesota", "New York", "Florida","California","Georgia"));


        System.out.println(stateList.size());
        //System.out.println(stateList.isEmpty());
        //stateList.remove("Texas"); // will remove Texas
        //stateList.clear(); // will remove all
        //stateList.removeAll(List.of("Texas", "New York"));
        //System.out.println(stateList.contains("Florida"));

        Iterator iterator = stateList.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next()); // next will take the value
        }
        // for (String state : stateList) {
        //   System.out.println(state);
        // System.out.println(stateList.get(2));
        //}
    }
}

