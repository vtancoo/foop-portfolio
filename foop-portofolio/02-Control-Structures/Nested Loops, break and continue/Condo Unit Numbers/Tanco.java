import java.util.Scanner;

public class Tanco {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int firstFloor = input.nextInt();
        int lastFloor = input.nextInt();
        int units = input.nextInt();
        int total = 0;
        
        for (int floor = firstFloor; floor <= lastFloor; floor++){
            
            if (floor == 13) {
                continue;
            }
            
            System.out.print("Floor " + floor +":");
            
            for (int unit = 1; unit<= units; unit++){
                int unitNumber = floor * 100 + unit;
                
                System.out.print(" " + unitNumber);
                total++;
            }
            
            System.out.println();
        }
        
        System.out.println("Total Units: " + total);
    }
}