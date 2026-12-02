package model;

public class Member {
    private int memberId;
    private String name;
    private String phone;
    private int points;
    private boolean active;
    private String membershipPlan;

    public Member(int memberId, String name, String phone, int points) {
        this.memberId = memberId;
        this.name = name;
        this.phone = phone;
        this.points = points;
        this.active = true;
        this.membershipPlan = "Basic";
    }

    // Getters & Setters
    public int getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public int getPoints() {
        return points;
    }

    public boolean isActive() {
        return active;
    }

    public void addPoints(int value) {
        this.points += value;
    }

    public void redeemPoints(int value) {
        this.points -= value;
    }

    public void deactivate() {
        this.active = false;
    }
    
    public String getMembershipPlan() {
        return membershipPlan;
    }

    public void setMembershipPlan(String membershipPlan) {
        this.membershipPlan = membershipPlan;
    }
}
