package test;
import java.util.Scanner;

class Im {   
    static Scanner userinput = new Scanner(System.in); 

    public static void main(String[] args) {
        System.out.print("Enter a test score: ");
        int score = userinput.nextInt();

        String grade = "";
        String sign = "";

        if (score < 60) {
            grade = "F"; // F has no plus/minus
        } else {
            int ascii = 74 - (score / 10); 
            if (ascii > 68) ascii = 70;  
            grade = "" + (char) ascii;

        
            int lastDigit = score % 10;

           
            if (grade.equals("A") && score < 93) sign = "-";
            else if (!grade.equals("A")) { 
                if (lastDigit >= 7) sign = "+";
                else if (lastDigit <= 2) sign = "-";
            }
        }

        System.out.println("Grade = " + grade + sign);
    }
}
