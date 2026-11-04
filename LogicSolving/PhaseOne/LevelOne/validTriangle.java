package LogicSolving.PhaseOne.LevelOne;

import java.util.Scanner;

public class validTriangle {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of A : ");
        int a = sc.nextInt();

        System.out.print("Enter the value of B : ");
        int b = sc.nextInt();

        System.out.print("Enter the value of C : ");
        int c = sc.nextInt();

        if (a + b > c && b + c > a && c + a > b) {
            System.out.println("this is a valid triangle.");
        } else {
            System.out.println("this is not a triangle.");
        }

        sc.close();

    }
}
