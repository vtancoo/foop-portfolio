import java.util.Scanner;

public class Tanco{
    static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        final double price = 15.0;
        final int sold_out = 120;
        
        int days = input.nextInt();
        
        int totalpieces = 0;
        int soldout_days = 0;
        
        for (int day = 1; day <= days; day++) {
            int pieces = input.nextInt();
            System.out.println("Day " + day + ": " + pieces + " pieces");
            totalpieces += pieces;
            if (pieces >= sold_out) {
                soldout_days++;
            }
        }
    
        double sales = totalpieces * price;
        double average = (double) totalpieces / days;
        System.out.println("Total pieces: " + totalpieces);
        System.out.printf("Total sales: P%.2f%n", sales);
        System.out.printf("Average per Day: %.2f%n", average);
        System.out.printf("Sold-Out Days: " + soldout_days);
        input.close();
    }
}