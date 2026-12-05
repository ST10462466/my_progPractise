package com.mycompany.productreport;

public class ProductReport {

    public static void main(String[] args) {
        // One-dimensional array for quarter names
        String[] quaters = {"Quater 1", "Quater 2", "Quater 3"};

        // two dimensional array for the sales data
        int[][] productSales = {
            {320, 180, 640},
            {280, 520, 460}
        };

        int total = 0;
        int count = 0;
        int highest = productSales[0][0];
        int lowest = productSales[0][0];

        // Display the report heading
        System.out.println("PRODUCT SALES REPORT");
        
        // Outer loop goes through each year
        for (int row = 0; row < productSales.length; row++) {

            System.out.println("Year " + (row + 1));

            // Inner loop goes through each quarter
            for (int col = 0; col < productSales[row].length; col++) {

                System.out.println(
                        quaters[col] + ": " + productSales[row][col]
                );

                total += productSales[row][col];
                count++;

                if (productSales[row][col] > highest) {
                    highest = productSales[row][col];
                }

                if (productSales[row][col] < lowest) {
                    lowest = productSales[row][col];
                }
            }
        }

        double average = (double) total / count;

        System.out.println("Total Sales: " + total);
        System.out.println("Average Sales: " + average);
        System.out.println("Highest Sale: " + highest);
        System.out.println("Lowest Sale: " + lowest);
    }
}
