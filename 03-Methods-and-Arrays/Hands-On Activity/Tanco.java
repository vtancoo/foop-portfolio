import java.util.Scanner;

public class Tanco{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        int[] favorite = new int [5];
        
        for (int i = 0; i < 5; i++){
            favorite[i] = input.nextInt();
        }
            
            System.out.println("Your favorite numbers are:");
        
        for (int i = 0; i < 5; i++){
            System.out.println("Number " + (i + 1) + ": " + favorite[i]);
        }
    }
}