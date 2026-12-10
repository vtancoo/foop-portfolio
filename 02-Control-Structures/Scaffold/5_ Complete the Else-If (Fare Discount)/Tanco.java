import java.util.Scanner;

public class Tanco{
    public static void main(String [] args){
        Scanner input = new Scanner(System.in);
        
        double minimum_fare = 13;
        double discount = 0.2;
        char passenger = input.next().charAt(0);
        double discounted_fare = (minimum_fare - minimum_fare * discount);
        double fare;
        
        if (passenger == 'S') {
            System.out.println("Passenger: " + "Student");
            fare = (minimum_fare - minimum_fare * discount);
        } 
        else if (passenger == 'C') {
            System.out.println("Passenger: " + "Senior Citizen");
            fare = (minimum_fare - minimum_fare * discount);
        } 
        else if (passenger == 'P') {
            System.out.println("Passenger: " + "PWD");
            fare = (minimum_fare - minimum_fare * discount);
        } 
        else {
            System.out.println("Passenger: " + "Regular");
            fare = minimum_fare;
        }
        
        System.out.printf("Fare: P%.2f%n", fare);
    }
}