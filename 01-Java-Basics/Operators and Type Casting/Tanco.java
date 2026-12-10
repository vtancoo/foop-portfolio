public class Tanco{
    public static void main (String [] args){
        
        int seconds = 4000;
        
        int hours = seconds / 3600;
        int minutes = (seconds % 3600) / 60;
        int remainingseconds = seconds % 60;
        
        int score1 = 85;
        int score2 = 90;
        int score3 = 78;
        
        double Average = (double) (score1 + score2+ score3) /3;
        
        boolean even = seconds % 2 == 0;
        
        System.out.println(seconds + " seconds = " + hours + " hr " + minutes + " min " + remainingseconds + " sec");
        System.out.println("Average of " + score1 + ", " + score2 + ", " + score3 + ", " + "= " + Average);
        System.out.println("Is " + seconds + " even? " + even);
    }
}