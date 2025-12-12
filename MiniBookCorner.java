public class MiniBookCorner {
    
    public static void main(String[] args) {
        // Example 1: Simple array initialization
        String[] bookTitles = {"The Hobbit", "1984", "Pride and Prejudice", "Moby Dick"};
        double[] bookPrices = {12.99, 9.99, 8.50, 15.75};
        int[] stockQuantities = {5, 3, 7, 2};
        
        System.out.println("=== Book Inventory ===\n");
        
        // Simple for loop with array indexing
        for (int i = 0; i < bookTitles.length; i++) {
            System.out.println("Book: " + bookTitles[i]);
            System.out.println("Price: $" + bookPrices[i]);
            System.out.println("Stock: " + stockQuantities[i]);
            System.out.println();
        }
        
        // Example 2: Calculate average price (using double for decimal preservation)
        double totalPrice = 0.0;
        for (int i = 0; i < bookPrices.length; i++) {
            totalPrice += bookPrices[i];
        }
        double averagePrice = totalPrice / bookPrices.length;
        System.out.println("Average Book Price: $" + String.format("%.2f", averagePrice));
        System.out.println();
        
        // Example 3: Find most expensive book
        double maxPrice = bookPrices[0];
        int maxIndex = 0;
        for (int i = 1; i < bookPrices.length; i++) {
            if (bookPrices[i] > maxPrice) {
                maxPrice = bookPrices[i];
                maxIndex = i;
            }
        }
        System.out.println("Most Expensive Book: " + bookTitles[maxIndex] + " at $" + maxPrice);
        System.out.println();
        
        // Example 4: Calculate total inventory value
        double totalValue = 0.0;
        for (int i = 0; i < bookPrices.length; i++) {
            totalValue += bookPrices[i] * stockQuantities[i];
        }
        System.out.println("Total Inventory Value: $" + String.format("%.2f", totalValue));
        System.out.println();
        
        // Example 5: Check for null before calling methods
        String customerName = "Alice";
        String customerEmail = null;
        
        System.out.println("=== Customer Information ===");
        if (customerName != null) {
            System.out.println("Name: " + customerName.toUpperCase());
        }
        
        if (customerEmail != null) {
            System.out.println("Email: " + customerEmail.toLowerCase());
        } else {
            System.out.println("Email: Not provided");
        }
        System.out.println();
        
        // Example 6: 2D array for weekly sales (nested loops for printing)
        int[][] weeklySales = {
            {2, 1, 3, 0},  // Monday
            {1, 2, 1, 1},  // Tuesday
            {3, 0, 2, 2},  // Wednesday
            {0, 1, 1, 1},  // Thursday
            {2, 3, 2, 3}   // Friday
        };
        
        String[] days = {"Mon", "Tue", "Wed", "Thu", "Fri"};
        
        System.out.println("=== Weekly Sales (books sold per day) ===");
        System.out.println("Day  | Hobbit | 1984 | P&P | Moby");
        System.out.println("-----+--------+------+-----+-----");
        
        // Nested loop for printing 2D array
        for (int i = 0; i < weeklySales.length; i++) {
            System.out.print(days[i] + "  |   ");
            for (int j = 0; j < weeklySales[i].length; j++) {
                System.out.print(weeklySales[i][j] + "    |   ");
            }
            System.out.println();
        }
        System.out.println();
        
        // Calculate total sales per book
        System.out.println("=== Total Sales Per Book ===");
        for (int j = 0; j < bookTitles.length; j++) {
            int totalSold = 0;
            for (int i = 0; i < weeklySales.length; i++) {
                totalSold += weeklySales[i][j];
            }
            System.out.println(bookTitles[j] + ": " + totalSold + " copies");
        }
        System.out.println();
        
        // Calculate revenue per book
        System.out.println("=== Revenue Per Book ===");
        for (int j = 0; j < bookTitles.length; j++) {
            int totalSold = 0;
            for (int i = 0; i < weeklySales.length; i++) {
                totalSold += weeklySales[i][j];
            }
            double revenue = totalSold * bookPrices[j];
            System.out.println(bookTitles[j] + ": $" + String.format("%.2f", revenue));
        }
    }
}