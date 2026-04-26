package Q9;

import java.util.Scanner;

public class Question9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = scanner.nextLine();

        int length = text.length();
        char firstChar = text.charAt(0);
        char lastChar = text.charAt(length - 1);

        System.out.println(length);
        System.out.println(firstChar);
        System.out.println(lastChar);

        scanner.close();
    }
}