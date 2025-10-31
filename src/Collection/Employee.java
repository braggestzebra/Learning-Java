package Collection;

public class Employee {
    private String name;
    private String state;
    private String email;
    private String phone;
    private float salary;
    private int age;
    private String Company;


    // Constructor
    public Employee(String name) {
        this.name = name;
        this.state = state;
        this.email = email;
        this.phone = phone;
        this.salary = salary;
        this.age = age;
        this.Company = Company;
    }
    public String getName(){
        return name;
    }

    // toString for printing
    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", state='" + state + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", salary=" + salary +
                ", age=" + age +
                ", hotel='" + Company + '\'' +
                '}';
    }
}
