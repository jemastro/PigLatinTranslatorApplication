package PigLatin;


import java.util.Locale;

public class Translator {

    public Translator(){};


    public String translateName(String name){
        String firstLetter = name.substring(0, 1);
        name = name.substring(1, 2).toUpperCase() + name.substring(2) + firstLetter.toLowerCase() + "ay ";
        return name;
    }

    public String translateSentence(String word){

        // if word ends with punctuation, add to the end of the word after translating.
        if (word.endsWith("!") || word.endsWith(".") || word.endsWith("?") || word.endsWith(",")) {
            int length = word.length();
            String punct = word.substring(length - 1, length);
            word = word.substring(0, length - 1);
            String firstLetter = word.substring(0, 1);
            word = word.substring(1).toLowerCase() + firstLetter.toLowerCase() + "ay" + punct;
            // if not, just do the regular translation.
        } else {
            String firstLetter = word.substring(0, 1);
            word = word.substring(1) + firstLetter.toLowerCase() + "ay ";
        }
        return word;
    }

}
