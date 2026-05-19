import java.util.Scanner;

public class GPA {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of courses: ");
        int n = input.nextInt();

        int totalUnits = 0;
        int totalPoints = 0;

        for (int i = 1; i <= n; i++) {

            System.out.println("\nCourse " + i);

            System.out.print("Enter grade (A/B/C/D/E/F): ");
            char grade = input.next().toUpperCase().charAt(0);

            System.out.print("Enter course unit: ");
            int unit = input.nextInt();

            int point;

            if      (grade == 'A') point = 5;
            else if (grade == 'B') point = 4;
            else if (grade == 'C') point = 3;
            else if (grade == 'D') point = 2;
            else if (grade == 'E') point = 1;
            else                   point = 0; // F or any invalid grade

            totalUnits  += unit;
            totalPoints += unit * point;  // weighted quality points
        }

        double gpa = totalUnits == 0 ? 0 : (double) totalPoints / totalUnits;

        System.out.printf("\nYour GPA is: %.2f%n", gpa);

        input.close();
    }
}