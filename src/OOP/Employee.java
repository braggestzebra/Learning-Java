package OOP;

// Building blocks of object oriented programming/ OOP features, characteristics
//1. Encapsulation = collection of related data and method together in same class
//2. Inheritance = is a mechanism where one object aquires all the properties and behaviours of parent object
//3. Polymorphism
//4. Abstraction
public class Employee {
    // Encapsulation: as the data and method are grouped together in a single class
   private String name;
   private String address;
   private String email;
   private String phone;
   private Double Salary;
   private Byte age;
   private String company;

    // encapsulation will states that all data types are made private
    // to create gate setter

    public void setAge(Byte a){
        this.age = a;
    }
    public Byte getAge(){
        return this.age;
    }
    public void setSalary(Double s){
        this.Salary = s;
    }
    public Double getSalary(){
        return this.Salary;
    }
    public void setName(String n){
        this.name = n;
    }
    public String getName(){
        return this.name;
    }
    public void setAddress(String a){
        this.address = a;
    }
    public String getAddress(){
        return this.address;
    }
    public void increaseSalary(){
        Double salary = this.Salary;
        salary += salary * 0.10;
        this.Salary = salary;

    }
    public void decreaseSalary(){

    }
    public Employee(){
        super();
        System.out.println("Employee constructor is called");
    }

    public void calculateTax(){}
    public static void main(String[] args){
        Employee ram = new Employee();
        ram.setAge((byte) 20);
        System.out.println("age is " +ram.getAge());
        ram.setAddress("Victoria");
        System.out.println("address is " +ram.getAddress());

    }
}
