import java.util.Scanner;

public class Tanco{
    public static void main(String [] args){
        Scanner input = new Scanner(System.in);
        
        String borrower = input.nextLine();
        char letter = input.next().charAt(0);
        int days = input.nextInt();
        
        double ratePerDay;
    if (letter == 'R') {
        ratePerDay = 20.00;
    }
    else if (letter == 'F') {
        ratePerDay = 10.00;
    }
    else {
        ratePerDay = 5.00;
    }    
    
    //calculate
    double fine = days * ratePerDay;
    
    System.out.printf("Borrower: %s%n", borrower);
    System.out.printf("Days Overdue: %d%n", days);
    System.out.printf("Fine: P%.2f%n", fine);
    //if
    if (fine >= 100){
        System.out.printf("Borrowing: Suspended");
    }
    else{
        System.out.printf("Borrowing: Allowed");
    }
    }
}