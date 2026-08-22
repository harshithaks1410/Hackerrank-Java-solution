import java.util.Scanner;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("================================");

        for (int i = 0; i < 3; i++) {
            String s1 = sc.next();
            int x = sc.nextInt();

            System.out.print(s1);

            // Add spaces until the first column reaches 15 characters
            for (int j = s1.length(); j < 15; j++) {
                System.out.print(" ");
            }

            // Add leading zeroes
            if (x < 10) {
                System.out.print("00");
            }
            else if (x < 100) {
                System.out.print("0");
            }

            System.out.println(x);
        }

        System.out.println("================================");
    }
}