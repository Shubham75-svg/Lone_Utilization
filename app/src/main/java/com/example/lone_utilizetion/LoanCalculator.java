package com.example.lone_utilizetion;

public class LoanCalculator {
    private double loanAmount;
    private double interestRate;
    private int loanTenure; // in months
    private double emi;
    private double totalInterest;
    private double totalPayment;

    public LoanCalculator(double loanAmount, double interestRate, int loanTenure) {
        this.loanAmount = loanAmount;
        this.interestRate = interestRate;
        this.loanTenure = loanTenure;
        calculateEMI();
    }

    private void calculateEMI() {
        double monthlyRate = interestRate / 12 / 100;
        double emi = loanAmount * monthlyRate * Math.pow(1 + monthlyRate, loanTenure)
                / (Math.pow(1 + monthlyRate, loanTenure) - 1);

        this.emi = emi;
        this.totalPayment = emi * loanTenure;
        this.totalInterest = totalPayment - loanAmount;
    }

    // Getters
    public double getEmi() { return emi; }
    public double getTotalInterest() { return totalInterest; }
    public double getTotalPayment() { return totalPayment; }
    public double getLoanAmount() { return loanAmount; }
    public double getInterestRate() { return interestRate; }
    public int getLoanTenure() { return loanTenure; }
}