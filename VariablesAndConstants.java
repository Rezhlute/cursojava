public class VariablesAndConstants {
    public static void main(String[] args) {
        // Variable declaration and initialization
        String name = "Alice";
        System.out.println(name);
        name = "Bob";
        System.out.println(name);
        // name = 100; // This line would cause a compile-time error
        int age = 30;
        System.out.println(age);
        //Constant declaration
        final String EMAIL = "rezh@gmail.com";
        // email = ""; // This line would cause a compile-time error because email is a constant (final variable)"
        System.out.println(EMAIL);
        var email = "mail@email.com";
        //var email = 123; // This line would cause a compile-time error because email is already defined as a String
        System.out.println(email);  
        var number = 123;
        System.out.println(number);
    }
    
}
