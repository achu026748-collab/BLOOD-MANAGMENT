import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class login1 extends JFrame {
    private Connection c;
    private JTextField b_id;
    private JPasswordField b_pass;
    private JButton btnSignIn, btnBack;
    private JPanel panel;
    private JLabel lblEmail, lblPass, background;

    public String a1, a2;

    public login1() {
        initComponents();
        setLocationRelativeTo(null);

        try {
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/blood_bank", "root", "root");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database connection error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

        setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("iccon.png")));
    }

    private void initComponents() {
        setTitle("Blood Bank");
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(670, 410);

        panel = new JPanel();
        panel.setLayout(null);
        getContentPane().add(panel);

        lblEmail = new JLabel("E-mail");
        lblEmail.setFont(new Font("Trebuchet MS", Font.BOLD, 24));
        lblEmail.setForeground(Color.BLACK);
        lblEmail.setBounds(180, 150, 90, 30);
        panel.add(lblEmail);

        lblPass = new JLabel("Password");
        lblPass.setFont(new Font("Tahoma", Font.BOLD, 24));
        lblPass.setForeground(Color.BLACK);
        lblPass.setBounds(160, 190, 150, 30);
        panel.add(lblPass);

        b_id = new JTextField();
        b_id.setBounds(290, 150, 130, 30);
        panel.add(b_id);

        b_pass = new JPasswordField();
        b_pass.setBounds(290, 190, 130, 30);
        panel.add(b_pass);

        btnSignIn = new JButton("Sign in");
        btnSignIn.setFont(new Font("Tahoma", Font.BOLD, 14));
        btnSignIn.setBounds(500, 360, 120, 30);
        btnSignIn.addActionListener(evt -> signInAction());
        panel.add(btnSignIn);

        btnBack = new JButton("Back");
        btnBack.setFont(new Font("Tahoma", Font.BOLD, 14));
        btnBack.setBounds(30, 360, 100, 30);
        btnBack.addActionListener(evt -> {
            new f3_donor().setVisible(true);
            this.dispose();
        });
        panel.add(btnBack);

    }

    private void signInAction() {
        String email = b_id.getText().trim();
        String pass = String.valueOf(b_pass.getPassword()); 
        a1 = email;
        a2 = pass;

        if (email.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both email and password.", "Incomplete Data", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Use try-with-resources for all SQL resources
        try (PreparedStatement st = c.prepareStatement("SELECT donor_blood_type FROM donor WHERE donor_email=? AND pass=?")) {
            st.setString(1, email);
            st.setString(2, pass);
            
            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    String bg = rs.getString("donor_blood_type");
                    
                    // 2. Update blood inventory (Unconventional logic kept, assuming donor donates a bag on login)
                    int currentCount = 0;
                    try (PreparedStatement checkBlood = c.prepareStatement("SELECT available_number FROM blood_type WHERE blood_type=?")) {
                        checkBlood.setString(1, bg);
                        try (ResultSet rx = checkBlood.executeQuery()) {
                            if (rx.next()) currentCount = rx.getInt("available_number");
                        }
                    }
                    
                    int newCount = currentCount + 1;
                    try (PreparedStatement up = c.prepareStatement("UPDATE blood_type SET available_number=? WHERE blood_type=?")) {
                        up.setInt(1, newCount);
                        up.setString(2, bg);
                        up.executeUpdate();
                    }

                    // 3. Update log table (To track current session donor)
                    try (PreparedStatement log = c.prepareStatement("UPDATE log SET id=?, pas=? WHERE ct=1")) {
                        log.setString(1, a1);
                        log.setString(2, a2);
                        log.executeUpdate();
                    }

                    // Success and navigation
                    this.dispose();
                    new login2().setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to log in. Check your email and password.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (SQLException ex) {
            Logger.getLogger(login1.class.getName()).log(Level.SEVERE, "SQL Error during donor login", ex);
            JOptionPane.showMessageDialog(this, "A database error occurred during login.", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new login1().setVisible(true));
    }
}