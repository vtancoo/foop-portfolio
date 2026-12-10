import java.util.Scanner;


public class Tanco{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        String item = input.nextLine();
        double price = input.nextDouble();
        double save = input.nextDouble();
        
        double total_save = 0;
        int weeks = 0;
        for (int week = 1; total_save < price; week++){
            
            total_save += save;
            System.out.printf("Week %d: P%.2f%n",week , total_save);
            
            weeks++;
        }
        
        double extra = total_save - price;
        
        System.out.printf("Item: %s%n", item);
        System.out.printf("Weeks Needed: %d%n", weeks);
        System.out.printf("Extra Money: P%.2f%n", extra);
    }
}