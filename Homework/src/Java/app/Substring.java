package Java.app;
import java.util.Scanner;


public class Substring {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a String: ");
        String str = sc.nextLine();

        System.out.println("All Possible Substrings:");

        for (int i = 0; i < str.length(); i++) {

            for (int j = i + 1; j <= str.length(); j++) {

                System.out.println(str.substring(i, j));
            }
        }

        sc.close();
    }
}