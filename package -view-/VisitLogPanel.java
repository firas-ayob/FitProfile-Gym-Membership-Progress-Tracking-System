package view;
import database.MyDatabase;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.sql.*;
import java.text.SimpleDateFormat;
public class VisitLogPanel extends JPanel {
   private static final long serialVersionUID = 1L;
   private DefaultTableModel tableModel;
   private JLabel lblTotalVisits;
   private JLabel lblTodayVisits;
   public VisitLogPanel() {
       setLayout(new BorderLayout(15, 15));
       setBackground(new Color(245, 247, 250));
       // ================= TOP CARD =================
       JPanel topCard = new JPanel(new GridBagLayout());
       topCard.setBackground(Color.WHITE);
       topCard.setBorder(BorderFactory.createCompoundBorder(
               BorderFactory.createLineBorder(new Color(52, 152, 219), 2),
               BorderFactory.createEmptyBorder(15, 15, 15, 15)
       ));
       GridBagConstraints gbc = new GridBagConstraints();
       gbc.insets = new Insets(8, 8, 8, 8);
       gbc.fill = GridBagConstraints.HORIZONTAL;
       JLabel title = new JLabel("Member Visit History");
       title.setFont(new Font("Segoe UI", Font.BOLD, 20));
       JTextField txtMemberId = new JTextField(10);
       JButton btnSearch = createPrimaryButton("Search");
       JButton btnRefresh = createSecondaryButton("Refresh");
       lblTotalVisits = new JLabel("Total Visits: 0");
       lblTodayVisits = new JLabel("Today's Visits: 0");
       lblTotalVisits.setFont(new Font("Segoe UI", Font.BOLD, 14));
       lblTodayVisits.setFont(new Font("Segoe UI", Font.BOLD, 14));
       // ===== Layout =====
       gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 4;
       topCard.add(title, gbc);
       gbc.gridy++;
       gbc.gridwidth = 1;
       topCard.add(new JLabel("Member ID:"), gbc);
       gbc.gridx = 1;
       topCard.add(txtMemberId, gbc);
       gbc.gridx = 2;
       topCard.add(btnSearch, gbc);
       gbc.gridx = 3;
       topCard.add(btnRefresh, gbc);
       gbc.gridx = 0; gbc.gridy++;
       topCard.add(lblTotalVisits, gbc);
       gbc.gridx = 1;
       topCard.add(lblTodayVisits, gbc);
       add(topCard, BorderLayout.NORTH);
       // ================= TABLE =================
       tableModel = new DefaultTableModel(
               new String[]{"Visit ID", "Member ID", "Visit Date & Time"}, 0);
       JTable table = new JTable(tableModel);
       styleTable(table);
       add(new JScrollPane(table), BorderLayout.CENTER);
       // ================= INIT LOAD =================
       loadAllVisits();
       // ================= ACTIONS =================
       btnSearch.addActionListener(e -> {
           try {
               int memberId = Integer.parseInt(txtMemberId.getText());
               loadVisitsByMember(memberId);
           } catch (NumberFormatException ex) {
               JOptionPane.showMessageDialog(
                       this,
                       "Please enter a valid Member ID",
                       "Invalid Input",
                       JOptionPane.ERROR_MESSAGE
               );
           }
       });
       btnRefresh.addActionListener(e -> {
           txtMemberId.setText("");
           loadAllVisits();
       });
   }
   // ================= DB LOADERS =================
   private void loadAllVisits() {
       tableModel.setRowCount(0);
       int total = 0;
       int today = 0;
       String sql = "SELECT * FROM visit_log ORDER BY visit_date DESC";
       SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy, hh:mm a");
       try (Connection con = MyDatabase.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
           while (rs.next()) {
               Timestamp ts = rs.getTimestamp("visit_date");
               tableModel.addRow(new Object[]{
                       rs.getInt("visit_id"),
                       rs.getInt("member_id"),
                       sdf.format(ts)
               });
               total++;
               if (ts.toLocalDateTime().toLocalDate()
                       .equals(java.time.LocalDate.now())) {
                   today++;
               }
           }
       } catch (SQLException e) {
           e.printStackTrace();
       }
       lblTotalVisits.setText("Total Visits: " + total);
       lblTodayVisits.setText("Today's Visits: " + today);
   }
   private void loadVisitsByMember(int memberId) {
       tableModel.setRowCount(0);
       int total = 0;
       String sql = "SELECT * FROM visit_log WHERE member_id = ? ORDER BY visit_date DESC";
       SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy, hh:mm a");
       try (Connection con = MyDatabase.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {
           ps.setInt(1, memberId);
           ResultSet rs = ps.executeQuery();
           while (rs.next()) {
               tableModel.addRow(new Object[]{
                       rs.getInt("visit_id"),
                       rs.getInt("member_id"),
                       sdf.format(rs.getTimestamp("visit_date"))
               });
               total++;
           }
       } catch (SQLException e) {
           e.printStackTrace();
       }
       lblTotalVisits.setText("Total Visits: " + total);
       lblTodayVisits.setText("Today's Visits: -");
   }
   // ================= UI HELPERS =================
   private void styleTable(JTable table) {
       table.setRowHeight(28);
       table.setShowVerticalLines(false);
       table.setGridColor(new Color(220, 220, 220));
       table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
       JTableHeader header = table.getTableHeader();
       header.setBackground(new Color(52, 152, 219));
       header.setForeground(Color.WHITE);
       header.setFont(new Font("Segoe UI", Font.BOLD, 14));
   }
   private JButton createPrimaryButton(String text) {
       JButton btn = new JButton(text);
       btn.setBackground(new Color(52, 152, 219));
       btn.setForeground(Color.WHITE);
       btn.setFocusPainted(false);
       btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
       btn.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
       return btn;
   }
   private JButton createSecondaryButton(String text) {
       JButton btn = new JButton(text);
       btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
       return btn;
   }
}
