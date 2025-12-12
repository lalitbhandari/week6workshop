import java.util.Scanner;

public class Districts {
    public static void main(String[] args) {
        
        String[] districts = {"Morang", "Kathmandu", "Kaski", "Sindhuli"};
        
        
        System.out.println("Initial Districts:");
        for (int i = 0; i < districts.length; i++) {
            System.out.println((i + 1) + ". " + districts[i]);
        }
        
       
        Scanner scanner = new Scanner(System.in);
        
        
        System.out.print("\nEnter the number of districts: ");
        int n = scanner.nextInt();
        scanner.nextLine(); 
        
        
        districts = new String[n];
        System.out.println("Enter " + n + " district names:");
        for (int i = 0; i < n; i++) {
            System.out.print((i + 1) + ". ");
            districts[i] = scanner.nextLine();
        }
        
        
        System.out.println("\nUpdated Districts:");
        for (int i = 0; i < districts.length; i++) {
            System.out.println((i + 1) + ". " + districts[i]);
        }
        
        scanner.close();
    }
}