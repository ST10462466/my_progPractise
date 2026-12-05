
package com.mycompany.productreport;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductSalesTest {
    
    @Test
    public void TotalSales_ReturnsCorrectTotal() {

        int[][] productSales = {
            {320, 180, 640},
            {280, 520, 460}
        };

        ProductSales sales = new ProductSales();

        int result = sales.TotalSales(productSales);

        assertEquals(2400, result);
    }

    @Test
    public void AverageSales_ReturnsCorrectAverage() {

        int[][] productSales = {
            {320, 180, 640},
            {280, 520, 460}
        };

        ProductSales sales = new ProductSales();

        double result = sales.AverageSales(productSales);

        assertEquals(400.0, result, 0.001);
    }
}
