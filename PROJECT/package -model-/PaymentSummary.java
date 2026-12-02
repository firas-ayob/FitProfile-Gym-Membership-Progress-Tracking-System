package model;

public class PaymentSummary {

    private double basePrice;
    private double planDiscount;
    private double pointsDiscount;
    private double finalPaid;

    public PaymentSummary(
            double basePrice,
            double planDiscount,
            double pointsDiscount,
            double finalPaid
    ) {
        this.basePrice = basePrice;
        this.planDiscount = planDiscount;
        this.pointsDiscount = pointsDiscount;
        this.finalPaid = finalPaid;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public double getPlanDiscount() {
        return planDiscount;
    }

    public double getPointsDiscount() {
        return pointsDiscount;
    }

    public double getDiscountAmount() {
        return planDiscount + pointsDiscount;
    }

    public double getFinalPaid() {
        return finalPaid;
    }

    public int getRedeemedPoints() {
        return (int)(pointsDiscount / 0.10); // RM0.10 per point
    }
}
