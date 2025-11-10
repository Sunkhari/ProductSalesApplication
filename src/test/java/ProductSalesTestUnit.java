/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import com.mycompany.productsalesapplication.ProductSales;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 *
 * @author sunka
 */
public class ProductSalesTestUnit {
    

public class ProductSalesTest {

    @Test
    void getSalesOverLimit_ReturnsNumberOfSales() {
        int[][] salesData = {{300, 150, 700}, {250, 200, 600}};
        ProductSales ps = new ProductSales(salesData);
        assertEquals(2, ps.getSalesOverLimit());
    }

   @Test
    void getSalesUnderLimit_ReturnsNumberOfSales() {
        int[][] salesData = {{300, 150, 700}, {250, 200, 600}};
        ProductSales ps = new ProductSales(salesData);
        assertEquals(4, ps.getSalesUnderLimit());
    }

        private void assertEquals(int i, int salesOverLimit) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }
    }
}
