package controller;

import java.sql.SQLException;

import com.mysql.jdbc.Connection;
import com.mysql.jdbc.PreparedStatement;

import database.MyDatabase;

public class PointController {

	public double redeemPoints(int memberId, int pointsToRedeem) {

	    double discount = pointsToRedeem * 0.10; // RM0.10 per point

	    String sql =
	        "UPDATE members " +
	        "SET points = points - ?, discount_balance = discount_balance + ? " +
	        "WHERE member_id = ? AND points >= ?";

	    try (Connection con = (Connection) MyDatabase.getConnection();
	         PreparedStatement ps = (PreparedStatement) con.prepareStatement(sql)) {

	        ps.setInt(1, pointsToRedeem);
	        ps.setDouble(2, discount);
	        ps.setInt(3, memberId);
	        ps.setInt(4, pointsToRedeem);

	        int updated = ps.executeUpdate();

	        if (updated > 0) {
	            return discount;
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return 0;
	}

    // Calculation component (MARKS!)
    public double calculateDiscount(int points) {
        return points * 0.10; // RM0.10 per point
    }
}
