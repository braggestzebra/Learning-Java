package OOP;

import java.util.Optional;

public class OptionalDemo {
    public static void main(String[] args){
//        String name = null;//error
//        if (name != null) {
//            System.out.println(name.length());
//        }
        //Use of Optional means there might me value or not
        //Optional can have any data type
        Optional<String> Name = Optional.ofNullable(null); //Nullable is used to intiate null
        // if there is a name rather than null it provide the value not test
        System.out.println(Name.orElse("test"));
//        if (Name.isPresent()) {
//            System.out.println(Name.get().length());
//        }
//        else{
//            System.out.println("Name is not present");
//        }
    }
}
