// Q06

import java.util.Objects;

public class program_3
{
    public static void main(String[] args)
    {
        String[][] tblWords = {{"apple", "banana"},
                {"wrist", "leg"},
                {"blue", "yellow"},
                {"speaker", "keyboard"},
                {"lavender", "tulip"},
                {"pencil", "chalk"},
                {"apartment", "house"},
                {"bottom", "top"},
                {"snow", "fog"},
                {"beach", "mountain"},
                {"car","driver"},
                {"", ""}};

        String word1 = "newspaper";
        String word2 = "book";

        // ----------------------------------------------
        // Write your code below this line
        int count=1;
        String Replace_1="word1";
        String Replace_2="word2";
        String longest_word="";
        char First_char_one=' ';
        char First_char_two=' ';
        for(int i=0;i< tblWords.length;i++){
            String str1="";
            String str2="";
            if(tblWords[i][0].isEmpty() && tblWords[i][1].isEmpty()){
                System.out.printf("%-10d %-10s %-10s\n", count, Replace_1, Replace_2);
                break;
            }
            for(int j=1;j<tblWords[i].length;j++){
                First_char_one=tblWords[i][0].charAt(0);
                First_char_two=tblWords[i][1].charAt(0);
                if(tblWords[i][j-1].length()>tblWords[i][j].length()){
                    longest_word=tblWords[i][j-1];
                }else{
                    longest_word=tblWords[i][j];
                }
            }
            if(First_char_one<First_char_two){
                System.out.printf("%-10d %-10s %-10s\n", count, tblWords[i][0], tblWords[i][1]);
                System.out.printf("%-10s %-10s %-10s\n"," "," ",longest_word);

            }
            else {
                str1=tblWords[i][1];
                str2=tblWords[i][0];
                System.out.printf("%-10d %-10s %-10s\n", count, tblWords[i][0], tblWords[i][1]);
                System.out.printf("%-10s %-10s %-10s\n"," "," ",longest_word);
                System.out.printf("%-10s %-10s %-10s %-10s\n"," "," ",str1,str2);
            }
            count++;
        }
    }
}
