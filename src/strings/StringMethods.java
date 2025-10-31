package strings;

public class StringMethods {
    public static void main(String[] args) {
        String Fname = "Ram";
        String Lname = "thapa";
        System.out.println("Name is "+Fname.toUpperCase());// make all word capital
        System.out.println("Name is "+Fname.toLowerCase());
        System.out.println("Name length is "+Fname.length());
        System.out.println("Name initial is "+Fname.charAt(0));
        System.out.println (Fname.startsWith("R"));
        System.out.println (Fname.endsWith("am"));
        System.out.println (Fname.contains("R"));
        System.out.println (Fname.trim());// trims the open space in left and right like in sql
        System.out.println (Fname.indexOf("R"));// searches for the position of 'R'
        System.out.println (Fname.lastIndexOf("R")); // give the last position of 'R'
        System.out.println (Fname.equals("R"));//compares the strings
        System.out.println (Fname.concat(" ").concat(Lname));
        System.out.println (Fname.equalsIgnoreCase("ram"));
        System.out.println (Lname.isBlank()); // check whether there is any spaces
        System.out.println (Lname.isEmpty()); //check if the data is empty (checks length if zero)
        System.out.println (Fname.repeat(3)); // will repeat the data
        System.out.println (Fname.replace('a','u')); // replaces the old char a and replaces it with u
        System.out.println (Fname.replace("am","x"));// put it as a string to replace mutilple char
        System.out.println (Fname.replaceFirst("R","S"));// replaceFirst focuses on string only
        System.out.println (Fname.substring(0,2));
    }
}
