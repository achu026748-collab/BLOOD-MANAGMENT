import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class login3 extends JFrame {
    private Connection c;
    private JTextField b_num, b_age, b_email, b_add;
    private JPasswordField pass_new, pass_confirm;
    private JButton b_back, b_continue;
    private JLabel background;

    public login3() {
        initComponents();
        setLocationRelativeTo(null);
        try {
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/blood_bank", "root", "root");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database connection error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        fillFields();
        setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("iccon.png")));
    }

    private void initComponents() {
        setTitle("Blood Bank");
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(650, 430);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        getContentPane().add(panel);

        JLabel lblTitle = new JLabel("Update your current data");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setBounds(10, 20, 300, 30);
        panel.add(lblTitle);

        JLabel lblNum = new JLabel("Number");
        lblNum.setForeground(Color.WHITE);
        lblNum.setFont(new Font("Tahoma", Font.BOLD, 18));
        lblNum.setBounds(40, 60, 120, 30);
        panel.add(lblNum);

        JLabel lblAge = new JLabel("Age");
        lblAge.setForeground(Color.WHITE);
        lblAge.setFont(new Font("Tahoma", Font.BOLD, 18));
        lblAge.setBounds(40, 120, 120, 30);
        panel.add(lblAge);

        JLabel lblEmail = new JLabel("Email");
        lblEmail.setForeground(Color.WHITE);
        lblEmail.setFont(new Font("Tahoma", Font.BOLD, 18));
        lblEmail.setBounds(40, 170, 120, 30);
        panel.add(lblEmail);

        JLabel lblAddress = new JLabel("Address");
        lblAddress.setForeground(Color.WHITE);
        lblAddress.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 18));
        lblAddress.setBounds(40, 220, 120, 30);
        panel.add(lblAddress);

        JLabel lblNewPass = new JLabel("New Password");
        lblNewPass.setForeground(Color.WHITE);
        lblNewPass.setFont(new Font("Tahoma", Font.BOLD, 18));
        lblNewPass.setBounds(40, 280, 180, 30);
        panel.add(lblNewPass);

        JLabel lblConfirm = new JLabel("Confirm Password");
        lblConfirm.setForeground(Color.WHITE);
        lblConfirm.setFont(new Font("Tahoma", Font.BOLD, 18));
        lblConfirm.setBounds(40, 330, 180, 30);
        panel.add(lblConfirm);

        b_num = new JTextField();
        b_num.setBounds(250, 60, 110, 30);
        panel.add(b_num);

        b_age = new JTextField();
        b_age.setBounds(250, 110, 110, 30);
        panel.add(b_age);

        b_email = new JTextField();
        b_email.setBounds(250, 160, 110, 30);
        panel.add(b_email);

        b_add = new JTextField();
        b_add.setBounds(250, 220, 110, 30);
        panel.add(b_add);

        pass_new = new JPasswordField();
        pass_new.setBounds(250, 270, 110, 30);
        panel.add(pass_new);

        pass_confirm = new JPasswordField();
        pass_confirm.setBounds(250, 322, 110, 30);
        panel.add(pass_confirm);

        b_back = new JButton("Back");
        b_back.setBounds(30, 390, 90, 30);
        b_back.addActionListener(e -> {
            new login2().setVisible(true);
            this.dispose();
        });
        panel.add(b_back);

        b_continue = new JButton("Continue");
        b_continue.setBounds(540, 390, 100, 30);
        b_continue.addActionListener(e -> updateData());
        panel.add(b_continue);


    }

    private void fillFields() {
        String currentEmail = "", currentPass = "";
        try (PreparedStatement logSt = c.prepareStatement("SELECT id, pas FROM log WHERE ct=1");
             ResultSet rx = logSt.executeQuery()) {
            if (rx.next()) {
                currentEmail = rx.getString("id");
                currentPass = rx.getString("pas");
            }
        } catch (SQLException ex) {
            Logger.getLogger(login3.class.getName()).log(Level.SEVERE, "SQL Error fetching login info", ex);
            return;
        }

        if (currentEmail.isEmpty()) return;

        try (PreparedStatement st = c.prepareStatement("SELECT * FROM donor WHERE donor_email=? AND pass=?")) {
            st.setString(1, currentEmail);
            st.setString(2, currentPass);
            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    b_num.setText(rs.getString("donor_number"));
                    b_age.setText(rs.getString("donor_age"));
                    b_email.setText(rs.getString("donor_email"));
                    b_add.setText(rs.getString("donor_address"));
                    
                    // Populate password fields with current password
                    String pass = rs.getString("pass");
                    pass_new.setText(pass);
                    pass_confirm.setText(pass);
                }
            }
        } catch (SQLException ex) {
            Logger.getLogger(login3.class.getName()).log(Level.SEVERE, "SQL Error fetching donor data", ex);
        }
    }

    private void updateData() {
        String currentEmail = "", currentPass = "";
        
        // 1. Get current logged in user from log table
        try (PreparedStatement logSt = c.prepareStatement("SELECT id, pas FROM log WHERE ct=1");
             ResultSet rx = logSt.executeQuery()) {
            if (rx.next()) {
                currentEmail = rx.getString("id");
                currentPass = rx.getString("pas");
            }
        } catch (SQLException ex) {
            Logger.getLogger(login3.class.getName()).log(Level.SEVERE, "SQL Error fetching current login", ex);
            return;
        }

        // 2. Password check
        String newPass = String.valueOf(pass_new.getPassword());
        String confirmPass = String.valueOf(pass_confirm.getPassword());
        
        if (newPass.isEmpty() || !newPass.equals(confirmPass)) {
            JOptionPane.showMessageDialog(this, "New and confirmed password must be identical and not empty.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 3. Input validation and parsing
        String adr = b_add.getText(), em = b_email.getText(), nu = b_num.getText();
        int ag;
        try {
            ag = Integer.parseInt(b_age.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Age must be a valid number.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 4. Update donor record
        try (PreparedStatement up = c.prepareStatement(
                "UPDATE donor SET donor_email=?, donor_address=?, donor_age=?, donor_number=?, pass=? " +
                "WHERE donor_email=? AND pass=?")) {
            
            up.setString(1, em);
            up.setString(2, adr);
            up.setInt(3, ag);
            up.setString(4, nu);
            up.setString(5, newPass);
            up.setString(6, currentEmail);
            up.setString(7, currentPass);

            up.executeUpdate();
            
            JOptionPane.showMessageDialog(this, "Data updated successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
            
            // Navigate to next screen
            new f6_specia().setVisible(true);
            this.dispose();

        } catch (SQLException ex) {
            Logger.getLogger(login3.class.getName()).log(Level.SEVERE, "SQL Error updating donor data", ex);
            JOptionPane.showMessageDialog(this, "Database Error: Could not update data.", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new login3().setVisible(true));
    }
}