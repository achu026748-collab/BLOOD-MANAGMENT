import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Signup extends JFrame {
    private Connection c;

    private JPanel panel;
    private JTextField txtFname, txtLname, txtEmail, txtNumber, txtAddress, txtAge;
    private JPasswordField txtPass1, txtPass2;
    private JComboBox<String> cbBlood;
    private JRadioButton rMale, rFemale;
    private ButtonGroup genderGroup;
    private JRadioButton diseaseYes, diseaseNo;
    private ButtonGroup diseaseGroup;
    private JButton btnSignup, btnBack;
    private JLabel background;

    public Signup() {
        setTitle("Blood Bank - Sign Up");
        setSize(750, 450);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        connectDatabase();
        initComponents();
    }

    private void connectDatabase() {
        try {
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/blood_bank", "root", "root");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "DB Connection Error: " + e.getMessage());
        }
    }

    private void initComponents() {
        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.LIGHT_GRAY);

        // First Name
        JLabel lblFname = new JLabel("First Name:");
        lblFname.setBounds(10, 30, 120, 25);
        panel.add(lblFname);
        txtFname = new JTextField();
        txtFname.setBounds(140, 30, 150, 25);
        panel.add(txtFname);

        // Last Name
        JLabel lblLname = new JLabel("Last Name:");
        lblLname.setBounds(380, 30, 120, 25);
        panel.add(lblLname);
        txtLname = new JTextField();
        txtLname.setBounds(510, 30, 150, 25);
        panel.add(txtLname);

        // Email
        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(10, 70, 120, 25);
        panel.add(lblEmail);
        txtEmail = new JTextField();
        txtEmail.setBounds(140, 70, 150, 25);
        panel.add(txtEmail);

        // Number
        JLabel lblNumber = new JLabel("Phone Number:");
        lblNumber.setBounds(380, 70, 120, 25);
        panel.add(lblNumber);
        txtNumber = new JTextField();
        txtNumber.setBounds(510, 70, 150, 25);
        panel.add(txtNumber);

        // Age
        JLabel lblAge = new JLabel("Age:");
        lblAge.setBounds(10, 110, 120, 25);
        panel.add(lblAge);
        txtAge = new JTextField();
        txtAge.setBounds(140, 110, 150, 25);
        panel.add(txtAge);

        // Address
        JLabel lblAddress = new JLabel("Address:");
        lblAddress.setBounds(380, 110, 120, 25);
        panel.add(lblAddress);
        txtAddress = new JTextField();
        txtAddress.setBounds(510, 110, 150, 25);
        panel.add(txtAddress);

        // Blood Group
        JLabel lblBlood = new JLabel("Blood Group:");
        lblBlood.setBounds(10, 150, 120, 25);
        panel.add(lblBlood);
        cbBlood = new JComboBox<>(new String[]{"A+", "A-", "B+", "B-", "O+", "O-", "AB+", "AB-"});
        cbBlood.setBounds(140, 150, 150, 25);
        panel.add(cbBlood);

        // Gender
        JLabel lblGender = new JLabel("Gender:");
        lblGender.setBounds(380, 150, 120, 25);
        panel.add(lblGender);
        rMale = new JRadioButton("Male");
        rFemale = new JRadioButton("Female");
        genderGroup = new ButtonGroup();
        genderGroup.add(rMale);
        genderGroup.add(rFemale);
        rMale.setSelected(true);
        rMale.setBounds(510, 150, 70, 25);
        rFemale.setBounds(590, 150, 70, 25);
        panel.add(rMale);
        panel.add(rFemale);

        // Password
        JLabel lblPass1 = new JLabel("Password:");
        lblPass1.setBounds(10, 190, 120, 25);
        panel.add(lblPass1);
        txtPass1 = new JPasswordField();
        txtPass1.setBounds(140, 190, 150, 25);
        panel.add(txtPass1);

        JLabel lblPass2 = new JLabel("Confirm Password:");
        lblPass2.setBounds(380, 190, 150, 25);
        panel.add(lblPass2);
        txtPass2 = new JPasswordField();
        txtPass2.setBounds(510, 190, 150, 25);
        panel.add(txtPass2);

        // Contagious diseases
        JLabel lblDisease = new JLabel("Contagious Disease?");
        lblDisease.setBounds(10, 230, 180, 25);
        panel.add(lblDisease);
        diseaseYes = new JRadioButton("Yes");
        diseaseNo = new JRadioButton("No");
        diseaseGroup = new ButtonGroup();
        diseaseGroup.add(diseaseYes);
        diseaseGroup.add(diseaseNo);
        diseaseNo.setSelected(true);
        diseaseYes.setBounds(200, 230, 70, 25);
        diseaseNo.setBounds(280, 230, 70, 25);
        panel.add(diseaseYes);
        panel.add(diseaseNo);

        // Buttons
        btnSignup = new JButton("Sign Up");
        btnSignup.setBounds(580, 350, 120, 30);
        btnSignup.addActionListener(e -> signupAction());
        panel.add(btnSignup);

        btnBack = new JButton("Back");
        btnBack.setBounds(10, 350, 120, 30);
        btnBack.addActionListener(e -> {
            new F3Donor().setVisible(true);
            dispose();
        });
        panel.add(btnBack);

        // Background (optional)
        java.net.URL bgUrl = getClass().getResource("/img/11.jpg");
        background = new JLabel();
        if (bgUrl != null) {
            background.setIcon(new ImageIcon(bgUrl));
        } else {
            background.setOpaque(true);
            background.setBackground(Color.RED);
        }
        background.setBounds(0, 0, 750, 450);
        panel.add(background);
        panel.setComponentZOrder(background, panel.getComponentCount() - 1);

        getContentPane().add(panel);
    }

    private void signupAction() {
        String fname = txtFname.getText().trim();
        String lname = txtLname.getText().trim();
        String email = txtEmail.getText().trim();
        String number = txtNumber.getText().trim();
        String ageStr = txtAge.getText().trim();
        String address = txtAddress.getText().trim();
        String blood = cbBlood.getSelectedItem().toString();
        String gender = rMale.isSelected() ? "Male" : "Female";
        String pass1 = String.valueOf(txtPass1.getPassword());
        String pass2 = String.valueOf(txtPass2.getPassword());
        boolean hasDisease = diseaseYes.isSelected();

        if(fname.isEmpty() || lname.isEmpty() || email.isEmpty() || number.isEmpty() || ageStr.isEmpty() || address.isEmpty() || pass1.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.");
            return;
        }

        if(!pass1.equals(pass2)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match!");
            return;
        }

        if(hasDisease) {
            JOptionPane.showMessageDialog(this, "Cannot donate with contagious disease.");
            return;
        }

        try {
            int age = Integer.parseInt(ageStr);
            PreparedStatement st = c.prepareStatement(
                "INSERT INTO donor(donor_first_name, donor_last_name, donor_blood_type, donor_number, donor_email, donor_address, donor_age, donor_gender, pass) VALUES(?,?,?,?,?,?,?,?,?)"
            );
            st.setString(1, fname);
            st.setString(2, lname);
            st.setString(3, blood);
            st.setString(4, number);
            st.setString(5, email);
            st.setString(6, address);
            st.setInt(7, age);
            st.setString(8, gender);
            st.setString(9, pass1);
            st.executeUpdate();

            JOptionPane.showMessageDialog(this, "Sign-up successful!");
            new F6Specia().setVisible(true);
            dispose();

        } catch (SQLException ex) {
            Logger.getLogger(Signup.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
        } catch(NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Age must be a number.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Signup().setVisible(true));
    }
}
