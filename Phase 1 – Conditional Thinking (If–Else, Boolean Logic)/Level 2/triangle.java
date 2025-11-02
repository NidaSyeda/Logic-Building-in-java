
import java.util.Scanner;

// 1. Take three sides and check if they form a valid triangle.
public class triangle{
    public static void main(String[] args){
        try(Scanner sc = new Scanner(System.in)){
            System.out.println("Enter 1st side of triangle: ");
            double s1 = sc.nextDouble();
            System.out.println("Enter 2nd side of triangle: ");
            double s2 = sc.nextDouble();
            System.out.println("Enter 3rd side of triangle: ");
            double s3 = sc.nextDouble();
            if(s1+s2 > s3 && s2+s3 > s1 && s1+s3 > s2){
                System.out.println("It is a valid triangle");
            }
            else{
                System.out.println("Not a valid triangle");
            }

        }
    }
}