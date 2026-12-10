import java.util.Scanner;

public class Tanco{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        
        int shirts = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        char size = sc.next().charAt(0);
        double paid = sc.nextDouble();
        
        double shirt = 285;
        int packSize = 5;
        
        // calculations
        int packs = shirts / packSize;
        int loose = shirts % packSize;
        double total = shirts * shirt;
        double balance = total - paid;
        int percent = (int) (paid / total * 100);
        boolean fullyPaid = paid >= total;
        
        //output
        System.out.printf("Buyer: %s%n", name);
        System.out.printf("Size: %c%n", size);
        System.out.printf("Shirts: %d%n", shirts);
        System.out.printf("Packs of 5: %d%n", packs);
        System.out.printf("Loose Shirts: %d%n", loose);
        System.out.printf("Total Cost: P%.2f%n", total);
        System.out.printf("Amount Paid: P%.2f%n", paid);
        System.out.printf("Balance: P%.2f%n", balance);
        System.out.printf("Percent Paid: %d%%%n", percent);
        System.out.printf("Fully Paid: %b%n", fullyPaid);
        

    }
}
    