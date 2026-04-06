//Key creator for database
// Q04b



import java.io.Console;
import java.util.Scanner;

public class Progam_5
{
    public static void main(String[] args)
    {
        // ------------------------------------------------------
        // Write your code below this line
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a word :");
        String word=sc.nextLine();
        System.out.print("Enter the whole number:");
        int whole_num=sc.nextInt();
        System.out.print("Enter the decimal number:");
        double decimal_num=sc.nextDouble();
        String Reversed_word="";
        String key="";
        if(word.length()==2){
            for(int i=word.length()-1;i>=0;i--){
                Reversed_word+=word.charAt(i);
            }
            String str_whole_num=String.valueOf(whole_num);
            String str_decimal_num=String.valueOf(decimal_num);
            key=str_whole_num+Reversed_word+str_decimal_num.charAt(0);
            System.out.println(key);
        }else{
            System.out.println("error message");
        }
    }
}
