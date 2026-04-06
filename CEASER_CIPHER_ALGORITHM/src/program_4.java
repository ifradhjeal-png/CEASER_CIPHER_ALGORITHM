// Q06

import java.util.Arrays;

public class program_4 {
    static final String SPACE = " "; // Just for reading

    public static void main(String[] args) {
        String[] tbl_breed = {"Red Chittagong", "Sussex", "Dexter", "Abondance",
                "Sahiwal", "Vorderwald", "Ayrshire", "Jersey",
                "Randall", "Alderney", "Carora", "Gloucester"};
        int[] tbl_rating = {1, 2, 3, 2, 3, 1, 2, 1, 2, 1, 3, 2};
        int[] tbl_count = {6, 3, 8, 7, 6, 4, 3, 7, 3, 3, 4, 7};
        double[] tbl_volume = {7.5, 5.7, 11.4, 11.4,
                22.0, 15.2, 21.0, 18.3,
                19.0, 9.0, 23.1, 16.0};
        double[] tbl_dailyVolume = {0.0, 0.0, 0, 0, 0, 0,
                0.0, 0.0, 0.0, 0.0,
                0.0, 0.0, 0.0, 0.0};

        // ----------------------------------------------
        // Write your code below this line
        double daily_volume_Milk_produced=0.0;
        int count_volume_index=0;
        String Breed_Name = "";
        int Highest_Breed_Rating = 0;
        double Volume_OF_Milk = 0.0;
        int Number_OF_breed = 0;
        double daily_volume_milk = 0.0;
        double Highest_daily_volume_milk = 0.0;
        int Rating_breed = 0;
        double Total_volume_OF_Milk=0.0;
        System.out.println("Fields are: Breed, Rating, Volume (Cow), Count, Volume (day)");
        for (int i = 0; i < tbl_breed.length; i++) {
            daily_volume_milk = tbl_count[i] * tbl_volume[i];
            tbl_dailyVolume[i] = daily_volume_milk;
            Total_volume_OF_Milk+=daily_volume_milk;
            System.out.println(tbl_breed[i] + " " + tbl_rating[i] + " " + tbl_volume[i] + " " + tbl_count[i] + " " + tbl_dailyVolume[i]);
        }
        System.out.println("Total : "+Total_volume_OF_Milk+" litres");
        //Finding the highest breed with the highest rating and volume of milk produced per day
        for(int j=0;j<tbl_dailyVolume.length-1;j++){
            if(tbl_dailyVolume[count_volume_index]>daily_volume_milk){
                if(tbl_rating[j]==1){
                    Highest_daily_volume_milk=tbl_dailyVolume[j];
                    Highest_Breed_Rating=tbl_rating[j];
                    Breed_Name=tbl_breed[j];
                    daily_volume_milk=Highest_daily_volume_milk;
                }
            }
            count_volume_index++;
        }
        System.out.println("Recommend breed : "+Breed_Name+" "+"rating : "+Highest_Breed_Rating+" "+"Volume : "+Highest_daily_volume_milk);
    }
}
