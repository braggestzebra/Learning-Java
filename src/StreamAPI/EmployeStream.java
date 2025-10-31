package StreamAPI;


import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;


public class EmployeStream {
    public static void main(String[] args){
        List<Employe> employes= List.of(
                new Employe(28, "Rajan Giri", "TX", "rajan@gmail.com", "123-456-7890",
                        75000.0, "IT", 'M'),
                new Employe( 30, "Monica Hitman", "NY", "monica@gmail.com", "987-654-3210",
                        90000.0, "HR", 'F' ),
                new Employe( 40, "Hannah Baker", "TX", "hannah.baker@example.com", "549-527-2985",
                        137650.77, "Marketing", 'F'),
                new Employe(25, "Bethany Clark", "NY", "bethany.clark@example.com", "191-734-2020",
                        117037.75, "Finance", 'F'),
                new Employe( 26, "Alex Johnson", "CA", "alex.johnson@example.com", "208-673-9904",
                        68460.74, "Engineering", 'M'),
                new Employe( 38, "George Martin", "TX", "george.martin@example.com", "161-456-1027",
                        60064.7, "IT", 'M')
        );
        //employe having maximum salary
        Employe minSalaryEmployee = employes.stream()
                .min(Comparator.comparing(Employe::getSalary))
                .get(); //tostring override needs to be used to get the value
        System.out.println(minSalaryEmployee);

        //Employe having maximum salary
        Employe maxSalaryEmployee = employes.stream()
                .max(Comparator.comparing(Employe::getSalary))
                .get();
        System.out.println(maxSalaryEmployee);

        //Female Employe
        List<Employe> femaleEmployees = employes.stream()
                .filter(emp -> emp.getGender() == 'F') // Correct comparison for Character
                .collect(Collectors.toList());

        // ✅ Displaying Female Employee Names
        System.out.println("\nFemale Employees:");
        femaleEmployees.forEach(emp -> System.out.println(emp.getName()));

    }
}
