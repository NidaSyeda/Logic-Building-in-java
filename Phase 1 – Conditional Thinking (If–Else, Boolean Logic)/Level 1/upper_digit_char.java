
import java.util.Scanner;

// 10. Take a character and check whether it’s uppercase, lowercase, a digit, or a special character. 
public class upper_digit_char {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)){
            System.out.println("Enter a character: ");
            char ch = sc.next().charAt(0);
            if(Character.isUpperCase(ch)){
                System.out.println("It is uppercase");
            }
            else if(Character.isLowerCase(ch)){
                System.out.println("It is lowercase");
            }
            else if(Character.isDigit(ch)){
                System.out.println("It is digit");
            }
            else{
                System.out.println("It is special character");
            }
        }
    }
}
