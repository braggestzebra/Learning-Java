package OOP;
// multi-level inheritance
// Heiarchical inheritance: more than one child that inherited from a parent class
// Hybrid: is single, heiarchical and multi inheritance is called hybrid inheritance
// Multiple inheritance: a class having more than one parent, java doesnot support this inheritance
// because
// Diamond problem = if more than one parent have same

public class SeasonalEmployee extends PartTimeEmployee{
    public SeasonalEmployee(){
        super();
        System.out.println("seasonal employee constructor is called");
    }

    public static void main(String[] args){
        SeasonalEmployee hari = new SeasonalEmployee();
        hari.setAge((byte) 32);
        hari.setName("Hari Bahaduri Thapa");
        System.out.println("Seasonal employee name is " +hari.getName());
        System.out.println("He is " +hari.getAge() + " years old.");
        hari.setPerHourRate(20.95f);
        hari.setHoursWorked(34.5f);
        hari.TotalHourlyWage();

    }

}
