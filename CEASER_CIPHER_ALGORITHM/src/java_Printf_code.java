public class java_Printf_code {
    public static void main(String[] args) {

        //full sentence
        System.out.printf("Hello world my name is %s  %nI have %d apples %nEach price is $%.3f","Mikat",80,5.678);
        System.out.println();
        System.out.printf("%2$+,.2f%n", 5.6789, 1234.56);
        System.out.printf("%+,.2f", 1234.56);
    }
}