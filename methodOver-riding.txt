package OOP.Polymorphism;

//Method Overriding = if parent class and child class have same method name
//child class will override the parent class (child class will get priority

// you have multiple class but the one with file name can only be public
class Dog extends Animal{ //child class
    public void makeSound(){
        System.out.println("dog barks");
    }
    public void eat(){
        System.out.println("dog eats meat");
    }

}

public class Animal { //parent class
    private String name;
    private String type;

    public void makeSound(){
        System.out.println("animal makes sound");
    }
    public void eat(){
        System.out.println("animal eats");
    }
    public static void main(String[] args){
        // if you use Dog dog = new Dog(); this is not over-riding the parent class method
        Animal dog = new Dog();// dog method will be called but animal method will be reference as a parent class method
        dog.makeSound();
        dog.eat();
        // if the parent method name/signature is changed, then it will cause errors
        //for example = makeSound in parent class and makeSound1 in child class will give error
    }

}
