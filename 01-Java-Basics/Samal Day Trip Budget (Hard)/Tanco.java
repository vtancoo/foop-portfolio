import java.util.Scanner;

public class Tanco{
    static void main(String [] args){
        Scanner input = new Scanner(System.in);
        
        //System.out.print("Leader: ");
        String name = input.nextLine();
        
        //System.out.print("Number of people: ");
        int size = input.nextInt();
        
        //System.out.print("Travel time: ");
        int time = input.nextInt();
    
        //System.out.print("Budget per person: ");
        double budget = input.nextDouble();
        
        String place = "Island Garden City of Samal";
        
        // time conversion
        int hour = time / 60;
        int remainingminutes = time % 60;
        
        //fees
        double boatfare = size * (30 * 2);
        double entrancefee = size * 150;
        double cottage = 1500;
        
        //calculations
        double total = boatfare + entrancefee + cottage;;
        double perperson = total / size;
        boolean within = perperson <= budget;
        
    
        System.out.printf("Day Trip to \"Island Garden City of Samal\"%n" );
        System.out.printf("Leader: %s%n", name);
        System.out.printf("Group Size: %d%n", size);
        System.out.printf("%-14s%12s%n", "Item", "Amount (P)");
        System.out.printf("%-14s%12.2f%n","Boat Fare", boatfare);
        System.out.printf("%-14s%12.2f%n","Entrance Fee", entrancefee);
        System.out.printf("%-14s%12.2f%n","Cottage", cottage);
        System.out.printf("%-14s%12.2f%n","Total", total);
        System.out.printf("%-14s%12.2f%n","Per Person:", perperson);
        System.out.printf("Travel Time: %d hr %d min%n", hour, remainingminutes);
        System.out.printf("Within Budget: %b%n", within);
    }
}