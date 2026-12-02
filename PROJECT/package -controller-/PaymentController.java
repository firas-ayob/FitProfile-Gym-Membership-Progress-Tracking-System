package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import database.MyDatabase;
import model.PaymentSummary;

public class PaymentController {

    // THIS IS THE METHOD YOU ASKED ABOUT
	public PaymentSummary processPayment(
	        int memberId,
	        double finalPaid,
	        double baseFee,
	        double planDiscount,
	        double pointsDiscount) {

	    try (Connection con = MyDatabase.getConnection()) {

	        // INSERT payment
	        String q1 = """
	            INSERT INTO payments
	            (member_id, amount, discount_used)
	            VALUES (?, ?, ?)
	        """;
	        PreparedStatement ps1 = con.prepareStatement(q1);
	        ps1.setInt(1, memberId);
	        ps1.setDouble(2, finalPaid);
	        ps1.setDouble(3, planDiscount + pointsDiscount);
	        ps1.executeUpdate();

	        // UPDATE member
	        String q2 = """
	            UPDATE members
	            SET has_paid = 1,
	                discount_balance = 0
	            WHERE member_id = ?
	        """;
	        PreparedStatement ps2 = con.prepareStatement(q2);
	        ps2.setInt(1, memberId);
	        ps2.executeUpdate();

	        return new PaymentSummary(
	            baseFee,
	            planDiscount,
	            pointsDiscount,
	            finalPaid
	        );

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return null;
	}

}
