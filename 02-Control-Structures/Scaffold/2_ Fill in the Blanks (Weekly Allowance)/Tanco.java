import java.util.Scanner;

public class Tanco{
    public static void main(String [] args){
        Scanner input = new Scanner(System.in);
        
        String name = input.nextLine();
        double weekly = input.nextDouble();
        
        double daily = weekly / 5;
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Weekly Allowance: P%.2f%n", weekly);
        System.out.printf("Daily Allowance: P%.2f%n", daily);
    }
}