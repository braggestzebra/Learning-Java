package OOP.Abstraction;

public class TriangleAbs extends Shape{
    private float base, height,length;

    @Override
    public void calculateArea() {
        System.out.println("The area of triangle is " + (base * height)/2);


    }
    @Override
    public void calculatePerimeter() {
        System.out.println("the perimeter of triangle is " + (base + height + length));

    }
    @Override
    public void calculateVolume() {
        System.out.println("the volume of triangle is " + 0);
    }
    public static void main(String[] args){
        TriangleAbs triangle = new TriangleAbs();
        triangle.base = 5f;
        triangle.height = 3f;
        triangle.length = 4f;
        triangle.calculateArea();
        triangle.calculatePerimeter();

    }
}
