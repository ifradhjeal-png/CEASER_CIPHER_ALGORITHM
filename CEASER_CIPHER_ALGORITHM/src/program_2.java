import java.util.*;

//Temperature conversion program

public class program_2 {

    public static int convert_celsius_to_fahrenheit(String temp){
        int int_temp= Integer.parseInt(temp.substring(1));
        double Fahrenheit=int_temp*1.8+32;
        return (int) Fahrenheit;
    }

    public static int convert_fahrenheit_to_celsius(String temp){
        int int_temp=Integer.parseInt(temp.substring(1));
        double Celsius=(int_temp-32)/1.8;
        return (int) Celsius;
    }

    public static void main(String[] args) {
        String[] tbl_city = {
                "Reggane", "Cairo", "New Delhi", "Muscat",
                "Athens", "Barcelona", "Havana", "Phoenix",
                "Brisbane", "Darwin"
        };

        String[] tbl_temp = {"C39","C28","C34","C35","C29","F79","F84","F95","F77","F81"
        };

        Scanner input=new Scanner(System.in);
        boolean found=false;
        int total_celsius=0;
        int total_fahrenheit=0;
        int count_celsius=0;
        int count_fahrenheit=0;
        int average_celsius=0;
        int average_fahrenheit=0;
        System.out.println("Enter the city name:");
        int celsius=0;
        int fahrenheit=0;
        String city=input.nextLine();
        city=city.toLowerCase();

        for(int i=0;i< tbl_city.length;i++){
            if(tbl_city[i].toLowerCase().equals(city)){
                System.out.println("Enter the temperature in either celsius or Fahrenheit of the city : ");
                String temp=input.nextLine();
                tbl_temp[i]=temp;
                found=true;
            }
        }
        if(!found){
            System.out.println("Error message!");
        }
        String[][] temp_city= new String[tbl_temp.length][3];
        for(int i=0;i<tbl_temp.length;i++){
            if(tbl_temp[i].charAt(0) == 'C'){
                fahrenheit=convert_celsius_to_fahrenheit(tbl_temp[i]);
                temp_city[i][0]=tbl_city[i];
                temp_city[i][1]=tbl_temp[i].substring(1);
                temp_city[i][2]= String.valueOf(fahrenheit);
                total_celsius+=Integer.parseInt(tbl_temp[i].substring(1));
                count_celsius++;
            }else{
                celsius=convert_fahrenheit_to_celsius(tbl_temp[i]);
                temp_city[i][0]=tbl_city[i];
                temp_city[i][1]= String.valueOf(celsius);
                temp_city[i][2]=tbl_temp[i].substring(1);
                total_fahrenheit+=Integer.parseInt(tbl_temp[i].substring(1));
                count_fahrenheit++;
            }
        }
        System.out.printf("%-15s %-15s %-15s\n", "City", "Celsius", "Fahrenheit");
        System.out.println("-----------------------------------------------------");
        for(int i=0;i<temp_city.length;i++){
            System.out.printf("%-15s %-15s %-15s\n",temp_city[i][0],temp_city[i][1],temp_city[i][2]);
        }
        System.out.println("---------------------------------------------------");
        average_celsius=total_celsius/count_celsius;
        average_fahrenheit=total_fahrenheit/count_fahrenheit;
        System.out.printf("%-15s %-15d %-15d\n", "overall Average", average_celsius, average_fahrenheit);
    }
}