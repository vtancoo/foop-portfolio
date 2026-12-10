import java.util.Scanner;

public class Tanco{
    public static void main(String [] args){
        Scanner input = new Scanner(System.in);
        
        String name = input.nextLine();
        double grade1 = input.nextDouble();
        double grade2 = input.nextDouble();
        double grade3 = input.nextDouble();
        double grade4 = input.nextDouble();
        
        double average = (grade1 + grade2 + grade3 + grade4) / 4;
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Average: %.2f%n", average);
        
        if (average >= 90) {
            System.out.println("Descriptor: Outstanding");
            System.out.println("Remarks: Passed");
            
        }
        else if (average >= 85) {
            System.out.println("Descriptor: Very Satisfactory");
            System.out.println("Remarks: Passed");
            
        }
         else if (average >= 80) {
            System.out.println("Descriptor: Satisfactory");
            System.out.println("Remarks: Passed");
             
         }
         else if (average >= 75) {
            System.out.println("Descriptor: Fairly Satisfactory");
            System.out.println("Remarks: Passed");
        }
        else {
            System.out.println("Descriptor: Did Not Meet Expectations");
            System.out.println("Remarks: Failed");
        }
        
    
        
        if (average >= 98) {
            System.out.println("Honor: With Highest Honors");
        }
        else if (average >= 95) {
            System.out.println("Honor: With High Honors");
        }
         else if (average >= 90) {
            System.out.println("Honor: With Honors");
        }
         
        else {
            System.out.println("Honor: None");
        }
    }
}