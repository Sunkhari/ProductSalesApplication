/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.productsalesapplication;

/**
 *
 * @author sunka
 */
public class ProductSales implements IProductSales {

    private int[][] sales; // 2D array: [year][product]
    private int salesLimit = 500;

    public ProductSales(int[][] sales) {
        this.sales = sales;
    }

    @Override
    public int[] getProductSales() {
        int totalProducts = sales.length * sales[0].length;
        int[] allSales = new int[totalProducts];
        int index = 0;
        for (int[] yearSales : sales) {
            for (int s : yearSales) {
                allSales[index++] = s;
            }
        }
        return allSales;
    }

    @Override
    public int getTotalSales() {
        int total = 0;
        for (int[] yearSales : sales) {
            for (int s : yearSales) {
                total += s;
            }
        }
        return total;
    }

    @Override
    public int getSalesOverLimit() {
        int count = 0;
        for (int[] yearSales : sales) {
            for (int s : yearSales) {
                if (s > salesLimit) count++;
            }
        }
        return count;
    }

    @Override
    public int getSalesUnderLimit() {
        int count = 0;
        for (int[] yearSales : sales) {
            for (int s : yearSales) {
                if (s <= salesLimit) count++;
            }
        }
        return count;
    }

    @Override
    public int getProductsProcessed() {
        return sales.length;
    }

    @Override
    public double getAverageSales() {
        int totalProducts = sales.length * sales[0].length;
        return (double) getTotalSales() / totalProducts;
    }


    AbstractStringBuilder getSalesOverLimit_ReturnsNumberOfSales() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    AbstractStringBuilder getSalesUnderLimit_ReturnsNumberOfSales() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}





