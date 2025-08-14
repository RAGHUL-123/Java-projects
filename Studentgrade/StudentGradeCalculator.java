import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("=== Student Grade Calculator ===");
        System.out.print("Enter number of subjects: ");
        
        while (!sc.hasNextInt()) {
            System.out.println("Please enter a valid number!");
            sc.next();
        }
        
        int subjects = sc.nextInt();
        
        while (subjects <= 0) {
            System.out.println("Number of subjects must be positive! Enter again: ");
            subjects = sc.nextInt();
        }
        
        double[] marks = new double[subjects];
        double total = 0;
        
        for (int i = 0; i < subjects; i++) {
            System.out.print("Enter marks for Subject " + (i + 1) + " (0-100): ");
            
            while (!sc.hasNextDouble()) {
                System.out.println("Please enter a valid number!");
                sc.next();
            }
            
            double mark = sc.nextDouble();
            
            while (mark < 0 || mark > 100) {
                System.out.print("Marks must be between 0-100! Enter again: ");
                mark = sc.nextDouble();
            }
            
            marks[i] = mark;
            total += mark;
        }
        
        double average = total / subjects;
        double percentage = (total / (subjects * 100)) * 100;
        char grade = calculateGrade(average);
        
        System.out.println("\n=== Results ===");
        System.out.println("Total Marks: " + total + "/" + (subjects * 100));
        System.out.printf("Average: %.2f\n", average);
        System.out.printf("Percentage: %.2f%%\n", percentage);
        System.out.println("Grade: " + grade);
        
        // Display individual subject marks
        System.out.println("\nSubject-wise marks:");
        for (int i = 0; i < subjects; i++) {
            System.out.println("Subject " + (i + 1) + ": " + marks[i] + "/100");
        }
        
        sc.close();
    }
    
    public static char calculateGrade(double average) {
        if (average >= 90) return 'A';
        else if (average >= 75) return 'B';
        else if (average >= 60) return 'C';
        else if (average >= 40) return 'D';
        else return 'F';
    }
}
