package controller;

public class MembershipController {

    public double calculateFee(String plan) {

        switch (plan) {
            case "Silver":
                return 150.0 * 0.90; // 10% discount
            case "Gold":
                return 200.0 * 0.80; // 20% discount
            default: // Basic
                return 100.0;
        }
    }
}