
import java.util.Scanner;

// 4. Check if a number is divisible by both 3 and 5. 
public class div_3n5 {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)){
            System.out.print("Enter a number: ");
            int num = sc.nextInt();
            if(num%3 == 0 && num%5 == 0){
                System.out.println("Number is divisible by both 3 n 5");
            }
            else{
                System.out.println("Number is not divisible by both 3 n 5");
            }
            sc.close();
        }
    }
}
