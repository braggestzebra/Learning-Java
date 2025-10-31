package OOP.Abstraction;

public abstract class Shape {

    public abstract void calculateArea(); //abstract method

    public abstract void calculatePerimeter();

    public abstract void calculateVolume();

    public void concreteMethod(){
        System.out.println("this is concrete method");
    }
}
