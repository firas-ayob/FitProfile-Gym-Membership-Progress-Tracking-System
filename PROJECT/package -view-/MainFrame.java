package view;

import controller.MemberController;
import controller.PointController;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MainFrame extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTabbedPane tabbedPane;

    public MainFrame() {

        setFont(new Font("Arial Black", Font.BOLD, 15));

        // ===== Controllers =====
        MemberController memberController = new MemberController();
        PointController pointController = new PointController();

        setTitle("FitProfile Gym System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 650);
        setLocationRelativeTo(null);

        contentPane = new JPanel(new BorderLayout());
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);

        // ===== Tabs =====
        tabbedPane = new JTabbedPane();
        contentPane.add(tabbedPane, BorderLayout.CENTER);

        // 🔹 CREATE ONCE (IMPORTANT)
        MemberPanel memberPanel = new MemberPanel(memberController);
        RedeemPointPanel redeemPanel =
                new RedeemPointPanel(memberController, pointController, memberPanel);
        VisitLogPanel visitPanel = new VisitLogPanel();

        tabbedPane.addTab("Members", memberPanel);
        tabbedPane.addTab("Redeem Points", redeemPanel);
        tabbedPane.addTab("Visit History", visitPanel);

        // ⭐ FORCE DEFAULT TAB
        tabbedPane.setSelectedIndex(0);

        setVisible(true);
    }

    // OPTIONAL (nice for future)
    public void showMembersTab() {
        tabbedPane.setSelectedIndex(0);
    }
}
