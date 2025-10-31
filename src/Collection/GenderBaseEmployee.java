package Collection;

import java.util.*;

public class GenderBaseEmployee {
    public static void main(String[] args) {
        Map<String, List<Employee>> genderMap = new HashMap<>();
        //List<Employee> emps = new ArrayList<>();
        //emps.add(new Employee("Rajesh"));
        genderMap.put("Male", List.of(new Employee("Rajesh")));
        genderMap.put("Female",List.of(new Employee("Alina")));
        genderMap.put("Other",List.of(new Employee("Hritik")));

    }
    //MMMISSSIIIISSSPIII
    //how many m,s,i,p
    // output should ne m= 1, s=2
}
