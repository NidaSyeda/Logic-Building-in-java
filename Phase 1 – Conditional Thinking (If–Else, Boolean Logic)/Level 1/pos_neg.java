
import java.util.Scanner;

// 1. Take a number and print whether it’s positive, negative, or zero. 9999999 

public class pos_neg{
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)){
        System.out.println("Enter a number: ");
        int num = sc.nextInt();
        if (num > 0){
            System.out.println("Number is positive");
        }
        else{
            if (num < 0){
                System.out.println("Number is negative");
            }
            else{
                System.out.println("Number is zero");
            }
        }
        sc.close();
    }
    }
}