package OOP.Abstraction;

public class Circle extends Shape{
    private Float radius;

    @Override
    public void calculateArea() {
        float area = (float) (Math.PI * Math.pow(radius, 2));
        System.out.println("the area of circle is " + area);
    }
    @Override
    public void calculatePerimeter() {
        float perimeter = (float) (2 * Math.PI * radius);
        System.out.println("the perimeter of circle is " + perimeter);
    }
    @Override
    public void calculateVolume() {
        System.out.println("the volume of circle is " + 0);
    }
    public static void main(String[] args){
        Circle circle = new Circle();
        circle.radius = 5f;
        circle.calculateArea();
    }
}
//do it for rectangle, square, triangle

