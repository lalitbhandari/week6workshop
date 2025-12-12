public class SeatingChart {
    public static void main(String[] args) {
        // Create a 2D array: 2 rows, 3 seats per row
        String[][] seats = new String[2][3];
        
        // Fill the first row with names
        seats[0][0] = "Alice";
        seats[0][1] = "Bob";
        seats[0][2] = "Charlie";
        
        // Leave the second row empty (null values by default)
        // We can explicitly set them to null or empty strings
        seats[1][0] = null;
        seats[1][1] = null;
        seats[1][2] = null;
        
        // Print the seating chart
        System.out.println("=== SEATING CHART ===");
        System.out.println();
        
        for (int row = 0; row < seats.length; row++) {
            System.out.print("Row " + (row + 1) + ": ");
            
            for (int seat = 0; seat < seats[row].length; seat++) {
                // Display [empty] for null or empty seats
                if (seats[row][seat] == null || seats[row][seat].isEmpty()) {
                    System.out.print("[empty]");
                } else {
                    System.out.print(seats[row][seat]);
                }
                
                // Add spacing between seats
                if (seat < seats[row].length - 1) {
                    System.out.print(" | ");
                }
            }
            
            System.out.println();
        }
        
        System.out.println();
        System.out.println("=====================");
    }
}