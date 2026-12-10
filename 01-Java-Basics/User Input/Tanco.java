import java.util.Scanner;

public class Tanco{
    public static void main(String [] args){
        Scanner input = new Scanner(System.in);
        
        System.out.print("Name: ");
        String name = input.nextLine();
        
        System.out.print("Written Work: ");
        double ww = input.nextDouble();
        
        System.out.print("Perforamce Task: ");
        double pt = input.nextDouble();
        
        double gradebefore = (ww * 0.2) + (pt * 0.5);
        double need = (75 - gradebefore) / 0.3;
        double highest = (100 * 0.3) + gradebefore;
        
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Written Work: %.2f%n", ww);
        System.out.printf("Performance Task: %.2f%n", pt);
        System.out.printf("Grade Before Exam: %.2f%n", gradebefore);
        System.out.printf("Exam Score Needed: %.2f%n", need);
        System.out.printf("Highest Possible Grade: %.2f%n", highest);
    }
}