import java.util.ArrayList;
import java.util.Scanner;
import java.util.Vector;

//guessing games about countries and their capital cities

public class Program_7 {

    private static void DisplayMenu(){
        // Completed subprogram that displays the menu
        System.out.println("                Menu               ");
        System.out.println("-----------------------------------");
        System.out.println("[1] Add player name");
        System.out.println("[2] Play guess the capital city");
        System.out.println("[3] End game");
        System.out.println("-----------------------------------");
    }
    // End of DisplayMenu()-------------------------------------------------------------------
    private static int GetMenuChoice(){
        // Completed subprogram that gets and validates the menu choice
        int mChoice = 0;

        // Menu choice is validated
        while (mChoice != 1 && mChoice != 2 && mChoice != 3)
        {
            System.out.print("Enter your menu choice ");
            Scanner input = new Scanner(System.in);
            mChoice = Integer.parseInt(input.nextLine());
        }

        // Valid menu option returned to the main menu
        return mChoice;
    }
    // End of GetMenuChoice()--------------------------------------------------------------------
    private static String AddPlayerName(){
    /* Add your code to:
         ensure a player name is input
         return the player name to the main menu */
        Scanner Input=new Scanner(System.in);
        System.out.println("Enter the name of the player : ");
        return Input.nextLine();

    }
    // End of AddPlayerName()---------------------------------------------------------------------
    private static int GuessCapital(){
		/* Partially completed subprogram to:
         display questions
         check guesses
         return final score */

        // Arrays holding question numbers, countries and their capitals
        int[] questions = { 1, 2, 3, 4, 5 ,6 ,7 ,8, 9 };
        String[] countries = { "England", "France", "Spain", "Italy", "Germany", "Scotland", "Wales", "United Arab Emirates", "China" };
        String[] capitals = { "London", "Paris", "Madrid", "Rome", "Berlin", "Edinburgh", "Cardiff", "Abu Dhabi", "Beijing" };
        Scanner input = new Scanner(System.in);
        // Add your code here

        ArrayList<Integer> Questions_Numbers=new ArrayList<>();

        for(int j=0;j<questions.length;j++){
            Questions_Numbers.add(questions[j]);
        }

        int Total_Attempt=5;
        int Score=0;
        ArrayList<Integer> Questions_Selected_Trackers=new ArrayList<>();
        Scanner Input=new Scanner(System.in);
        String City_Name="";
        for(int i=0;i<Total_Attempt;i++){
            System.out.println("Choose the questions Numbers from 1 to 9 : ");
            int question_number=input.nextInt();
            input.nextLine();
            while (!Questions_Numbers.contains(question_number)){
                System.out.println("Choose a valid question numbers : ");
                question_number= input.nextInt();
                input.nextLine();
            }
            while(Questions_Selected_Trackers.contains(question_number)){
                System.out.println("Each questions Numbers can be selected once!");
                question_number=input.nextInt();
                input.nextLine();
            }
            Questions_Selected_Trackers.add(question_number);
            System.out.println("What is the capital city of  "+countries[question_number-1]);
            City_Name=input.nextLine().toLowerCase();
            if(City_Name.equals(capitals[question_number-1].toLowerCase())){
                Score++;
            }else {
                System.out.println("Incorrect Answer ! ");
                System.out.println("The correct answer is : "+capitals[question_number-1]);
            }
        }
        return Score;
    }
    // End of GuessCapital()------------------------------------------------------------------------
    public static void main(String[] args) throws Exception{
        int menuChoice = 0;
        int score = 0;
        String playerName = "";

        while (menuChoice != 3)
        {
            DisplayMenu();
            menuChoice = GetMenuChoice();

			/* Add your code to:
           call the relevant subprogram if the menu choice is 1 or 2
           display the player name and score  if the menu choice is 3 */
            if(menuChoice==1){
                playerName=AddPlayerName();
            } else if (menuChoice==2) {
                score=GuessCapital();
            }else {
                System.out.println("The player name is : "+playerName);
                System.out.println("The score is : "+score);
            }
        } // End of while
    } // End of main program
} // End of class