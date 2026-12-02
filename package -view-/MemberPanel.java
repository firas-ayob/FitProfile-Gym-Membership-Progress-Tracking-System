package view;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import controller.MemberController;
import controller.MembershipController;
import controller.PaymentController;
import model.Member;
import model.PaymentSummary;
import util.ReceiptGenerator;
public class MemberPanel extends JPanel {
   private static final long serialVersionUID = 1L;
   private MemberController controller;
   private MembershipController membershipController = new MembershipController();
   private PaymentController paymentController = new PaymentController();
   private JTable table;
   private DefaultTableModel tableModel;
   private JTextField txtName;
   private JTextField txtPhone;
   private JTextField txtSearchId;
   private JTextField txtAmount;
   private JComboBox<String> cmbPlan;
   private boolean editMode = false;
   public MemberPanel(MemberController controller) {
       this.controller = controller;
       setLayout(new BorderLayout(15, 15));
       setBackground(new Color(245, 247, 250));
       // ================= FORM PANEL =================
       JPanel formPanel = new JPanel(new GridBagLayout());
       formPanel.setOpaque(false);
       GridBagConstraints gbc = new GridBagConstraints();
       gbc.insets = new Insets(6, 6, 6, 6);
       gbc.fill = GridBagConstraints.HORIZONTAL;
       JLabel title = new JLabel("Member Management");
       title.setFont(new Font("Segoe UI", Font.BOLD, 20));
       cmbPlan = new JComboBox<>(new String[]{"Basic", "Silver", "Gold"});
       txtName = new JTextField(15);
       txtPhone = new JTextField(15);
       txtSearchId = new JTextField(10);
       txtAmount = new JTextField(10);
       txtAmount.setEditable(false);
       JButton btnAdd = createPrimaryButton("Add Member");
       JButton btnVisit = createSecondaryButton("Visit Gym");
       JButton btnEdit = createSecondaryButton("Edit Member");
       JButton btnDelete = createDangerButton("Soft Delete");
       JButton btnSearch = createSecondaryButton("Search Member");
       JButton btnPay = createPrimaryButton("Pay Membership");
       JButton btnRenew = createSecondaryButton("Renew Plan");
       JButton btnRefresh = createSecondaryButton("Refresh");
       // ===== Layout =====
       gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 4;
       formPanel.add(title, gbc);
       gbc.gridwidth = 1;
       gbc.gridy++;
       gbc.gridx = 0;
       formPanel.add(new JLabel("Membership Plan"), gbc);
       gbc.gridx = 1;
       formPanel.add(cmbPlan, gbc);
       gbc.gridx = 0; gbc.gridy++;
       formPanel.add(new JLabel("Name"), gbc);
       gbc.gridx = 1;
       formPanel.add(txtName, gbc);
       gbc.gridx = 2;
       formPanel.add(new JLabel("Phone"), gbc);
       gbc.gridx = 3;
       formPanel.add(txtPhone, gbc);
       JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
       btnPanel.setOpaque(false);
       btnPanel.add(btnAdd);
       btnPanel.add(btnVisit);
       btnPanel.add(btnEdit);
       btnPanel.add(btnDelete);
       gbc.gridx = 0; gbc.gridy++;
       gbc.gridwidth = 4;
       formPanel.add(btnPanel, gbc);
       gbc.gridwidth = 1;
       gbc.gridx = 0; gbc.gridy++;
       formPanel.add(new JLabel("Search Member ID"), gbc);
       gbc.gridx = 1;
       formPanel.add(txtSearchId, gbc);
       gbc.gridx = 2;
       formPanel.add(btnSearch, gbc);
       gbc.gridx = 3;
       formPanel.add(btnRefresh, gbc);
       gbc.gridx = 0; gbc.gridy++;
       formPanel.add(new JLabel("Payment Amount"), gbc);
       gbc.gridx = 1;
       formPanel.add(txtAmount, gbc);
       gbc.gridx = 2;
       formPanel.add(btnPay, gbc);
       gbc.gridx = 3;
       formPanel.add(btnRenew, gbc);
       add(createCard(formPanel), BorderLayout.NORTH);
       // ================= TABLE =================
       tableModel = new DefaultTableModel(
               new String[]{"ID", "Name", "Phone", "Plan", "Points"}, 0
       ) {
           public boolean isCellEditable(int r, int c) {
               return false;
           }
       };
       table = new JTable(tableModel);
       styleTable(table);
       add(new JScrollPane(table), BorderLayout.CENTER);
       // ================= ACTIONS =================
       btnAdd.addActionListener(e -> {
           String name = txtName.getText();
           String phone = txtPhone.getText();
           String plan = cmbPlan.getSelectedItem().toString();
           if (name.isEmpty() || phone.isEmpty()) {
               JOptionPane.showMessageDialog(this, "Please fill all fields");
               return;
           }
           Member m = new Member(0, name, phone, 0);
           m.setMembershipPlan(plan);
           controller.addMember(m, plan);
           refreshTable();
           resetForm();
       });
       btnVisit.addActionListener(e -> {
           int row = table.getSelectedRow();
           if (row == -1) return;
           controller.recordVisit((int) tableModel.getValueAt(row, 0));
           JOptionPane.showMessageDialog(this, "Visit recorded successfully.");
           refreshTable();
       });
       btnDelete.addActionListener(e -> {
           int row = table.getSelectedRow();
           if (row == -1) return;
           controller.deleteMember((int) tableModel.getValueAt(row, 0));
           JOptionPane.showMessageDialog(this, "Member deactivated.");
           refreshTable();
           resetForm();
       });
       btnSearch.addActionListener(e -> {
           try {
               int id = Integer.parseInt(txtSearchId.getText());
               for (int i = 0; i < tableModel.getRowCount(); i++) {
                   if ((int) tableModel.getValueAt(i, 0) == id) {
                       table.setRowSelectionInterval(i, i);
                       table.scrollRectToVisible(table.getCellRect(i, 0, true));
                       return;
                   }
               }
               JOptionPane.showMessageDialog(this, "Member not found");
           } catch (NumberFormatException ex) {
               JOptionPane.showMessageDialog(this, "Invalid ID");
           }
       });
       btnRefresh.addActionListener(e -> {
           refreshTable();
           resetForm();
       });
       table.getSelectionModel().addListSelectionListener(e -> {
           if (e.getValueIsAdjusting()) return;
           int row = table.getSelectedRow();
           if (row == -1) {
               resetForm();
               return;
           }
           int memberId = (int) tableModel.getValueAt(row, 0);
           String name = tableModel.getValueAt(row, 1).toString();
           String phone = tableModel.getValueAt(row, 2).toString();
           String plan = tableModel.getValueAt(row, 3).toString();
           txtName.setText(name);
           txtPhone.setText(phone);
           cmbPlan.setSelectedItem(plan);
           boolean hasPaid = controller.hasPaid(memberId);
           cmbPlan.setEnabled(!hasPaid);
           double baseFee = membershipController.calculateFee(plan);
           double pointsDiscount = controller.getDiscountBalance(memberId);
           double planDiscount = 0;
           if (plan.equals("Silver")) planDiscount = baseFee * 0.05;
           if (plan.equals("Gold")) planDiscount = baseFee * 0.10;
           txtAmount.setText(
                   hasPaid ? "0.0"
                           : String.valueOf(Math.max(0, baseFee - planDiscount - pointsDiscount))
           );
       });
       btnPay.addActionListener(e -> {
           int row = table.getSelectedRow();
           if (row == -1) return;
           int memberId = (int) tableModel.getValueAt(row, 0);
           String name = tableModel.getValueAt(row, 1).toString();
           String plan = tableModel.getValueAt(row, 3).toString();
           double baseFee = membershipController.calculateFee(plan);
           double pointsDiscount = controller.getDiscountBalance(memberId);
           double planDiscount = 0;
           if (plan.equals("Silver")) planDiscount = baseFee * 0.05;
           if (plan.equals("Gold")) planDiscount = baseFee * 0.10;
           double finalPaid = Double.parseDouble(txtAmount.getText());
           PaymentSummary summary = paymentController.processPayment(
                   memberId, finalPaid, baseFee, planDiscount, pointsDiscount
           );
           ReceiptGenerator.generate(memberId, name, plan, summary);
           JOptionPane.showMessageDialog(
                   this,
                   "Payment successful.\nPaid RM " + summary.getFinalPaid()
           );
           refreshTable();
           resetForm();
       });
       btnEdit.addActionListener(e -> {
           int row = table.getSelectedRow();
           if (row == -1) return;
           int memberId = (int) tableModel.getValueAt(row, 0);
           boolean hasPaid = controller.hasPaid(memberId);
           if (hasPaid) {
               controller.updateMemberBasicInfo(
                       memberId, txtName.getText(), txtPhone.getText()
               );
           } else {
               controller.updateMemberFull(
                       memberId,
                       txtName.getText(),
                       txtPhone.getText(),
                       cmbPlan.getSelectedItem().toString()
               );
           }
           JOptionPane.showMessageDialog(this, "Member updated successfully.");
           refreshTable();
           resetForm();
       });
       btnRenew.addActionListener(e -> {
           int row = table.getSelectedRow();
           if (row == -1) return;
           int confirm = JOptionPane.showConfirmDialog(
                   this,
                   "Renew membership for next period?",
                   "Confirm Renewal",
                   JOptionPane.YES_NO_OPTION
           );
           if (confirm != JOptionPane.YES_OPTION) return;
           controller.renewMembership(
                   (int) tableModel.getValueAt(row, 0)
           );
           JOptionPane.showMessageDialog(
                   this,
                   "Membership renewed.\nPayment required for new period."
           );
           refreshTable();
           resetForm();
       });
       refreshTable();
   }
   // ================= UI HELPERS =================
   private JPanel createCard(JPanel content) {
       JPanel card = new JPanel(new BorderLayout());
       card.setBackground(Color.WHITE);
       card.setBorder(BorderFactory.createCompoundBorder(
               BorderFactory.createLineBorder(new Color(52, 152, 219), 2),
               BorderFactory.createEmptyBorder(15, 15, 15, 15)
       ));
       card.add(content, BorderLayout.CENTER);
       return card;
   }
   private void styleTable(JTable table) {
       table.setRowHeight(28);
       table.setShowVerticalLines(false);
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
   private JButton createDangerButton(String text) {
       JButton btn = new JButton(text);
       btn.setBackground(new Color(231, 76, 60));
       btn.setForeground(Color.WHITE);
       btn.setFocusPainted(false);
       btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
       return btn;
   }
   private void resetForm() {
       txtName.setText("");
       txtPhone.setText("");
       txtSearchId.setText("");
       txtAmount.setText("");
       cmbPlan.setEnabled(true);
       cmbPlan.setSelectedIndex(0);
       table.clearSelection();
   }
   public void refreshTable() {
       tableModel.setRowCount(0);
       for (Member m : controller.getAllMembers()) {
           if (m.isActive()) {
               tableModel.addRow(new Object[]{
                       m.getMemberId(),
                       m.getName(),
                       m.getPhone(),
                       m.getMembershipPlan(),
                       m.getPoints()
               });
           }
       }
   }
}
