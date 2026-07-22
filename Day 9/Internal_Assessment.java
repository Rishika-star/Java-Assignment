import java.util.Scanner;

public class Internal_Assessment {
    public static void main(String[] args) {
        System.out.println("=== STUDENT ASSESSMENT TRACKER ===");
        Scanner sc = new Scanner(System.in);

        int[][] marksMatrix = new int[5][3];

        System.out.println("Enter marks for 5 students, 3 assessments each:");

        for (int i = 0; i < 5; i++) {
            System.out.println("\n[Entering marks for Student " + (i + 1) + "]");
            for (int j = 0; j < 3; j++) {
                System.out.print("Assessment " + (j + 1) + " (0-100): ");
                int inputMark = sc.nextInt();

                while (inputMark < 0 || inputMark > 100) {
                    System.out.print("Invalid marks! Please enter a value between 0 and 100: ");
                    inputMark = sc.nextInt();
                }
                marksMatrix[i][j] = inputMark;
            }
        }

        System.out.println("\nEXPECTED OUTPUT");
        System.out.println("=================================================");

        for (int i = 0; i < 5; i++) {
            int total = 0;

            for (int j = 0; j < 3; j++) {
                total += marksMatrix[i][j];
            }
            double average = total / 3.0;

            System.out.printf("Student %d: Total %d, Average %.2f\n", (i + 1), total, average);
        }
        System.out.println("=================================================");

        sc.close();
    }
}
