import java.util.Scanner;

public class GradeClassifier {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Outer do-while loop to allow multiple entries
        boolean again;
        do {
            int mark;

            // while loop for input validation
            while (true) {
                System.out.print("Enter a mark (0-100): ");
                String line = scanner.nextLine().trim();
                try {
                    mark = Integer.parseInt(line);
                    if (mark < 0 || mark > 100) {
                        System.out.println("Out of range. Please enter a number between 0 and 100.");
                        continue;
                    }
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a whole number between 0 and 100.");
                }
            }

            // if-else to determine letter grade
            char grade;
            if (mark >= 90) {
                grade = 'A';
            } else if (mark >= 80) {
                grade = 'B';
            } else if (mark >= 70) {
                grade = 'C';
            } else if (mark >= 60) {
                grade = 'D';
            } else {
                grade = 'F';
            }

            System.out.println("Mark: " + mark + " -> Grade: " + grade);

            // switch statement to provide feedback based on the letter grade
            switch (grade) {
                case 'A':
                    System.out.println("Excellent performance!");
                    break;
                case 'B':
                    System.out.println("Good job!");
                    break;
                case 'C':
                    System.out.println("Satisfactory work.");
                    break;
                case 'D':
                    System.out.println("Needs improvement.");
                    break;
                case 'F':
                    System.out.println("Fail. Consider reviewing the material and trying again.");
                    break;
                default:
                    System.out.println("Unexpected grade computed.");
            }

            // for loop to print progress stars
            System.out.print("Progress (one * per 10 points): ");
            int stars = mark / 10;
            for (int i = 0; i < stars; i++) {
                System.out.print("*");
            }
            System.out.println();
            // if-else to check if the mark is even or odd
            if (mark % 2 == 0) {
                System.out.println("Your mark is an even number.");
            } else {
                System.out.println("Your mark is an odd number.");
            }

            // Prompt to enter another mark
            System.out.print("Do you want to enter another mark? (y/n): ");
            String ans = scanner.nextLine().trim().toLowerCase();
            // do-while continues if 'y' is chosen
            again = !ans.isEmpty() && ans.charAt(0) == 'y';

            System.out.println();
        } while (again);

        System.out.println("Done. Goodbye!");
        scanner.close();
    }
}