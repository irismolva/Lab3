import java.util.Scanner;
public class trianglee {
    public static void main (String[] args){
    Scanner sc= new Scanner(System.in);
    System.out.println("Please enter the length of the first side (between 1-500):");
    int a= sc.nextInt();
    System.out.println("Please enter the length of the second side (between 1-500):");
    int b= sc.nextInt();
    System.out.println("Please enter the length of the third side (between 1-500):");
    int c= sc.nextInt();
    System.out.println("a = "+ a);
    System.out.println("b = "+ b);
    System.out.println("c = "+ c);
    if(a<=0 || b<=0 || c<=0){
        System.out.println("INVALID LENGTH");
    } else if(a+b<=c || b+c<=a || a+c<=b){
        System.out.println("NOT A TRIANGLE");
    } else if(a==b && b==c){
        System.out.println("EQUILATERAL");
    } else if(a==b && a!=c || a==c && a!=b){
        System.out.println("ISOSCELES");
    } else if(a!=b && a!=c && b!=c){
        System.out.println("SCALENE");

    }if (!(a+b<=c || b+c<=a || a+c<=b)){
        System.out.println("Perimeter = "+ (a+b+c));

    }
    }

}
//irismolva