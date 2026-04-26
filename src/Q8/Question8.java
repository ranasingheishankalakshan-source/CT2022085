package Q8;

import java.util.Scanner;

public class Question8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string with '!': ");
        String text = scanner.nextLine();

        int markIndex = text.indexOf('!');

        String part1 = text.substring(0, markIndex);
        String part2 = text.substring(markIndex + 1);

        System.out.println(part1.trim());
        System.out.println(part2.trim());

        scanner.close();
    }
}