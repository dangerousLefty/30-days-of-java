package day_3;

import java.util.Arrays;
import java.util.List;

public class Exercise1 {

    public static void stringProcessor(String input){

        System.out.println("=== String Processor ===");
        System.out.println("Original sentence: "+ input);

        //count the number of words
        String[] wordArray = input.split(" ");
        System.out.println("Number of words: " + wordArray.length);

        //find the longest word
        String longestWord = "";
        for (String word : wordArray){
            int length = 0;

            if (word.length() > longestWord.length()) {
                longestWord = word;
                length = word.length();
            }
        }
        System.out.println("Find the longest word: " + longestWord);

        String reversedWord = " ";
        //Reverse the sentence
        for (int i = wordArray.length - 1; i > -1; i--){
            reversedWord += wordArray[i] + " ";
        }
        System.out.println("Reverse the sentence: " + reversedWord);

        //count vowels & consonants
        int vowles = 0;
        int consonants = 0;

        String lowercase = input.toLowerCase();
        for (int charPtr = 0; charPtr < lowercase.toCharArray().length; charPtr++){
            List<Character> vowelList = List.of('a', 'e', 'i', 'o', 'u');
            char temp = lowercase.charAt(charPtr);

            if (temp >= 'a' && temp <= 'z'){
                if (vowelList.contains(temp)){
                    vowles++;
                }
                else {
                    consonants++;
                }
            }
        }
        System.out.println("Vowels: "+vowles+", " + "Consonants: "+consonants);

    }

    public static void main(String[] args) {

        stringProcessor("Java Programming is Amazing");

    }
}
