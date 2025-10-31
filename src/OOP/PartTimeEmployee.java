package OOP;
//Inheritance example
public class PartTimeEmployee extends Employee {
    //parent/super-class/main-class -> employee
    //child/sub-class/Derived-class -> PartTimeEmployee

    private Float perHourRate;
    private Float hoursWorked;

    public void setPerHourRate(Float p){
        this.perHourRate = p;
    }
    public Float getPerHourRate(){
        return this.perHourRate;
    }
    public void setHoursWorked(Float h){
        this.hoursWorked = h;
    }
    public Float getHoursWorked(){
        return this.hoursWorked;
    }
    //this attribute are his personal method
    public void TotalHourlyWage(){
        System.out.println("Total wages earned " +(perHourRate * hoursWorked));
    }
    public PartTimeEmployee(){
        super();
        System.out.println("part time employee constructor is called");
    }

    public static void main(String[] args){
        PartTimeEmployee Hari = new PartTimeEmployee();
        Hari.setAge((byte) 32);
        Hari.setName("Hari Bahaduri Thapa");
        System.out.println("Part-time employee name is " +Hari.getName());
        System.out.println("He is " +Hari.getAge() + " years old.");
        Hari.setPerHourRate(17.50f);
        Hari.setHoursWorked(34.5f);
        Hari.TotalHourlyWage();

    }
}
