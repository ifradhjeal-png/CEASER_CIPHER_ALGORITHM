//guess animal game
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Random;

public class Program_6{

    public static ArrayList<Character> Duplicates=new ArrayList<>();

    static String generateWord(String[] pWords)
    {
        // Fully completed function that generates and returns a secret word
        Random random = new Random();
        int randomNumber = random.nextInt(pWords.length);
        String secretWord = pWords[randomNumber];
        return secretWord;
    } // End of generateWord subprogram

    // Add your subprograms here

    public static String Is_length_same(String guess_word,String wordToGuess){
        while(guess_word.length()!=wordToGuess.length()){
            System.out.println("Please enter the same length");
            Scanner sc=new Scanner(System.in);
            guess_word=sc.nextLine();
        }
        return guess_word;
    }

    public static String add_correct_letter(String guess_word,String wordToGuess){
        String correct_letter_store="";
        for(int i=0;i<guess_word.length();i++){
            for(int j=0;j<guess_word.length();j++){
                if((guess_word.charAt(i)==wordToGuess.charAt(j))&&!Duplicates.contains(guess_word.charAt(i))){
                    correct_letter_store+=guess_word.charAt(i);
                    Duplicates.add(guess_word.charAt(i));
                }
            }
        }
        return correct_letter_store;
    }

    public static String add_wrong_letter(String guess_word,String wordToGuess){
        boolean found=false;
        String Wrong_letter_store="";
        for(int i=0;i<guess_word.length();i++){
            for(int j=0;j<guess_word.length();j++){
                found=false;
                if((guess_word.charAt(i)==wordToGuess.charAt(j))&&Duplicates.contains(guess_word.charAt(i))){
                    found=true;
                    break;
                }
            }
            if(!found){
                Wrong_letter_store+=guess_word.charAt(i);
                Duplicates.add(guess_word.charAt(i));
            }
        }
        return Wrong_letter_store;
    }

// ---------------------------------------------------------------------------------------
// End of subprograms and start of main program from here

    public static void main(String[] args){

        // Array of words
        String[]  words = {"antelope","ape","badger","bear","beaver","bison","crocodile","elephant",
                "elk","ferret","goat","goose","kangaroo","llama","lion","monkey","moose",
                "orangutan","shark","snake","tiger","whale","wombat"};

        // Secret word is generated
        String wordToGuess = generateWord(words);
        // Add your main program code here
        String correct_store="";
        String wrong_store="";
        int maximum_attempt=0;
        Scanner sc=new Scanner(System.in);
        maximum_attempt=wordToGuess.length()+3;
        for(int i=0;i<(wordToGuess.length()+3);i++){
            System.out.println("Enter the animal name:");
            String guess_word=sc.nextLine();
            guess_word=Is_length_same(guess_word,wordToGuess);
            guess_word=guess_word.toLowerCase();
            if(guess_word.equals(wordToGuess)){
                System.out.println("The secret word is : "+wordToGuess+" and the number of attempts taken to guess "+maximum_attempt);
                break;
            }else{
                correct_store+=add_correct_letter(guess_word,wordToGuess);
                wrong_store+=add_wrong_letter(guess_word,wordToGuess);
                System.out.println("The correct letter are : "+correct_store+" the wrong letter are : "+wrong_store);
                System.out.println("The number of attempts left : "+(maximum_attempt-1));
            }
            maximum_attempt--;
        }
        if(maximum_attempt==0){
            System.out.println("The game is over!");
            System.out.println("The random word is : "+wordToGuess);
        }
    } // End of main program
} // End of class