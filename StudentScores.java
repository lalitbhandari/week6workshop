import java.util.Scanner;

public class StudentScores {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.print("Enter the number of subjects: ");
        int n = scanner.nextInt();

        
        int[] scores = new int[n];

        
        for (int i = 0; i < n; i++) {
            System.out.print("Enter score for subject " + (i + 1) + ": ");
            scores[i] = scanner.nextInt();
        }

        
        System.out.println("\nScores of the student:");
        for (int score : scores) {
            System.out.print(score + " ");
        }
        System.out.println();

        
        int sum = 0;
        int highest = scores[0];
        int lowest = scores[0];

        for (int score : scores) {
            sum += score;
            if (score > highest) highest = score;
            if (score < lowest) lowest = score;
        }

        double average = (double) sum / n;

        
        System.out.println("\nSum of scores: " + sum);
        System.out.println("Average score: " + average);
        System.out.println("Highest score: " + highest);
        System.out.println("Lowest score: " + lowest);
        

        scanner.close();
    }
}
