
import java.util.Scanner;

public class Marks {

    public static String getGrade(double percentage) {
        if (percentage >= 90)
            return "A+";
        else if (percentage >= 80)
            return "A";
        else if (percentage >= 70)
            return "B";
        else if (percentage >= 60)
            return "C";
        else if (percentage >= 50)
            return "D";
        else
            return "Fail";
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] subjects = {
            "Maths", "Science", "English",
            "Computer", "Social"
        };

        int[] marks = new int[5];
        int total = 0;

        for (int i = 0; i < 5; i++) {

            System.out.print("Enter marks for " + subjects[i] + ": ");

            while (true) {
                if (sc.hasNextInt()) {
                    marks[i] = sc.nextInt();

                    if (marks[i] >= 0 && marks[i] <= 100)
                        break;
                } else {
                    sc.next();
                }

                System.out.println(
                    "Invalid marks! Enter between 0 and 100."
                );
                System.out.print("Try again: ");
            }

            total += marks[i];
        }

        double percentage = total / 5.0;
        String grade = getGrade(percentage);

        System.out.println("\n----- REPORT CARD -----");
        System.out.println("Total Marks: " + total + " / 500");
        System.out.printf("Percentage: %.2f%%\n", percentage);
        System.out.println("Grade: " + grade);

        sc.close();
    }
}
