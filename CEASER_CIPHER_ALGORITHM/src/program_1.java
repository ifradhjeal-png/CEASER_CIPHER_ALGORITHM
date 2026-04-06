import java.util.*;
public class program_1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int age=0;
        int count=0;
        int total=0;
        double average=0;
        int whole_num_average=0;
        System.out.println("Enter the age in years:");
        age=sc.nextInt();
        while(age!=0){
            total=total+age;
            count++;
            System.out.println("Enter the age in years");
            age=sc.nextInt();
        }
        if(count==0){
            System.out.println("No ages entered");
        }else{
            average= (double) total /count;
            whole_num_average= (int) average;
            System.out.println("You entered "+count+" ages "+" the average age is "+whole_num_average);
        }
    }
}