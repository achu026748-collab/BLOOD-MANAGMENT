import java.awt.Toolkit;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.JFrame; // Use standard JFrame import
import javax.swing.SwingUtilities;
 
public class staff2_main extends JFrame {

    // Auto-generated fields (omitted for brevity)
    private javax.swing.JButton b_donors;
    private javax.swing.JButton b_genral;
    private javax.swing.JLabel background;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton4;
    private javax.swing.JPanel jPanel1;

    public staff2_main() {
        initComponents();
        setLocationRelativeTo(null);
     try {
            // Check connection status without storing the connection object
            // This is primarily a status check, the individual staff screens handle their own connections
            Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/blood_bank", "root", "root");
            c.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database connection error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    icon();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        b_genral = new javax.swing.JButton();
        b_donors = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        background = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Blood Bank");
        setResizable(false);

    jPanel1.setLayout(new AbsoluteLayout());

        b_genral.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        b_genral.setText("blood groups");
        b_genral.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b_genralActionPerformed(evt);
            }
        });
    jPanel1.add(b_genral, new AbsoluteConstraints(270, 130, 140, 40));

        b_donors.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        b_donors.setText("users");
        b_donors.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b_donorsActionPerformed(evt);
            }
        });
    jPanel1.add(b_donors, new AbsoluteConstraints(270, 190, 140, 40));

        jButton4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/if_exit_3226.png"))); // NOI18N
        jButton4.setText("   log out");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
    jPanel1.add(jButton4, new AbsoluteConstraints(550, 360, 120, 40));

        jButton1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton1.setText("staff");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
    jPanel1.add(jButton1, new AbsoluteConstraints(270, 250, 140, 40));

        jButton2.setText("creator");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
    jPanel1.add(jButton2, new AbsoluteConstraints(30, 370, 90, 30));


        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>

    private void b_genralActionPerformed(java.awt.event.ActionEvent evt) {
        new staff3_bType().setVisible(true);
        this.dispose();
    }
    
    void icon(){
        setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("iccon.png")));
    }
    
    private void b_donorsActionPerformed(java.awt.event.ActionEvent evt) {
        new staff5_users().setVisible(true);
        this.dispose();
    }

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {
       new f1_main().setVisible(true);
      this.dispose();
    }

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
         new staff6_staff().setVisible(true);
        this.dispose();
    }

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {
      new staff7_creator().setVisible(true);
        this.dispose();
    }

    public static void main(String args[]) {
        SwingUtilities.invokeLater(() -> new staff2_main().setVisible(true));
    }
}