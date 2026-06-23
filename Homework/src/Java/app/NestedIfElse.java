package Java.app;
import java.util.Scanner;

public class NestedIfElse {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();

        if (age >= 18) {

            if (marks >= 40) {
                System.out.println("Pass");
            } else {
                System.out.println("Fail");
            }

        } else {
            System.out.println("Under Age");
        }

        sc.close();
    }
}