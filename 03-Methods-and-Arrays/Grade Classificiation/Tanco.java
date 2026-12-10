import java.util.Scanner;

public class Tanco{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        int amount = input.nextInt();
        int[] grades = new int [amount];
        
        int pass = 0;
        int fail = 0;
        
    
        for (int i = 0; i < amount; i++){
            grades[i] = input.nextInt();
            if (grades[i] < 75) {
                fail ++;
            }
            else {
                pass ++;
            }
        }
            
    
        System.out.println("Results:");
        System.out.printf("Pass: %d%n", pass);
        System.out.printf("Fail: %d%n", fail);
    }
}