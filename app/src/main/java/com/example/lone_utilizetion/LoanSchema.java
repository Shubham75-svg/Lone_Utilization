package com.example.lone_utilizetion;

public class LoanSchema {
    private String id;
    private String name;
    private String description;
    private double maxAmount;
    private double interestRate;
    private int tenureMonths;
    private String eligibility;
    private String category;
    private boolean zeroInterest;

    public LoanSchema() {
        // Default constructor
    }

    public LoanSchema(String id, String name, String description, double maxAmount,
                      double interestRate, int tenureMonths, String eligibility,
                      String category, boolean zeroInterest) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.maxAmount = maxAmount;
        this.interestRate = interestRate;
        this.tenureMonths = tenureMonths;
        this.eligibility = eligibility;
        this.category = category;
        this.zeroInterest = zeroInterest;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getMaxAmount() { return maxAmount; }
    public void setMaxAmount(double maxAmount) { this.maxAmount = maxAmount; }

    public double getInterestRate() { return interestRate; }
    public void setInterestRate(double interestRate) { this.interestRate = interestRate; }

    public int getTenureMonths() { return tenureMonths; }
    public void setTenureMonths(int tenureMonths) { this.tenureMonths = tenureMonths; }

    public String getEligibility() { return eligibility; }
    public void setEligibility(String eligibility) { this.eligibility = eligibility; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public boolean isZeroInterest() { return zeroInterest; }
    public void setZeroInterest(boolean zeroInterest) { this.zeroInterest = zeroInterest; }
}