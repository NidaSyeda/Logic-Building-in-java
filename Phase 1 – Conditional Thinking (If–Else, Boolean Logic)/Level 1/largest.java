//6. Take two numbers and print the larger one. 

import java.util.Scanner;

public class largest {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)){
            System.out.println("Enter first number: ");
            int num1 = sc.nextInt();
            System.out.println("Enter second number: ");
            int num2 = sc.nextInt();
            if(num1>num2){
                System.out.println(num1 + " is largest");
            }
            else{
                System.out.println(num2 + " is largest");
            }
        }
    }
}
