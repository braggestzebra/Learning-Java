package StreamAPI;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EmpStreamAPI {
     record Employee(String Gender, String Name, Integer Salary, String Occupation,String Department) {}

    public static void main(String[] args) {
         List<Employee> empList = List.of(
                 new Employee("M","Ashish Sapkota",110000,"Software engineer","Tech"),
                 new Employee("F","Monica Tamang",112000,"Software engineer","Tech"),
                 new Employee("F","Alina Shrestha",220000,"CPA","Accounting"),
                 new Employee("M","Safal Raj Regemi",110000,"Data Analyst","Tech"),
                 new Employee("F","Alisha Shrestha",119000,"Senior Data Analyst","Tech"),
                 new Employee("M","Bishal Shrestha",200000,"Senior Software engineer","Tech"),
                 new Employee("M","Rajesh Hamal",115000,"Actor","Entertainment"),
                 new Employee("F","Pratikshya Rai",117000,"Recuriter","HR")
                 );
         List<Employee> MEmployee = empList.stream()
                // .sorted(Comparator.comparing(Employee::Name))
                 .sorted(Comparator.comparing(Employee::Salary).reversed())
                 .filter(emp-> emp.Gender.equals("M")).toList();

         System.out.println("Male Employees: ");
         MEmployee.forEach(emp-> System.out.println(emp.Name+" makes per annum "+emp.Salary));
         System.out.println();

         List<Employee> FEmployee = empList.stream()
                 .sorted(Comparator.comparing(Employee::Salary).reversed())
                 .filter(emp-> emp.Gender.equals("F")).toList();
         System.out.println("Female Employees: ");
         FEmployee.forEach(emp-> System.out.println(emp.Name + " makes per annum " + emp.Salary));

         Map<String, List<Employee>> empByDept = empList.stream()
                 .collect(Collectors.groupingBy(Employee::Department));
         System.out.println('\n'+"employees by department: ");
         empByDept.forEach((dept, emps) -> {
             System.out.println('\n' +dept + ": ");
             emps.forEach(emp -> System.out.println(emp.Name));
         });


    }
}
