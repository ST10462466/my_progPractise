package com.mycompany.productreport;

public class ProductSales implements IProductSales {

    @Override
    public int TotalSales(int[][] productSales) {

        int total = 0;

        for (int row = 0; row < productSales.length; row++) {

            for (int col = 0; col < productSales[row].length; col++) {

                total = total + productSales[row][col];
            }
        }

        return total;
    }

    @Override
    public double AverageSales(int[][] productSales) {

        int total = 0;
        int count = 0;

        for (int row = 0; row < productSales.length; row++) {

            for (int col = 0; col < productSales[row].length; col++) {

                total = total + productSales[row][col];
                count++;
            }
        }

        return (double) total / count;
    }

    @Override
    public int MaxSale(int[][] productSales) {

        int highest = productSales[0][0];

        for (int row = 0; row < productSales.length; row++) {

            for (int col = 0; col < productSales[row].length; col++) {

                if (productSales[row][col] > highest) {
                    highest = productSales[row][col];
                }
            }
        }

        return highest;
    }

    @Override
    public int MinSale(int[][] productSales) {

        int lowest = productSales[0][0];

        for (int row = 0; row < productSales.length; row++) {

            for (int col = 0; col < productSales[row].length; col++) {

                if (productSales[row][col] < lowest) {
                    lowest = productSales[row][col];
                }
            }
        }

        return lowest;
    }
}
