
import java.util.Scanner;

// 7. Take three numbers and print the largest. 
public class three_large {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)){
            System.out.println("Enter 3 numbers: ");
            int num1 = sc.nextInt();
            int num2 = sc.nextInt();
            int num3 = sc.nextInt();
            if(num1 > num2 && num1 > num3){
                System.out.println(num1 + " is the largest");
            }
            else if(num2 > num1 && num2 > num3){
                System.out.println(num2 + " is largest");
            }
            else{
                System.out.println(num3 + " is the largest");
            }
        }
    }
}
