/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.loancalculatorgui;

import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.awt.print.PrinterException;

/**
 *
 * @author Jason
 */
public class Table {
    
    private final int startIndex;
    private final int endIndex;
    private final ArrayList<Payment> paymentTable; 
   
    public Table()
    {
        startIndex = 0;
        endIndex = 0;
        paymentTable = null;
   }
   
    public Table(int startIndex, int endIndex, ArrayList<Payment> paymentTable)
    {
        this.startIndex = startIndex;
        this.endIndex = endIndex;
        this.paymentTable = paymentTable;
    }
    
    public void createTable(boolean print)
     {
       // Column names for the table
        String[] columnNames = {"Month", "Loan", "Total Loan", 
            "Interest", "Total Int", "Payment", "Owed"};
        // Create the DefaultTableModel and stores all rows
        DefaultTableModel model= new DefaultTableModel(columnNames, 0);
        // Populate the dataHoldOne list with data from the paymentTable
        ArrayList<Object[]> dataHoldOne = new ArrayList<>();
        for (Payment payments : paymentTable) {
            String[] rowData = {payments.getMonths(), payments.getMonthlyPayment(), 
                payments.getMonthlyPaymentPaid(), payments.getMonthlyInterest(), 
                payments.getMonthlyInterestPaid(), payments.getPaidThisMonth(), 
                payments.getLoanAmount()};
                dataHoldOne.add(rowData);
           }
        //transfers the rows that user selected to be displayed from dataHoldOne to DataHoldTwo
        ArrayList<Object[]> dataHoldTwo = new ArrayList<>();
        for (int i = startIndex; i < dataHoldOne.size(); i += endIndex)
               {
                    dataHoldTwo.add(dataHoldOne.get(i));
               }
        //Transfers the rows from dataHoldTwo to the model to be displaed in table
        for (Object[] rowData : dataHoldTwo)
        {
            model.addRow(rowData);
        }
        // Create the JTable
        JTable table = new JTable(model);
        table.setDefaultRenderer(Object.class, new AlternatingRowRenderer());
        // Create a scroll pane to hold the table (optional, but recommended)
        JScrollPane scrollPane = new JScrollPane(table);
        // Create a JFrame to display the table
        JFrame frame = new JFrame("Jason's Loan Calculator Table");
        frame.getContentPane().add(scrollPane);
        frame.pack();
        frame.setVisible(true);
        frame.setSize(450, 500);
        if (print == true)
        {
            try {
                boolean complete = table.print();
                if (complete) 
                {
                    System.out.println("Printing complete.");
                } else {
                    System.out.println("Printing cancelled.");
                }
           } catch (PrinterException pe) {
            System.err.println("Error printing: " + pe.getMessage());
            }
        }
    }
}
        
        
            
        
     
