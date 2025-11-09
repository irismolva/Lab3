import java.util.Random;
import java.util.Scanner;
public class Lab3{
    public static void main(String[] args){
        Random randomGenerator= new Random ();
        Scanner sc= new Scanner (System.in);
        int r= randomGenerator.nextInt(100);
        int hour= randomGenerator.nextInt(24);
        int minute= randomGenerator.nextInt(60);
        System.out.println("The random generated time is: " + hour + ":" + minute);
        if (hour>minute) {
            System.out.println(hour);
        } else{
                        System.out.println(minute);

        }
    }
}
//irismolva
