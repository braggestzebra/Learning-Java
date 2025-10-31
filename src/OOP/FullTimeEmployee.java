package OOP;
// single level inheritance
public class FullTimeEmployee extends Employee{
    private Float salary;

    public void setsalary(Float s){
        this.salary = s;
    }
    public Float getsalary(){
        return this.salary;
    }
    public void calculateBonus(){
        System.out.println("bonus is " +this.salary * 0.1f + "");
    }
    public FullTimeEmployee(){
        super();
        System.out.println("full time employee constructor is called");
    }

    public static void main(String[] args){
        FullTimeEmployee fullTimeEmployee = new FullTimeEmployee();
        fullTimeEmployee.setAge((byte) 32);
        fullTimeEmployee.setName("Ram Krishna ");
        System.out.println("Full-time employee name is " +fullTimeEmployee.getName());
        System.out.println("He is " +fullTimeEmployee.getAge() + " years old.");
        fullTimeEmployee.setsalary(10000.00f);
        fullTimeEmployee.calculateBonus();

        FullTimeEmployee John = new FullTimeEmployee();
        John.setAge((byte) 25);
        John.setName("Johnny Boy");
        System.out.println("Full-time employee name is " +John.getName());
        John.setsalary(100000.00f);
        John.calculateBonus();
    }

}
