package view;
import controller.MemberController;
import controller.PointController;
import javax.swing.*;
import java.awt.*;
public class RedeemPointPanel extends JPanel {
   private static final long serialVersionUID = 1L;
   public RedeemPointPanel(MemberController memberController,
                           PointController pointController,
                           MemberPanel memberPanel) {
       setLayout(new GridBagLayout());
       setBackground(new Color(245, 247, 250));
       GridBagConstraints gbc = new GridBagConstraints();
       gbc.insets = new Insets(10, 10, 10, 10);
       gbc.fill = GridBagConstraints.HORIZONTAL;
       // ===== Card Panel =====
       JPanel card = new JPanel(new GridBagLayout());
       card.setBackground(Color.WHITE);
       card.setBorder(BorderFactory.createCompoundBorder(
               BorderFactory.createLineBorder(new Color(52, 152, 219), 2),
               BorderFactory.createEmptyBorder(20, 20, 20, 20)
       ));
       GridBagConstraints c = new GridBagConstraints();
       c.insets = new Insets(8, 8, 8, 8);
       c.fill = GridBagConstraints.HORIZONTAL;
       // ===== Components =====
       JLabel title = new JLabel("Redeem Reward Points");
       title.setFont(new Font("Segoe UI", Font.BOLD, 20));
       JTextField txtMemberId = new JTextField(15);
       JTextField txtPoints = new JTextField(15);
       JLabel lblName = new JLabel("Name: -");
       JLabel lblAvailable = new JLabel("Available Points: -");
       lblAvailable.setFont(new Font("Segoe UI", Font.BOLD, 14));
       JProgressBar progressBar = new JProgressBar();
       progressBar.setStringPainted(true);
       JLabel lblDiscount = new JLabel("Estimated Discount: RM 0.00");
       lblDiscount.setFont(new Font("Segoe UI", Font.BOLD, 14));
       JLabel lblStatus = new JLabel(" ");
       lblStatus.setFont(new Font("Segoe UI", Font.BOLD, 13));
       JButton btnCheck = createSecondaryButton("Check Member");
       JButton btnRedeem = createPrimaryButton("Redeem Points");
       // ===== Layout =====
       c.gridx = 0; c.gridy = 0; c.gridwidth = 2;
       card.add(title, c);
       c.gridy++;
       c.gridwidth = 1;
       card.add(new JLabel("Member ID:"), c);
       c.gridx = 1;
       card.add(txtMemberId, c);
       c.gridx = 0; c.gridy++;
       card.add(btnCheck, c);
       c.gridx = 1;
       card.add(lblName, c);
       c.gridx = 0; c.gridy++;
       card.add(lblAvailable, c);
       c.gridx = 1;
       card.add(progressBar, c);
       c.gridx = 0; c.gridy++;
       card.add(new JLabel("Points to Redeem:"), c);
       c.gridx = 1;
       card.add(txtPoints, c);
       c.gridx = 0; c.gridy++;
       c.gridwidth = 2;
       card.add(lblDiscount, c);
       c.gridy++;
       card.add(btnRedeem, c);
       c.gridy++;
       card.add(lblStatus, c);
       gbc.gridx = 0; gbc.gridy = 0;
       add(card, gbc);
       // ===== Actions =====
       btnCheck.addActionListener(e -> {
           try {
               int memberId = Integer.parseInt(txtMemberId.getText());
               var member = memberController.getMemberById(memberId);
               if (member != null) {
                   lblName.setText("Name: " + member.getName());
                   lblAvailable.setText("Available Points: " + member.getPoints());
                   progressBar.setMaximum(200);
                   progressBar.setValue(member.getPoints());
                   progressBar.setString(member.getPoints() + " pts");
                   lblStatus.setText("Member found.");
                   lblStatus.setForeground(new Color(39, 174, 96));
               } else {
                   lblStatus.setText("Member not found!");
                   lblStatus.setForeground(Color.RED);
               }
           } catch (Exception ex) {
               lblStatus.setText("Invalid Member ID");
               lblStatus.setForeground(Color.RED);
           }
       });
       txtPoints.addCaretListener(e -> {
           try {
               int pts = Integer.parseInt(txtPoints.getText());
               double discount = pts * 0.10;
               lblDiscount.setText("Estimated Discount: RM " + discount);
           } catch (Exception ignored) {
               lblDiscount.setText("Estimated Discount: RM 0.00");
           }
       });
       btnRedeem.addActionListener(e -> {
           try {
               int memberId = Integer.parseInt(txtMemberId.getText());
               int points = Integer.parseInt(txtPoints.getText());
               double discount = pointController.redeemPoints(memberId, points);
               if (discount > 0) {
                   lblStatus.setText(" Redeemed successfully! RM " + discount + " applied.");
                   lblStatus.setForeground(new Color(39, 174, 96));
                   memberPanel.refreshTable();
               } else {
                   lblStatus.setText(" Not enough points!");
                   lblStatus.setForeground(Color.RED);
               }
           } catch (Exception ex) {
               lblStatus.setText("Invalid input!");
               lblStatus.setForeground(Color.RED);
           }
       });
   }
   // ===== Button Styles =====
   private JButton createPrimaryButton(String text) {
       JButton btn = new JButton(text);
       btn.setBackground(new Color(52, 152, 219));
       btn.setForeground(Color.WHITE);
       btn.setFocusPainted(false);
       btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
       btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
       return btn;
   }
   private JButton createSecondaryButton(String text) {
       JButton btn = new JButton(text);
       btn.setBackground(new Color(236, 240, 241));
       btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
       return btn;
   }
}
