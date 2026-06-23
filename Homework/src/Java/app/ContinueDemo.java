package Java.app;

public class ContinueDemo {

    public static void main(String[] args) {

        int i = 0;

        while (i < 20) {

            i++;

            if (i == 16) {
                continue;
            }

            System.out.println(i);
        }
    }
}