import java.util.Scanner;

public class Tanco{
    public static void main(String [] args){
        Scanner input = new Scanner(System.in);
        
        // System.out.print("Enter Name: ");
        String name = input.nextLine();
        
        // System.out.print("Enter Weight: ");
        double weight = input.nextDouble();
        
        // System.out.print("Enter Height: ");
        double height = input.nextDouble();
        
        double LOWEST_NORMAL = 18.5;
        double OVERWEIGHT = 25;
        
        double meters = (height / 100);
        double bmi = weight / (meters * meters);
        boolean check = bmi >= LOWEST_NORMAL && bmi < OVERWEIGHT;
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Weight: %.2f kg%n", weight);
        System.out.printf("Height: %.2f m%n", meters);
        System.out.printf("BMI: %.2f%n", bmi);
        System.out.printf("Normal BMI: %b%n", check);
    }
}