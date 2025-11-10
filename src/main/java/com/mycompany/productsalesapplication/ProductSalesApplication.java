/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.productsalesapplication;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
/**
 *
 * @author sunka
 */
public class ProductSalesApplication extends JFrame {

    private JTextArea textArea;
    private JLabel yearsLabel;
    private ProductSales productSales;

    public ProductSalesApplication() {
        setTitle("Product Sales Application");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Menu
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenu toolsMenu = new JMenu("Tools");
        JMenuItem exitItem = new JMenuItem("Exit");
        JMenuItem loadItem = new JMenuItem("Load Product Data");
        JMenuItem saveItem = new JMenuItem("Save Product Data");
        JMenuItem clearItem = new JMenuItem("Clear");

        fileMenu.add(exitItem);
        toolsMenu.add(loadItem);
        toolsMenu.add(saveItem);
        toolsMenu.add(clearItem);

        menuBar.add(fileMenu);
        menuBar.add(toolsMenu);
        setJMenuBar(menuBar);

        // Buttons and Text Area
        JButton loadButton = new JButton("Load Product Data");
        JButton saveButton = new JButton("Save Product Data");
        textArea = new JTextArea(10, 40);
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        yearsLabel = new JLabel("Years Processed: ");

        JPanel panel = new JPanel();
        panel.add(loadButton);
        panel.add(saveButton);
        panel.add(yearsLabel);

        add(panel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Sample sales data
        int[][] salesData = {
            {300, 150, 700},  // Year 1
            {250, 200, 600}   // Year 2
        };
        productSales = new ProductSales(salesData);

        // Button Actions
        loadButton.addActionListener(e -> loadProductData());
        saveButton.addActionListener(e -> saveProductData());

        // Menu Actions
        exitItem.addActionListener(e -> System.exit(0));
        loadItem.addActionListener(e -> loadProductData());
        saveItem.addActionListener(e -> saveProductData());
        clearItem.addActionListener(e -> clearData());
    }

    private void loadProductData() {
        StringBuilder sb = new StringBuilder();
        sb.append("DATA LOG\n");
        /*append*/        sb.append("Average Sales: ").append(String.format("%.0f", productSales.getAverageSales())).append("\n");
        sb.append("Sales over limit: ").append(productSales.getSalesOverLimit_ReturnsNumberOfSales()).append("\n");
        sb.append("Sales under limit: ").append(productSales.getSalesUnderLimit_ReturnsNumberOfSales()).append("\n");
        textArea.setText(sb.toString());
        yearsLabel.setText("Years Processed: " + productSales.getProductsProcessed());
    }

    private void saveProductData() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("data.txt"))) {
            writer.write(textArea.getText());
            JOptionPane.showMessageDialog(this, "Data saved to data.txt");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving file: " + e.getMessage());
        }
    }

    private void clearData() {
        textArea.setText("");
        yearsLabel.setText("Years Processed: ");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ProductSalesApplication().setVisible(true));
    }
}
