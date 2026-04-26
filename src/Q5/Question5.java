package Q5;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Question5 {
    public static void main(String[] args) {

        LocalDate today = LocalDate.now();


        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE, MMMM dd, yyyy");


        String formattedDate = today.format(formatter);
        System.out.println(formattedDate);
    }
}