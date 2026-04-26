package Q6;

import java.util.Scanner;
import javax.swing.JFrame;

public class Question6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the frame title: ");
        String title = input.nextLine();
        System.out.print("Enter width (W): ");
        int w = input.nextInt();
        System.out.print("Enter height (H): ");
        int h = input.nextInt();
        JFrame frame = new JFrame();
        frame.setTitle(title);
        frame.setSize(w, h);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        input.close();
    }
}