
import java.awt.Toolkit;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.SwingUtilities;
public class staff3_bType extends javax.swing.JFrame {
         DefaultTableModel dt;
         Connection c;
         
    // Auto-generated fields (omitted for brevity)
    private javax.swing.JButton b_back;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable t_table;
         
    public staff3_bType() {

        initComponents();
        setLocationRelativeTo(null);
         try {
            c=DriverManager.getConnection("jdbc:mysql://localhost:3306/blood_bank", "root", "root");
        } catch (SQLException e) 
        {
            JOptionPane.showMessageDialog(this, "Database connection error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
       
        // Initialize DefaultTableModel here
        dt = new DefaultTableModel();
        dt.addColumn("blood group");
        dt.addColumn("available number"); // Corrected typo in column name
        t_table.setModel(dt); // Set the model immediately
        
        fillt();
        icon();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        b_back = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        t_table = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Blood Bank");
        setResizable(false);

    jPanel1.setLayout(new AbsoluteLayout());

        b_back.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        b_back.setText("back");
        b_back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b_backActionPerformed(evt);
            }
        });
    jPanel1.add(b_back, new AbsoluteConstraints(540, 380, 90, 30));

        jButton2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/if_exit_3226.png"))); // NOI18N
        jButton2.setText("   log out");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
    jPanel1.add(jButton2, new AbsoluteConstraints(40, 380, 120, 30));

        t_table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(t_table);

    jPanel1.add(jScrollPane1, new AbsoluteConstraints(0, 80, 640, 280));

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("blood groups");
    jPanel1.add(jLabel1, new AbsoluteConstraints(20, 30, -1, -1));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/1.jpg"))); // NOI18N
        jLabel2.setText(" ");
    jPanel1.add(jLabel2, new AbsoluteConstraints(0, 0, 650, 430));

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

    private void b_backActionPerformed(java.awt.event.ActionEvent evt) {
         new staff2_main().setVisible(true);
        this.dispose();
    }
    
    void icon(){
        setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("iccon.png")));
    }
    
    void fillt(){
        // Clear previous data before refilling
        dt.setRowCount(0); 
        
        try (PreparedStatement st = c.prepareStatement("SELECT blood_type, available_number FROM blood_type");
             ResultSet rs = st.executeQuery()) {
            
            while(rs.next()) {
                dt.addRow( new Object[] {rs.getString("blood_type"), rs.getString("available_number")});
            } 
            t_table.setModel(dt);
        } catch (SQLException ex) {
            Logger.getLogger(staff3_bType.class.getName()).log(Level.SEVERE, "SQL Error retrieving blood types.", ex);
            JOptionPane.showMessageDialog(this, "Error loading blood inventory: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {
        new f1_main().setVisible(true);
        this.dispose();
    }

    public static void main(String args[]) {
        SwingUtilities.invokeLater(() -> new staff3_bType().setVisible(true));
    }
}