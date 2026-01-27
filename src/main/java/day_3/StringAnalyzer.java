package day_3;

public class StringAnalyzer {

    public static void myStringAnalyzer(String input){

        System.out.println("=== String Analyzer ===");

        //Display the original text
        System.out.println("Original Text: " + input);

        //Get and display the length of the string
        System.out.println("Length: "+input);

        //Get and display the first and last characters
        System.out.println("First character: " + input.charAt(0));
        System.out.println("Last character: " + input.charAt(input.length()-1));

        //Convert the string to uppercase and lowercase
        System.out.println("Uppercase: "+input.toUpperCase());
        System.out.println("Lowercase: "+input.toLowerCase());

        //Check if the string contains "Java"
        System.out.println("Contains 'Java'?: " + input.contains("Java") );

        //Check if the string starts with "Hello"
        System.out.println("Starts with 'Hello'?: " + input.startsWith("Hello"));

        //Check if the string ends with "World"
        System.out.println("Ends with 'World'?: " + input.endsWith("World"));
    }

    public static void main(String[] args) {

        myStringAnalyzer("Hello Java World");

    }
}
