import java.awt.Toolkit;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField; // Explicitly imported
import javax.swing.SwingUtilities;

public class staff1_log extends javax.swing.JFrame {
    Connection c;
    
    // Auto-generated fields (omitted for brevity)
    private javax.swing.JButton b_back;
    private javax.swing.JTextField b_id;
    private javax.swing.JPasswordField b_pass;
    private javax.swing.JButton b_sign;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel2;

    public staff1_log() {
        initComponents();
        setLocationRelativeTo(null);
         try {
             c=DriverManager.getConnection("jdbc:mysql://localhost:3306/blood_bank", "root", "root");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database connection error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
         icon();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        b_back = new javax.swing.JButton();
        b_id = new javax.swing.JTextField();
        b_pass = new javax.swing.JPasswordField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        b_sign = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Blood Bank"); // Corrected typo in Title
        setResizable(false);

    jPanel2.setLayout(new AbsoluteLayout());

        b_back.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        b_back.setText("back");
        b_back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b_backActionPerformed(evt);
            }
        });
    jPanel2.add(b_back, new AbsoluteConstraints(40, 360, 90, 40));

        b_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b_idActionPerformed(evt);
            }
        });
    jPanel2.add(b_id, new AbsoluteConstraints(290, 150, 130, 30));
    jPanel2.add(b_pass, new AbsoluteConstraints(290, 190, 130, 30));

        jLabel2.setBackground(new java.awt.Color(255, 51, 153));
        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("username ");
    jPanel2.add(jLabel2, new AbsoluteConstraints(120, 140, 130, 40));

        jLabel3.setBackground(new java.awt.Color(255, 255, 255));
        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("password");
    jPanel2.add(jLabel3, new AbsoluteConstraints(120, 190, -1, -1));

        b_sign.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        b_sign.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/if_login_173049.png"))); // NOI18N
        b_sign.setText("  sign in");
        b_sign.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b_signActionPerformed(evt);
            }
        });
    jPanel2.add(b_sign, new AbsoluteConstraints(560, 360, 120, 40));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/11.jpg"))); // NOI18N
        jLabel1.setMaximumSize(new java.awt.Dimension(1900, 1900));
    jPanel2.add(jLabel1, new AbsoluteConstraints(0, 0, 710, 420));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>

    private void b_backActionPerformed(java.awt.event.ActionEvent evt) {
        new f2_select().setVisible(true);
        this.dispose();
    }

    private void b_idActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
    }

    private void b_signActionPerformed(java.awt.event.ActionEvent evt) {
     String idd = b_id.getText().trim();
     String pass = String.valueOf(b_pass.getPassword()); // Secure password retrieval
     
     if(idd.isEmpty() || pass.isEmpty()){
         JOptionPane.showMessageDialog(this, "Please enter username and password.", "Error", JOptionPane.ERROR_MESSAGE);
         return;
     }

     try (PreparedStatement st = c.prepareStatement("SELECT * FROM staff WHERE id=? AND password=?")) {       
            st.setString(1, idd);
            st.setString(2, pass);
            
            try(ResultSet rs = st.executeQuery()) {
                if(rs.next()) {
                    this.dispose();
                    new staff2_main().setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to log in. Check your ID and password and try again.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (SQLException ex) {
            Logger.getLogger(staff1_log.class.getName()).log(Level.SEVERE, "SQL Error during staff login.", ex);
            JOptionPane.showMessageDialog(this, "A database error occurred during login.", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    void icon(){
        setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("iccon.png")));
    }

    public static void main(String args[]) {
        SwingUtilities.invokeLater(() -> new staff1_log().setVisible(true));
    }
}