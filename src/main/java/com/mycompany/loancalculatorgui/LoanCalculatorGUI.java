/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.loancalculatorgui;

import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.*;
import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.JScrollPane;

/**
 *
 * @author Jason
 */
public class LoanCalculatorGUI extends JFrame implements ActionListener 
{
    public static final int WIDTH = 1000;
    public static final int HEIGHT = 600;
    public static final int LINES = 28;
    public static final int CHAR_PER_LINE = 40;

    private JTextField loanAmountInput;
    private JTextField interestRateInput;
    private JTextField monthylPaymentInput;
    private JTextField yearsInput;
    private JTextArea outputDisplay;
    private double loanAmount = 0;
    private double interestRate = 0;
    private double monthlyPayment = 0;
    private double years = 0;
    private double monthlyInterest = 0;
    private double monthlyPaymentHold = 0;
    private double monthlyPaymentPaid = 0;
    private double monthlyInterestPaid = 0;
    private double firstPayment = 0;
    private int months = 0;
    private boolean print = false;
    ArrayList<Payment> paymentData = new ArrayList<>();
    Payment paymentInfo = new Payment();
    Table createPaymentTable = new Table();
    
    public static void main(String[] args) 
    {
    LoanCalculatorGUI aLoanCalculatorGUI = new LoanCalculatorGUI();
    aLoanCalculatorGUI.setVisible(true);
    }
     
    public LoanCalculatorGUI()
    {
        setTitle("Jason's Loan Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(WIDTH, HEIGHT);
        setLayout(new BorderLayout());
        JPanel textPanel = new JPanel();
        textPanel.setLayout(new FlowLayout());
        textPanel.setBackground(Color.green);
        textPanel.setPreferredSize(new Dimension(40, 50));
        JLabel loan = new JLabel("Loan Amount:");
        JLabel interest = new JLabel("Interest Rate:");
        JLabel payment = new JLabel("Monthly Payment:");
        JLabel loanYears = new JLabel("Years");
        loanAmountInput = new JTextField();
        loanAmountInput.setPreferredSize(new Dimension(130, 30));
        interestRateInput = new JTextField();
        interestRateInput.setPreferredSize(new Dimension(130, 30));
        monthylPaymentInput = new JTextField("0");
        monthylPaymentInput.setPreferredSize(new Dimension(130, 30));
        yearsInput = new JTextField("0");
        yearsInput.setPreferredSize(new Dimension(130, 30));
        loanAmountInput.setBackground(Color.ORANGE);
        interestRateInput.setBackground(Color.ORANGE);
        monthylPaymentInput.setBackground(Color.ORANGE);
        yearsInput.setBackground(Color.ORANGE);
        textPanel.add(loan);
        textPanel.add(loanAmountInput);
        textPanel.add(interest);
        textPanel.add(interestRateInput);
        textPanel.add(payment);
        textPanel.add(monthylPaymentInput);
        textPanel.add(loanYears);
        textPanel.add(yearsInput);
        add(textPanel, BorderLayout.NORTH);
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.YELLOW);
        buttonPanel.setLayout(new FlowLayout());
        //buttonPanel.setPreferredSize(new Dimension(60, 80));
        JButton annualButton = new JButton("Annual");
        annualButton.addActionListener(this);
        annualButton.setPreferredSize(new Dimension(120, 30));
        buttonPanel.add(annualButton);
        JButton semiAnnualButton = new JButton("Semi Annual");
        semiAnnualButton.addActionListener(this);
        semiAnnualButton.setPreferredSize(new Dimension(120, 30));
        buttonPanel.add(semiAnnualButton);
        JButton monthlyButton = new JButton("Monthly");
        monthlyButton.addActionListener(this);
        monthlyButton.setPreferredSize(new Dimension(120, 30));
        buttonPanel.add(monthlyButton);
        JButton tableButton = new JButton("View Table");
        tableButton.addActionListener(this);
        tableButton.setPreferredSize(new Dimension(120, 30));
        buttonPanel.add(tableButton);
        JButton printButton = new JButton("Print Table");
        printButton.addActionListener(this);
        printButton.setPreferredSize(new Dimension(120, 30));
        buttonPanel.add(printButton);
        JButton clearButton = new JButton("Clear");
        clearButton.addActionListener(this);
        clearButton.setPreferredSize(new Dimension(120, 30));
        buttonPanel.add(clearButton);
        add(buttonPanel, BorderLayout.CENTER);
        JPanel outputPanel = new JPanel();
        outputPanel.setBackground(Color.blue);
        outputDisplay = new JTextArea(LINES, CHAR_PER_LINE);
        outputDisplay.setBackground(Color.CYAN);
        outputPanel.add(outputDisplay);
        JScrollPane scrolledText = new JScrollPane(outputDisplay);
        //scrolledText.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        scrolledText.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        outputPanel.add(scrolledText);
        add(outputPanel, BorderLayout.SOUTH);
        this.setResizable(false);
    }
    
    @Override
    public void actionPerformed(ActionEvent e)
    {
        try {
                assumingCorrectNumberFormats(e);
            }
        catch(NumberFormatException e2)
                {
                    clear();
                      outputDisplay.append("Enter intergers or decimals only.");
                      outputDisplay.append("\n");
                      outputDisplay.append("Be certain that an interger or a "
                              + "decimal has been entered in all four fields.");
                      outputDisplay.append("\n");
                      outputDisplay.append("Make sure that unused fields have a 0 entered.");
                      outputDisplay.append("\n");
                      outputDisplay.append("Please try again");
                }
    }
    
   public void assumingCorrectNumberFormats(ActionEvent e)
    {
        String actionCommand = e.getActionCommand();
        double paymentYears = paymentInfo.stringToDouble(yearsInput.getText());
        switch (actionCommand)
        {
            case "Annual":
                 clearExceptText();
                 if (paymentYears  > 0)
                 {
                     calculateFirstPayment(); 
                 }
                 else if (paymentYears  == 0)
                 {
                     calculatePayments();
                 }
                  displayLoanData(11, 12);
                  createPaymentTable = new Table(11, 12, paymentData);
                  break;
            case "Semi Annual":
                 clearExceptText();
                 if (paymentYears  > 0)
                 {
                     calculateFirstPayment(); 
                 }
                 else if (paymentYears == 0)
                 {
                     calculatePayments();
                 }
                 displayLoanData(5, 6);
                createPaymentTable = new Table(5, 6, paymentData);
                break;
            case "Monthly":
                 clearExceptText();
                 if (paymentYears > 0)
                 {
                     calculateFirstPayment(); 
                 }
                 else if (paymentYears == 0)
                 {
                     calculatePayments();
                 }
                 displayLoanData(0, 1);
                 createPaymentTable = new Table(0, 1, paymentData);
                 break;
            case "View Table":
               print = false;
               if (!(paymentData.isEmpty()))
                {
                    createPaymentTable.createTable(print);
                }
               else if (paymentData.isEmpty())
               {
                   outputDisplay.append("You must click on either one of the \n "
                           + "Annual, Semi Annual, or Monthly buttons first.");
               }
               break;
            case "Print Table":
               print = true;
               if (!(paymentData.isEmpty()))
                {
                    createPaymentTable.createTable(print);
                }
                else if (paymentData.isEmpty())
               {
                   outputDisplay.append("You must click on either one of the \n "
                           + "Annual, Semi Annual, or Monthly buttons first.");
               }
                break;
            case "Clear":
                 clear();
                 break;
        }
    }
   
   private void calculateFirstPayment()
    {
         loanAmount = paymentInfo.stringToDouble(loanAmountInput.getText());
         interestRate = paymentInfo.stringToDouble(interestRateInput.getText());
         years = paymentInfo.stringToDouble(yearsInput.getText());
         double getFirstPayment = paymentInfo.firstPaymentCalculator(loanAmount, interestRate, years);
         firstPayment = getFirstPayment;
         calculatePaymentsYears(firstPayment);
    }
   
    private void calculatePayments()
    {
           loanAmount = paymentInfo.stringToDouble(loanAmountInput.getText());
           interestRate = paymentInfo.stringToDouble(interestRateInput.getText());
           monthlyInterest = paymentInfo.monthlyInterestCalc(interestRate, loanAmount);
           monthlyPayment = paymentInfo.stringToDouble(monthylPaymentInput.getText());
           monthlyPaymentHold = monthlyPayment;
           //For loop "IF" statement boolean condition
           int monthlyInterestInt = (int) Math.round(monthlyInterest);
           int monthlyPaymentInt  = (int) Math.round(monthlyPayment);
           int firstPaymentInt  = (int) Math.round(firstPayment);
           System.out.println("First Payment " + firstPaymentInt);
           if (monthlyPaymentInt < monthlyInterestInt)
           {  
               monthylPaymentInput.setText(null);
               monthlyPayment = 0;
               outputDisplay.append("Your monthly payment is too low.");
               outputDisplay.append("\n");
               outputDisplay.append(paymentInfo.moneyFormat(monthlyInterest));
           }
           while ((loanAmount >= 0) && (monthlyPaymentInt >= monthlyInterestInt))
            {
                if (loanAmount < monthlyPayment) {
                    monthlyPayment = loanAmount;
                    monthlyPaymentPaid += monthlyPayment;
                    loanAmount -= monthlyPayment;
                    monthlyInterestPaid +=  monthlyInterest;
                    months += 1;
                    paymentData.add(new Payment(months, monthlyPayment, monthlyPaymentPaid, 
                            monthlyInterest, monthlyInterestPaid, loanAmount));
                    break;
               }
               monthlyInterest = paymentInfo.monthlyInterestCalc(interestRate, loanAmount);
               monthlyPayment = monthlyPaymentHold - monthlyInterest;
               loanAmount -= monthlyPayment;
               monthlyPaymentPaid += monthlyPayment;
               monthlyInterestPaid +=  monthlyInterest;
               months += 1;
               paymentData.add(new Payment(months, monthlyPayment, monthlyPaymentPaid,
                        monthlyInterest, monthlyInterestPaid, loanAmount));
               }
       }
    
    public void calculatePaymentsYears(double monthlyPaymentYears)
    {
           loanAmount = paymentInfo.stringToDouble(loanAmountInput.getText());
           interestRate = paymentInfo.stringToDouble(interestRateInput.getText());
           monthlyInterest = paymentInfo.monthlyInterestCalc(interestRate, loanAmount);
           monthlyPaymentHold = monthlyPaymentYears;
           int monthlyInterestInt = (int) Math.round(monthlyInterest);
           int monthlyPaymentInt  = (int) Math.round(monthlyPaymentYears);
           while ((loanAmount >= 0) && (monthlyPaymentInt >= monthlyInterestInt))
            {
                if (loanAmount <= firstPayment) {
                    monthlyPaymentYears = loanAmount;
                    monthlyPaymentPaid += monthlyPaymentYears;
                    loanAmount -= monthlyPaymentYears;
                    monthlyInterestPaid +=  monthlyInterest;
                    months += 1;
                    paymentData.add(new Payment(months, monthlyPaymentYears, monthlyPaymentPaid, 
                            monthlyInterest, monthlyInterestPaid, loanAmount));
                     System.out.println("Loan Amount " + paymentInfo.getLoanAmount());
                    break;
               }
               monthlyInterest = paymentInfo.monthlyInterestCalc(interestRate, loanAmount);
               monthlyPaymentYears = monthlyPaymentHold - monthlyInterest;
               loanAmount -= monthlyPaymentYears;
               monthlyPaymentPaid += monthlyPaymentYears;
               monthlyInterestPaid +=  monthlyInterest;
               months += 1;
               paymentData.add(new Payment(months, monthlyPaymentYears, monthlyPaymentPaid,
                        monthlyInterest, monthlyInterestPaid, loanAmount));
               }
            System.out.println("Loan Amount " + paymentInfo.getLoanAmount());
       }
    
    private void displayLoanData(int startIndex, int endIndex)
   {
       for (int i = startIndex; i < paymentData.size(); i += endIndex)
               {
                    outputDisplay.append(paymentData.get(i).toString());
               }
                for (Payment payment : paymentData)
               {    
                    if (payment.getMonthsInt() == months)
                    {
                        months++;
                    }
               }
       outputDisplay.append("This loan will be paid off in " + months/12 + " years.");
    }
    
    private void clearExceptText()
    {
        loanAmount = 0;
        interestRate = 0;
        monthlyPayment = 0;
        monthlyInterest = 0;
        monthlyPaymentHold = 0;
        monthlyPaymentPaid = 0;
        monthlyInterestPaid = 0;
        months = 0;
        years = 0;
        firstPayment = 0;
        outputDisplay.setText(null);
        paymentData.clear();
    }
    
    private void clear()
    {
        loanAmount = 0;
        interestRate = 0;
        monthlyPayment = 0;
        monthlyInterest = 0;
        monthlyPaymentHold = 0;
        monthlyPaymentPaid = 0;
        monthlyInterestPaid = 0;
        years = 0;
        months = 0;
        firstPayment = 0;
        loanAmountInput.setText(null);
        interestRateInput.setText(null);
        monthylPaymentInput.setText(null);
        outputDisplay.setText(null);
        yearsInput.setText("0");
        monthylPaymentInput.setText("0");
        paymentData.clear();
    }
    
}
    


 