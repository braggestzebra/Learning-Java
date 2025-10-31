package OOP;

public class Person {
    String fullName;
    String Address;
    String Email;
    Long Phone;
    Float Salary;
    String Gender;
    Float height;
    Float weight;
    int age;
    // this attributes or properties

    // Method or behavior / Action
    // what a person can do (should be in verb)
    public void speak() {
        System.out.println(this.fullName+ " is speaking");
    }
    //public void eat() {}
    //public void walk() {}

    public static void main (String[] args) {
        //let's work on object/instance
        //the class Person above signifies all the person in the world
        //Object Creation Syntax
       // ClassName objectName = new ClassName(); //() is a constructor
        Person alina = new Person(); // alina is an object name or reference variable // needs to be camelcase
        // new Person() is Constructor (came from construct means it is building)
        // is a special type of method that share the same name as the class and lacks a return type
        // it always needs to be in form class_name object_Name = new class_name();
        alina.fullName = "Alina Shrestha";
        alina.Address = "VA";
        alina.Email = "whoknows@gmail.com";
        alina.Phone = 123456789L;
        alina.Salary = 20000.0f;
        alina.Gender = "Female";
        alina.height = 5.2f;
        alina.weight = 86.5f;
        alina.age = 27;

        //type of constructor
        //1.default Constructor does not take any parameter, It automatically adds

        //2. Parameterized Constructor has a Parameter
        // eg: Scanner sc = new Scanner(System.in) is parameterized constructor
        // Dot (.) => it is used to access the members.
        Person bishal = new Person();
        bishal.fullName = "Bishal Shrestha";
        bishal.Address = "VA";
        bishal.Email = "Nooneknows@gmail.com";
        bishal.Phone = 123456789L;
        bishal.Salary = 40000.0f;
        bishal.Gender = "Male";
        bishal.height = 5.2f;
        bishal.weight = 86.5f;
        bishal.age = 27;

        alina.speak();
        bishal.speak();
    }


}
