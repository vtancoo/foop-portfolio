import java.util.Scanner;

public class Tanco{
    public static void main(String []args ){
        Scanner input = new Scanner(System.in);
        
        int mealnum = input.nextInt();
        int quantity = input.nextInt();
        
        String meal = "";
        double price = 0.0;
        double total = 0.0;
        
        switch (mealnum) {
            case 1:
                meal = "Chicken Adobo with Rice";
                price = 65.00;
                total = quantity * price;
                System.out.printf("Meal: %s%n", meal);
                System.out.printf("Price: P%.2f%n", price);
                System.out.printf("Quantity: %d%n", quantity);
                System.out.printf("Total: P%.2f%n", total);
                break;
            case 2:
                meal = "Pork Sinigang with Rice";
                price = 75.00;
                total = quantity * price;
                System.out.printf("Meal: %s%n", meal);
                System.out.printf("Price: P%.2f%n", price);
                System.out.printf("Quantity: %d%n", quantity);
                System.out.printf("Total: P%.2f%n", total);
                break;
            case 3:
                meal = "Pancit Canton";
                price = 45.00;
                total = quantity * price;
                System.out.printf("Meal: %s%n", meal);
                System.out.printf("Price: P%.2f%n", price);
                System.out.printf("Quantity: %d%n", quantity);
                System.out.printf("Total: P%.2f%n", total);
                break;
            case 4:
                meal = "Tortang Talong with Rice";
                price = 55.00;
                total = quantity * price;
                System.out.printf("Meal: %s%n", meal);
                System.out.printf("Price: P%.2f%n", price);
                System.out.printf("Quantity: %d%n", quantity);
                System.out.printf("Total: P%.2f%n", total);
                break;
            default:
                price = 0.0;
                System.out.println("Invalid meal number");
        }
    }
}