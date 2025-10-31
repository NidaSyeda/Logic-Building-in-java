// 8. Take a temperature value and print “Cold”, “Warm”, or “Hot” using range conditions.

import java.util.Scanner;

public class temp {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)){
            System.out.println("Enter temperature in celcius: ");
            int temp = sc.nextInt();
            if(temp <= 10){
                System.out.println("Cold");
            }
            else if(temp >=10 && temp <=25){
                System.out.println("Warm");
            }
            else{
                System.out.println("Hot");
            }
        }
    }
}
