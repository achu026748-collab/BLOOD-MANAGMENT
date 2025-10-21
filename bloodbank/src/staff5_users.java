
import java.awt.Toolkit;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class staff5_users extends javax.swing.JFrame {
    
    private Connection c;
    private String gts="d", value="", value2; // gts: "d" for donors, "r" for recipients
    
    // Auto-generated fields (omitted for brevity)
    private javax.swing.JButton b_delete;
    private javax.swing.JButton b_fill_don;
    private javax.swing.JButton b_fill_rec;
    private javax.swing.JButton b_logout;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable t_table;
    
    public staff5_users() {
        initComponents();
        setLocationRelativeTo(null);
         try {
            c=DriverManager.getConnection("jdbc:mysql://localhost:3306/blood_bank", "root", "root");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database connection error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
         fill_donor();
        icon();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        b_logout = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        t_table = new javax.swing.JTable();
        b_fill_don = new javax.swing.JButton();
        b_fill_rec = new javax.swing.JButton();
        b_delete = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Blood Bank");
        setResizable(false);

        jPanel1.setToolTipText("");
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        b_logout.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        b_logout.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/if_exit_3226.png"))); // NOI18N
        b_logout.setText("  log out");
        b_logout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b_logoutActionPerformed(evt);
            }
        });
        jPanel1.add(b_logout, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 370, 110, 30));

        jButton2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton2.setText("back");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 370, 90, 30));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("users");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 0, 90, 40));

        t_table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4", "Title 5", "Title 6"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        t_table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                t_tableMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(t_table);
        if (t_table.getColumnModel().getColumnCount() > 0) {
            // Removed redundant column width settings
        }

        jPanel1.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 80, 710, 280));

        b_fill_don.setText("Donors");
        b_fill_don.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b_fill_donActionPerformed(evt);
            }
        });
        jPanel1.add(b_fill_don, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 40, 90, 30));

        b_fill_rec.setText("recipients ");
        b_fill_rec.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b_fill_recActionPerformed(evt);
            }
        });
        jPanel1.add(b_fill_rec, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 40, 90, 30));

        b_delete.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/if_Close_53010.png"))); // NOI18N
        b_delete.setText("delete");
        b_delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b_deleteActionPerformed(evt);
            }
        });
        jPanel1.add(b_delete, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 40, 90, 30));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/11.jpg"))); // NOI18N
        jLabel1.setText("Donors");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 710, 410));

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

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {
       new staff2_main().setVisible(true);
       this.dispose();
    }
    
    void icon(){
        setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("iccon.png")));
    }
    
    void fill_donor() { 
        DefaultTableModel dt = new DefaultTableModel();
        dt.addColumn("First Name");
        dt.addColumn("Last Name");
        dt.addColumn("Blood Group");
        dt.addColumn("Number");
        dt.addColumn("Email");
        dt.addColumn("Address"); 
        dt.addColumn("Age");
        dt.addColumn("Gender");
        
        try (PreparedStatement st = c.prepareStatement(
                "SELECT donor_first_name, donor_last_name, donor_blood_type, donor_number, donor_email, donor_address, donor_age, donor_gender FROM donor");
             ResultSet rs = st.executeQuery()) {
            
            while(rs.next()) {
                dt.addRow( new Object[] {
                    rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8)
                });
            } 
            t_table.setModel(dt);
        } catch (SQLException ex) {
            Logger.getLogger(staff5_users.class.getName()).log(Level.SEVERE, "SQL Error retrieving donors.", ex);
        }
    }
    
    private void b_logoutActionPerformed(java.awt.event.ActionEvent evt) {
        new f1_main().setVisible(true);
        this.dispose();
    }

    void fillreci(){
        DefaultTableModel dt = new DefaultTableModel();
        dt.addColumn("First Name");
        dt.addColumn("Last Name"); // Corrected typo from llast name
        dt.addColumn("Phone");
        dt.addColumn("Blood Group");
        dt.addColumn("Bags");
        
        try (PreparedStatement st = c.prepareStatement(
                "SELECT recieptence_first_name, recieptence_last_name, recieptence_number, blood_type2, blood_bags FROM recieptence");
             ResultSet rs = st.executeQuery()) {
            
            while(rs.next()) {
                dt.addRow( new Object[] {rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5)});
            } 
            t_table.setModel(dt);
        } catch (SQLException ex) {
            Logger.getLogger(staff5_users.class.getName()).log(Level.SEVERE, "SQL Error retrieving recipients.", ex);
        }
    }
    
    private void b_fill_recActionPerformed(java.awt.event.ActionEvent evt) {
     fillreci();
     gts="r";
    }

    private void b_fill_donActionPerformed(java.awt.event.ActionEvent evt) {
     fill_donor();
     gts="d";
    }
    
    public  boolean isEmpty( ) {
        return t_table != null && t_table.getModel() != null && t_table.getModel().getRowCount() <= 0;
    }
    
    void delete(){
        int row = t_table.getSelectedRow();
        
        if (isEmpty()) {
            JOptionPane.showMessageDialog(this, "There are no records to delete.", "Information", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        if(row < 0) {
            JOptionPane.showMessageDialog(this, "No user selected. Select a row to delete.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            if (gts.equals("d")) {
                // Deleting Donor by First Name (Column 0) and Email (Column 4)
                value = t_table.getModel().getValueAt(row, 0).toString(); 
                value2 = t_table.getModel().getValueAt(row, 4).toString(); 
                
                try (PreparedStatement st = c.prepareStatement("DELETE FROM donor WHERE donor_first_name=? AND donor_email=?")) {
                    st.setString(1, value);
                    st.setString(2, value2);
                    st.executeUpdate();
                }
                fill_donor();
            } else if (gts.equals("r")) {
                // Deleting Recipient by First Name (Column 0) and Bags (Column 4)
                value = t_table.getModel().getValueAt(row, 0).toString();
                value2 = t_table.getModel().getValueAt(row, 4).toString();
                
                try (PreparedStatement st = c.prepareStatement("DELETE FROM recieptence WHERE recieptence_first_name=? AND blood_bags=?")) {
                    st.setString(1, value);
                    st.setString(2, value2);
                    st.executeUpdate();
                }
                fillreci();
            }
            JOptionPane.showMessageDialog(this, "Record deleted successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);

        } catch (SQLException ex) {
            Logger.getLogger(staff5_users.class.getName()).log(Level.SEVERE, "SQL Error during deletion.", ex);
            JOptionPane.showMessageDialog(this, "A database error occurred during deletion: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void b_deleteActionPerformed(java.awt.event.ActionEvent evt) {
       delete();
    }

    private void t_tableMouseClicked(java.awt.event.MouseEvent evt) {
      int row = t_table.getSelectedRow();
      // Only set values if a row is actually selected (row >= 0)
      if (row >= 0) {
          value = t_table.getModel().getValueAt(row, 0).toString();
          // Store the unique identifier (Email for Donor, Bags for Recipient)
          value2 = t_table.getModel().getValueAt(row, gts.equals("d") ? 4 : 4).toString(); 
      }
    }

    public static void main(String args[]) {
        SwingUtilities.invokeLater(() -> new staff5_users().setVisible(true));
    }
}