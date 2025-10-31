package OOP.Abstraction;

import OOP.Vehicle;
import OOP.Person;

interface test{}
interface test1{}

public class MultipleInheritance extends Vehicle implements iShape,test ,test1{
    @Override
    public void calculateArea() {
        System.out.println("this is calculateArea method");
    }

    @Override
    public void calculatePerimeter() {

    }

    @Override
    public void calculateVolume() {

    }

    @Override
    public void drawShape() {

    }
}
