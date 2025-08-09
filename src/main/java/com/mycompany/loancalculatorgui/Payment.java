/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.loancalculatorgui;

import java.text.NumberFormat;
import java.util.Locale;

/**
 *
 * @author Jason
 */
public class Payment {
    private int months;
    private double monthlyPayment;
    private double monthlyPaymentPaid;
    private double monthlyInterest;
    private double monthlyInterestPaid;
    private double loanAmount;

    public Payment() 
    {
        months = 0;
        monthlyPayment = 0;
        monthlyPaymentPaid = 0;
        monthlyInterest = 0;
        monthlyInterestPaid = 0;
        loanAmount = 0;
    }

    public Payment(int months, double monthlyPayment, double monthlyPaymentPaid,
            double monthlyInterest, double monthlyInterestPaid, double loanAmount) {
        this.months = months;
        this.monthlyPayment = monthlyPayment;
        this.monthlyPaymentPaid = monthlyPaymentPaid;
        this.monthlyInterest = monthlyInterest;
        this.monthlyInterestPaid = monthlyInterestPaid;
        this.loanAmount = loanAmount;
    }
    
    @Override
    public String toString() {
        return ("Month: " + months + " Payment" + "\n" + "Loan Amount Paid: " +
                moneyFormat(monthlyPayment) + "\n" + "Total Loan Amount Paid: " +
                moneyFormat(monthlyPaymentPaid)
                + "\n" + "Interest Paid: " + moneyFormat(monthlyInterest) + "\n" +
                "Total Interest Paid: " + moneyFormat(monthlyInterestPaid) + "\n" + 
                "Total amount paid this month: " + 
                moneyFormat(monthlyPayment + monthlyInterest) + "\n"   + "Amount Owed: " +
                moneyFormat(loanAmount) + "\n" + " " + "\n");
    }
    
    public String moneyFormat(double input) {
        Locale locale = new Locale("en", "US");
        NumberFormat currencyFormater = NumberFormat.getCurrencyInstance(locale);
        String formatedCurrency = currencyFormater.format(input);
        return formatedCurrency;
    }

    public double monthlyInterestCalc(double interestRate, double loanAmount) {
        double interestRatePercentage = interestRate / 100;
        double monthlyInterestPay = (loanAmount * interestRatePercentage) / 12;
        return monthlyInterestPay;
    }

    public double stringToDouble(String stringObject) {
        return Double.parseDouble(stringObject.trim());
    }
    
    public double firstPaymentCalculator(double loan, double interest, double years)
    {
        double monthsLocal = years * 12;
        double formulaTop = loan * (interest/100/12) * Math.pow(1 + interest/100/12, monthsLocal);
        double formulaBottom = Math.pow((1 + interest/100/12), monthsLocal) - 1;
        double firstPayment = formulaTop / formulaBottom;
        return firstPayment;
    }
    
    public int getMonthsInt(){
        return months;
    }

    public String getMonths(){
        String monthString = Integer.toString(months);
        return monthString;
    }
    
    public String getMonthlyPayment(){
        return moneyFormat(monthlyPayment);
    }
    
    public String getMonthlyPaymentPaid(){
        return moneyFormat(monthlyPaymentPaid); 
    }
    
    public String getMonthlyInterest(){
        return moneyFormat(monthlyInterest);
    }
    
    public String getPaidThisMonth(){
        double monthPaid = monthlyPayment + monthlyInterest;
        return moneyFormat(monthPaid);
    }
    
    public String getMonthlyInterestPaid(){
        return moneyFormat(monthlyInterestPaid);
    }
    
    public String getLoanAmount(){
        return moneyFormat(loanAmount);
    }
}
