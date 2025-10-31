
import java.util.Scanner;

// 9. Take a character and check if it’s a vowel or consonant. 
public class vowel {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)){
            System.out.print("Enter a character: ");
            char ch = sc.next().charAt(0);
            ch = Character.toLowerCase(ch);
            if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' || ch==' '){
                System.out.println("It is a vowel");
            }
            else{
                System.out.println("COnsonant");
            }
        }
    }
}
