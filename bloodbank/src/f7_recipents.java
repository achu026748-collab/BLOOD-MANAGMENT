import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class f7_recipents extends JFrame {

    private Connection c;
    private JPanel jPanel1;
    private JLabel jLabel1, jLabel2, jLabel3, jLabel4, jLabel5, l_numbag;
    private JTextField b_first, b_last, b_number, b_numbag;
    private JComboBox<String> ch_gblood;
    private JButton jButton1, jButton2;

    public f7_recipents() {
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
        setSize(650, 450);

        jPanel1 = new JPanel();
        jPanel1.setLayout(null);
        getContentPane().add(jPanel1);

        jLabel1 = new JLabel("Select your blood group");
        jLabel1.setFont(new Font("Tahoma", Font.BOLD, 24));
        jLabel1.setForeground(Color.BLACK); // Added foreground color
        jLabel1.setBounds(20, 250, 350, 30);
        jPanel1.add(jLabel1);

        jLabel2 = new JLabel("Phone number");
        jLabel2.setFont(new Font("Tahoma", Font.BOLD, 24));
        jLabel2.setForeground(Color.BLACK);
        jLabel2.setBounds(20, 160, 250, 30);
        jPanel1.add(jLabel2);

        jLabel4 = new JLabel("Last name");
        jLabel4.setFont(new Font("Tahoma", Font.BOLD, 24));
        jLabel4.setForeground(Color.BLACK);
        jLabel4.setBounds(20, 100, 200, 30);
        jPanel1.add(jLabel4);

        jLabel5 = new JLabel("First name");
        jLabel5.setFont(new Font("Tahoma", Font.BOLD, 24));
        jLabel5.setForeground(Color.BLACK);
        jLabel5.setBounds(20, 40, 200, 30);
        jPanel1.add(jLabel5);

        l_numbag = new JLabel("Bags number");
        l_numbag.setFont(new Font("Tahoma", Font.BOLD, 24));
        l_numbag.setForeground(Color.BLACK); // Added foreground color
        l_numbag.setBounds(20, 310, 280, 30);
        jPanel1.add(l_numbag);

        b_first = new JTextField();
        b_first.setBounds(400, 40, 130, 30);
        jPanel1.add(b_first);

        b_last = new JTextField();
        b_last.setBounds(400, 100, 130, 30);
        jPanel1.add(b_last);

        b_number = new JTextField();
        b_number.setBounds(400, 160, 130, 30);
        jPanel1.add(b_number);

        b_numbag = new JTextField();
        b_numbag.setBounds(400, 320, 130, 30);
        jPanel1.add(b_numbag);

        ch_gblood = new JComboBox<>(new String[]{"A+", "A-", "B+", "B-", "O+", "O-", "AB+", "AB-"});
        ch_gblood.setFont(new Font("Tahoma", Font.BOLD, 14));
        ch_gblood.setBounds(400, 240, 130, 30);
        jPanel1.add(ch_gblood);

        jButton1 = new JButton("continue");
        jButton1.setFont(new Font("Tahoma", Font.BOLD, 14));
        jButton1.setBounds(540, 400, 100, 30);
        jButton1.addActionListener(evt -> continueAction());
        jPanel1.add(jButton1);

        jButton2 = new JButton("back");
        jButton2.setFont(new Font("Tahoma", Font.BOLD, 14));
        jButton2.setBounds(20, 400, 110, 30);
        jButton2.addActionListener(evt -> {
            new f2_select().setVisible(true);
            this.dispose();
        });
        jPanel1.add(jButton2);

    }

    private void continueAction() {
        // Input Validation
        if (b_first.getText().trim().isEmpty() || b_last.getText().trim().isEmpty() ||
            b_number.getText().trim().isEmpty() || b_numbag.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields", "Input Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String b = ch_gblood.getSelectedItem().toString();
        int requestedBags;
        try {
            requestedBags = Integer.parseInt(b_numbag.getText().trim());
            if (requestedBags <= 0) {
                 JOptionPane.showMessageDialog(this, "Number of bags must be greater than zero", "Input Error", JOptionPane.ERROR_MESSAGE);
                 return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Number of bags must be numeric", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try (PreparedStatement check = c.prepareStatement("SELECT available_number FROM blood_type WHERE blood_type=?")) {
            check.setString(1, b);
            
            try (ResultSet rr = check.executeQuery()) {
                if (rr.next()) {
                    int available = rr.getInt("available_number");
                    
                    if (available >= requestedBags) {
                        // 1. Insert recipient record
                        try (PreparedStatement insertSt = c.prepareStatement(
                                "INSERT INTO recieptence(recieptence_first_name, recieptence_last_name, recieptence_number, blood_type2, blood_bags) VALUES (?,?,?,?,?)")) {
                            insertSt.setString(1, b_first.getText().trim());
                            insertSt.setString(2, b_last.getText().trim());
                            insertSt.setString(3, b_number.getText().trim());
                            insertSt.setString(4, b);
                            insertSt.setInt(5, requestedBags);
                            insertSt.executeUpdate();
                        }
                        
                        // 2. Update blood inventory
                        int newAvailable = available - requestedBags;
                        try (PreparedStatement updateSt = c.prepareStatement("UPDATE blood_type SET available_number=? WHERE blood_type=?")) {
                            updateSt.setInt(1, newAvailable);
                            updateSt.setString(2, b);
                            updateSt.executeUpdate();
                        }
                        
                        JOptionPane.showMessageDialog(this, "Process complete", "Success", JOptionPane.INFORMATION_MESSAGE);
                        new f1_main().setVisible(true);
                        this.dispose();
                    } else {
                        JOptionPane.showMessageDialog(this, "Sorry, only " + available + " bags of " + b + " are available.", "Unavailable Amount", JOptionPane.WARNING_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Blood type " + b + " not found in inventory.", "Database Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (SQLException ex) {
            Logger.getLogger(f7_recipents.class.getName()).log(Level.SEVERE, "SQL Error during recipient request", ex);
            JOptionPane.showMessageDialog(this, "A database error occurred during the request.", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new f7_recipents().setVisible(true));
    }
}