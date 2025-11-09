import java.util.Random;
import java.util.Scanner;
public class calculator {
    public static void main(String[] args){
        Random rg= new Random();
        Scanner sc= new Scanner(System.in);
        int x= rg.nextInt(999);
        int y= rg.nextInt(999);
        System.out.println("Please enter 1,2,3 or 4: ");
        int a= sc.nextInt();
        switch(a){
        case 1:
            System.out.println("The numbers are "+ x + " and "+ y + " and the sum is: "+ (x+y));
            break;
        case 2:
            System.out.println("The numbers are "+ x + " and "+ y + " and the difference is "+ (x-y));
            break;
        case 3:
            System.out.println( "The numbers are "+ x + " and "+ y + " and the product is "+ (x*y));
            break;
        case 4:
            System.out.println( "The numbers are "+ x + " and "+ y + " and the division is "+ (x/y));
            break;
        default:
            System.out.println("Invalid input");
            break;
        } if(y==0){
            System.out.println("DIVISION BY ZERO OS NOT ALLOWED");
        }
    }

}
//irismolva
