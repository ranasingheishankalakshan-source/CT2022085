package Q7;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javax.swing.JFrame;

public class Question7 {
    public static void main(String[] args) {

        LocalTime now = LocalTime.now();


        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("hh:mm:ss a");


        String currentTime = now.format(timeFormatter);


        JFrame frame = new JFrame();


        frame.setTitle(currentTime);

        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}