
import java.util.Scanner;

// 2. Check if a number is even or odd. 
public class even_odd {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)){
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        if (num%2 == 0){
            System.out.println("Number is even");
        }
        else{
            System.out.println("Number is odd");
        }
       
        sc.close();
         }
        }
}
