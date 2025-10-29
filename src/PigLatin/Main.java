package PigLatin;

import java.util.Scanner;

public class Main extends Translator {
    public static void main(String[] args) {

Translator newOne = new Translator();

        Scanner newScan = new Scanner(System.in);
        System.out.println("Welcome to Pig Latin Translator! What's your name?");
        String name = newScan.nextLine();
        if (name.isEmpty()){
        do {
            System.out.println("Sorry, I didn't catch that! What's your name?");
            name = newScan.nextLine();
        } while (name.isEmpty()); }
        System.out.println("Hi " + name.substring(0, 1).toUpperCase() + name.substring(1) + ", do you want to translate using Pig Latin?");
        String answer = newScan.nextLine();
        boolean keepGoing = false;
        if (answer.startsWith("Y") || answer.startsWith("y")){
            String pigLatinName = newOne.translateName(name);
            System.out.println("Great! Your name in Pig Latin is " + pigLatinName + "! :)");
            keepGoing = true;
        } else {
            System.out.println("Okay! Come back if you want to translate to Pig Latin :)");
        }

        do {
            System.out.println("Type in a sentence to hear it in Pig Latin!");
            String plSentence = newScan.nextLine();


        } while (keepGoing);
         String firstLetter = name.substring(0, 1);
            name = name.substring(1);
            name = name + firstLetter.toLowerCase() + "ay";
            name = name.substring(0, 1).toUpperCase() + name.substring(1);
            System.out.println("Your name in Pig Latin is " + name + "! :)");
            keepGoing = true;
        } if (keepGoing = false) {
            System.out.println("Ok, come back again if you want to hear your name in Pig Latin!");
        }
        do{
            System.out.println("Type in a sentence to hear it in Pig Latin!");
            String plSentence = newScan.nextLine();
            String[] wordList = plSentence.split(" ");
            System.out.println("Translation Complete!");
            String punct = "";
            for (int i = 0; i < wordList.length; i++){
                String newWord = wordList[i];

                if (newWord.endsWith("!") || newWord.endsWith(".") || newWord.endsWith("?")){
                  int length = newWord.length();
                    punct = newWord.substring(length-1, length);
                    newWord = newWord.substring(0, length - 1);
                } else if (newWord.endsWith(",")){
                    int length = newWord.length();
                    String punctComma = newWord.substring(length-1, length);
                    newWord = newWord.substring(0, length - 1);
                    String firstLetter = newWord.substring(0, 1);
                    newWord = newWord.substring(1) + firstLetter + "ay";
                    System.out.print(newWord + punctComma + " ");
                }

                if (i == wordList.length - 1){
                    String firstLetter = newWord.substring(0, 1);
                    newWord = newWord.substring(1) + firstLetter + "ay";
                    System.out.print(newWord + punct);
                } else if (i == 0) {
                    String firstLetter = newWord.substring(0, 1);
                    newWord = newWord.substring(1) + firstLetter + "ay";
                    System.out.print(newWord.substring(0, 1).toUpperCase() + newWord.substring(1) + " ");
                } else {
                    String firstLetter = newWord.substring(0, 1);
                    newWord = newWord.substring(1) + firstLetter + "ay";
                    System.out.print(newWord + " ");
                }
            }
            System.out.println("");
            System.out.println("Want to try another?");
            if (newScan.nextLine().startsWith("n")){
                keepGoing = false;
            }
              } while (keepGoing);
        }
    }
