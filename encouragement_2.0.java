package test;
import java.util.Scanner;

public class Im {
    public static void main(String[] args) {
    	Scanner scanner = new Scanner(System.in);

           System.out.print("How old are you?");
           int age = scanner.nextInt();
          
          System.out.println("How are you doing today?");
          String b = scanner.next();
        
          
          if (age < 16 && b.equalsIgnoreCase("good")){System.out.println("That’s awesome! Keep learning and enjoying life");}
          if (age < 16 && b.equalsIgnoreCase("bad")) {System.out.println("It’s okay to have tough days. You’re still growing.");}
           
          else if (age >= 16 && b.equalsIgnoreCase("good")) {System.out.println("Glad to hear it! Keep building the life you want.");}
          else if (age >= 16 && b.equalsIgnoreCase("bad")) {System.out.println("Hang in there. One step at a time.");}
          
          else if (age >= 40) {System.out.println("Your experience matters. take care of youreslf today");}
          
          scanner.close();
    }
}
