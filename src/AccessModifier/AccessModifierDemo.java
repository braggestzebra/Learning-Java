package AccessModifier;

//Access Specifier or Access Modifier
// there are 4 types of access specifier
//1.Private - mean you can call a fuction in the same class
//2. Public  - mean you can call a fuction in any class
//3. Protected - means you need a subclass to call in other class on different package
//4. default - mean there is no access specifier like public,private,protected
// - you can call it from same package but not from other package

public class AccessModifierDemo {
    private String state = "Virginia";

    private void testMethod(){
        System.out.println("test ");
    }
    public static void main(String[] args) {
        System.out.println(new AccessModifierDemo().state); //if public you can in any other class
        new AccessModifierDemo().testMethod();

    }


}
