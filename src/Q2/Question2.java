package Q2;

import java.util.Scanner;
import javax.swing.JFrame;

public class Question2 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        System.out.print("Enter your first name: ");
        String firstName = scanner.next();


        System.out.print("Enter your last name: ");
        String lastName = scanner.next();


        String fullName = firstName + " " + lastName;


        JFrame frame = new JFrame();
        frame.setTitle(fullName);
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        scanner.close();
    }
}