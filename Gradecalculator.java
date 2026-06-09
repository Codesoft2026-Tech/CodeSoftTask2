import java.util.Scanner;

public class Gradecalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the total number of subjects: ");
        int numSubjects = scanner.nextInt();
        
        if (numSubjects <= 0) {
            System.out.println("Invalid number of subjects.");
            scanner.close(); // Closed scanner here to prevent resource leaks
            return;
        }
        
        double[] marks = new double[numSubjects];
        double totalMarks = 0;
        
        // Take input marks out of 100
        for (int i = 0; i < numSubjects; i++) {
            while (true) {
                System.out.print("Enter marks obtained in Subject " + (i + 1) + " (out of 100): ");
                double score = scanner.nextDouble();
                if (score >= 0 && score <= 100) {
                    marks[i] = score;
                    totalMarks += score;
                    break;
                } else {
                    System.out.println("Invalid input. Marks must be between 0 and 100.");
                }
            }
        }
        
        // Calculate Average Percentage
        double averagePercentage = totalMarks / numSubjects;
        
        // Grade Calculation
        char grade;
        if (averagePercentage >= 90) {
            grade = 'A';
        } else if (averagePercentage >= 80) {
            grade = 'B';
        } else if (averagePercentage >= 70) {
            grade = 'C';
        } else if (averagePercentage >= 60) {
            grade = 'D';
        } else if (averagePercentage >= 50) {
            grade = 'E';
        } else {
            grade = 'F';
        }
        
        // Display Results
        System.out.println("\n--- Performance Results ---");
        System.out.printf("Total Marks: %.2f / %d\n", totalMarks, (numSubjects * 100));
        System.out.printf("Average Percentage: %.2f%%\n", averagePercentage);
        System.out.println("Assigned Grade: " + grade);
        
        scanner.close();
    }
}
