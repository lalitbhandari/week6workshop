import java.util.Scanner;

public class StudentArray {
    public static void main(String[] args) {
        // Step 1: Create a static array with 5 student names
        String[] students = {"Saroj", "Sushant", "Ujjwal", "Rabina", "Sandesh"};
        
        // Step 2: Print each name using a for loop
        System.out.println("Original student names:");
        for (int i = 0; i < students.length; i++) {
            System.out.println(i + ": " + students[i]);
        }

        // Step 3: Print the name at index 2 (third element)
        System.out.println("\nThe name at index 2 is: " + students[2]);

        // Step 4: Change the name at index 4 and print the updated value
        students[4] = "Anil"; // New name
        System.out.println("\nUpdated name at index 4: " + students[4]);

        // Step 5: Use Scanner to read a new name and index from the user
        Scanner scanner = new Scanner(System.in);
        System.out.print("\nEnter the index (0-4) you want to update: ");
        int index = scanner.nextInt();
        scanner.nextLine(); // Consume the leftover newline
        if (index >= 0 && index < students.length) {
            System.out.print("Enter the new name: ");
            String newName = scanner.nextLine();
            students[index] = newName;
        } else {
            System.out.println("Invalid index! No update performed.");
        }

        // Step 6: Print the updated array
        System.out.println("\nUpdated student names:");
        for (int i = 0; i < students.length; i++) {
            System.out.println(i + ": " + students[i]);
        }

        scanner.close();
    }
}
