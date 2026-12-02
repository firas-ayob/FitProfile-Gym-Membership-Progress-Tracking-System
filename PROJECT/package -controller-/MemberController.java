package controller;

import model.Member;
import database.MyDatabase;
import java.sql.*;
import java.util.ArrayList;

public class MemberController {

    // CREATE
	public void addMember(Member m, String plan) {

	    String sql =
	        "INSERT INTO members (name, phone, points, active, membership_plan) " +
	        "VALUES (?, ?, 0, TRUE, ?)";

	    try (Connection con = MyDatabase.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setString(1, m.getName());
	        ps.setString(2, m.getPhone());
	        ps.setString(3, plan);
	        ps.executeUpdate();

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}
    // READ (by ID) ✅
    public Member getMemberById(int memberId) {

        String sql = "SELECT * FROM members WHERE member_id = ? AND active = TRUE";

        try (Connection con = MyDatabase.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, memberId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Member(
                    rs.getInt("member_id"),
                    rs.getString("name"),
                    rs.getString("phone"),
                    rs.getInt("points")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // READ (all) ✅
    public ArrayList<Member> getAllMembers() {

        ArrayList<Member> list = new ArrayList<>();

        String sql =
            "SELECT member_id, name, phone, points, membership_plan, active " +
            "FROM members WHERE active = 1";

        try (Connection con = MyDatabase.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Member m = new Member(
                    rs.getInt("member_id"),
                    rs.getString("name"),
                    rs.getString("phone"),
                    rs.getInt("points")
                );
                m.setMembershipPlan(rs.getString("membership_plan"));
                list.add(m);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // VISIT GYM (+10 points + log) ✅
    public void recordVisit(int memberId) {

        String sql =
            "UPDATE members " +
            "SET points = points + " +
            "CASE " +
            "  WHEN membership_plan = 'Gold' THEN 20 " +
            "  WHEN membership_plan = 'Silver' THEN 15 " +
            "  ELSE 10 " +
            "END " +
            "WHERE member_id = ?";

        try (Connection con = MyDatabase.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, memberId);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // SOFT DELETE ✅
    public void deleteMember(int memberId) {

        String sql = "UPDATE members SET active = FALSE WHERE member_id = ?";

        try (Connection con = MyDatabase.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, memberId);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public Member searchMemberById(int memberId) {
        return getMemberById(memberId);
    }
    
    public boolean hasPaid(int memberId) {
        String sql = "SELECT has_paid FROM members WHERE member_id = ?";

        try (Connection con = MyDatabase.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, memberId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getBoolean("has_paid");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
    
    public double getDiscountBalance(int memberId) {

        String sql =
            "SELECT discount_balance FROM members WHERE member_id = ?";

        try (Connection con = MyDatabase.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, memberId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getDouble("discount_balance");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }
    
    public void updateMember(int memberId, String name, String phone, String plan) {

        String sql =
            "UPDATE members SET name = ?, phone = ?, membership_plan = ? " +
            "WHERE member_id = ?";

        try (Connection con = MyDatabase.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setString(3, plan);
            ps.setInt(4, memberId);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void renewMembership(int memberId) {

        String sql =
            "UPDATE members SET has_paid = 0 WHERE member_id = ?";

        try (Connection con = MyDatabase.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, memberId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void updateMemberBasicInfo(int id, String name, String phone) {
        String sql =
            "UPDATE members SET name = ?, phone = ? WHERE member_id = ?";

        try (Connection con = MyDatabase.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setInt(3, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void updateMemberFull(int id, String name, String phone, String plan) {
        String sql =
            "UPDATE members SET name = ?, phone = ?, membership_plan = ? WHERE member_id = ?";

        try (Connection con = MyDatabase.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setString(3, plan);
            ps.setInt(4, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
