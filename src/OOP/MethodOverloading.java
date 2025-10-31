package OOP;
//compileTime Polymorphism
// method overloading is either changing data type or arguments
public class MethodOverloading {
    public void add(){}

    public void add( int n1, int n2){}
    public void add( double n1, int n2){}

    public void add(int n1, int n2, int n3){}

    public static void main(String[] args){
        MethodOverloading Mol = new MethodOverloading();
        Mol.add();
        Mol.add(2,3);
        Mol.add(3,4,5);

    }
}
