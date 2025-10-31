package OOP.Abstraction;

public class Rectangle implements iShape{
    Float length, breadth, width;
    Float area, perimeter, volume;
    public Rectangle(Float length, Float width, Float breadth){
        this.length = length;
        this.breadth = breadth;
        this.width = width;
    }
    @Override
    public void calculateArea() {
        area = length * breadth;
        System.out.println("the area of rectangle is " + area);
    }

    @Override
    public void calculatePerimeter() {
        perimeter = 2 * (length + breadth);
        System.out.println("the perimeter of rectangle is " + perimeter);
    }

    @Override
    public void calculateVolume() {
        volume = length * breadth * width;
        System.out.println("the volume of rectangle is " + volume);

    }
    @Override
    public void drawShape() {
        System.out.println("draw rectangle");

    }
    public static void main(String[] args){
        iShape rectangle = new Rectangle(5f, 3f,4f);
        rectangle.calculateArea();
        rectangle.calculatePerimeter();
        rectangle.calculateVolume();

    }
}
