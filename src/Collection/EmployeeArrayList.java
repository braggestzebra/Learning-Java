package Collection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class EmployeeArrayList {
    public static void main(String[] args) {
        List<Employee> employeeList = new ArrayList<>();
        employeeList.add(new Employee("Alice Theoder"));
        employeeList.add(new Employee("Hritik Pradhan"));
        employeeList.add(new Employee("Alina Shrestha"));

        //employeeList.remove(0);
        employeeList.add(new Employee("Rajesh hamal"));

        Iterator<Employee> iterator = employeeList.iterator();
        System.out.println(employeeList.size());

        // Iterate and print each employee
        while (iterator.hasNext()) {
            if (iterator.next().getName().equals("Rajesh Hamal")){
                iterator.remove();
            }
                    //Employee emp = iterator.next(); // fetch the next Employee object
            //System.out.println(emp);

        }
    }
}