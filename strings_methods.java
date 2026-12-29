import java.util.Scanner; 

public class strings_methods {
    public static void main(String[] args) {
       String name = "Sumit";
       System.out.println(name.length()); //Length of string
       System.out.println(name.toLowerCase()); //String to lowercase
       System.out.println(name.toUpperCase()); //String to Uppercase
       String future = "   Sumit Ghotane will definetly marry Anshika gagan Pandey";
       System.out.println(future.trim()); //remove blank space from start and end
       System.out.println(name.substring(2)); // string which starts from index number 2
       System.out.println(name.replace("m","i")); //Replace character in the given string
       String name2 = "Anshika";
       System.out.println(name.startsWith("Su")); // Check weather it start with given string and returns True or False
       System.out.println(name.equalsIgnoreCase("Harry")); // Check given string is same or not and ignore case of string
       System.out.println(name.equals(name2));//Check given string and Case is important.
    }
}