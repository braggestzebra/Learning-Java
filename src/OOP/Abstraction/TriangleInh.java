package OOP.Abstraction;

import java.util.Scanner;

public class TriangleInh implements iShape{
    Float base, height,length;

    @Override
    public void calculateArea() {
        System.out.println("the area of triangle is " + (base * height)/2);
    }
    @Override
    public void calculatePerimeter() {
        System.out.println("the perimeter of triangle is " + (base + height + length));
    }
    @Override
    public void calculateVolume() {
        System.out.println(" we can only calculate the volume of triangle if it is a prism");
    }
    @Override
    public void drawShape() {
        System.out.println("draw triangle: not avaiable");
    }
    public static void main(String[] args){
        TriangleInh triangle = new TriangleInh();
        Scanner in= new Scanner(System.in);
        System.out.println("Please enter the base, height and length of triangle");
         triangle.base = in.nextFloat();
         triangle.height = in.nextFloat();
         triangle.length = in.nextFloat();
        triangle.calculateArea();
        triangle.calculatePerimeter();
    }
}
