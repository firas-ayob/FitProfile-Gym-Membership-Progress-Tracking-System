package model;

public class MembershipPlan {

    private int planId;
    private String planName;
    private double price;
    private double discountRate; // percentage (0.0 – 1.0)

    public MembershipPlan(int planId, String planName,
                          double price, double discountRate) {
        this.planId = planId;
        this.planName = planName;
        this.price = price;
        this.discountRate = discountRate;
    }

    public int getPlanId() {
        return planId;
    }

    public String getPlanName() {
        return planName;
    }

    public double getPrice() {
        return price;
    }

    public double getDiscountRate() {
        return discountRate;
    }
}