package test;

import java.util.Scanner;

public class Im {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        double x = scanner.nextDouble();
        double f;

        if (x < 0) {
            f = 3 * x + 7;
        } else if (x <= 10) {   // this means 0 <= x <= 10
            f = x * x + 8;
        } else {
            f = x * x * x - 6 * x * x;
        }

        System.out.println("f(x) = " + f);

        scanner.close();
    }
}
