
import java.awt.Toolkit;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.SwingUtilities;
import java.awt.Rectangle;

public class staff6_staff extends javax.swing.JFrame {
    
    private Connection c;
    private String value, value2;
    
    // Auto-generated fields (omitted for brevity)
    private javax.swing.JButton add;
    private javax.swing.JButton b_logout;
    private javax.swing.JTextField b_pass;
    private javax.swing.JLabel b_pass1;
    private javax.swing.JTextField b_user;
    private javax.swing.JButton cleare;
    private javax.swing.JButton delete;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable t_table;
    private javax.swing.JButton update;

    public staff6_staff() {
        initComponents();
        setLocationRelativeTo(null);
         try {
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/blood_bank", "root", "root");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database connection error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        fillTable();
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
        delete = new javax.swing.JButton();
        b_user = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        add = new javax.swing.JButton();
        b_pass = new javax.swing.JTextField();
        update = new javax.swing.JButton();
        cleare = new javax.swing.JButton();
        b_pass1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Blood Bank");
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        setResizable(false);

        jPanel1.setToolTipText("");
        jPanel1.setLayout(new AbsoluteLayout());

        b_logout.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        b_logout.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/if_exit_3226.png"))); // NOI18N
        b_logout.setText("  log out");
        b_logout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b_logoutActionPerformed(evt);
            }
        });
        jPanel1.add(b_logout, new AbsoluteConstraints(20, 380, 100, 30));

        jButton2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton2.setText("back");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2, new AbsoluteConstraints(600, 380, 70, 30));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("staff");
        jPanel1.add(jLabel2, new AbsoluteConstraints(30, 10, -1, -1));

        t_table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "Title 1", "Title 2"
            }
        ));
        t_table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                t_tableMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(t_table);

        jPanel1.add(jScrollPane2, new AbsoluteConstraints(30, 60, 350, 220));

        delete.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        delete.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/if_Close_53010.png"))); // NOI18N
        delete.setText("delete");
        delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteActionPerformed(evt);
            }
        });
        jPanel1.add(delete, new AbsoluteConstraints(170, 380, 100, 30));
        jPanel1.add(b_user, new AbsoluteConstraints(550, 110, 130, 40));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel3.setText("user name ");
        jPanel1.add(jLabel3, new AbsoluteConstraints(410, 120, -1, -1));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel4.setText("password");
        jPanel1.add(jLabel4, new AbsoluteConstraints(410, 160, -1, 40));

        add.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        add.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/Add-group-icon.png"))); // NOI18N
        add.setText(" add");
        add.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addActionPerformed(evt);
            }
        });
        jPanel1.add(add, new AbsoluteConstraints(410, 240, 90, 30));
        jPanel1.add(b_pass, new AbsoluteConstraints(550, 170, 130, 40));

        update.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        update.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/Edit-validated-icon.png"))); // NOI18N
        update.setText("update");
        update.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateActionPerformed(evt);
            }
        });
        jPanel1.add(update, new AbsoluteConstraints(320, 380, 100, 30));

        cleare.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        cleare.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/Clear-icon.png"))); // NOI18N
        cleare.setText("rest");
        cleare.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cleareActionPerformed(evt);
            }
        });
        jPanel1.add(cleare, new AbsoluteConstraints(570, 240, 80, -1));

        b_pass1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/11.jpg"))); // NOI18N
        b_pass1.setText("add");
        jPanel1.add(b_pass1, new AbsoluteConstraints(0, 0, 710, 430));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {
       new staff2_main().setVisible(true);
       this.dispose();
    }
    
    void fillTable() {
       DefaultTableModel dt = new DefaultTableModel();
        dt.addColumn("user name");
        dt.addColumn("password");
        
        try (PreparedStatement st = c.prepareStatement("SELECT id, password FROM staff");
             ResultSet rs = st.executeQuery()) {
            
            while(rs.next()) {
                dt.addRow( new Object[] {rs.getString("id"), rs.getString("password")});
            } 
            t_table.setModel(dt);
        } catch (SQLException ex) {
            Logger.getLogger(staff6_staff.class.getName()).log(Level.SEVERE, "SQL Error retrieving staff.", ex);
        }
    }
    
    void add() {
        String username = b_user.getText().trim();
        String password = b_pass.getText().trim();

        if (username.isEmpty() || password.isEmpty()) {
             JOptionPane.showMessageDialog(this, "Username and password cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);
             return;
        }

        try (PreparedStatement st = c.prepareStatement("INSERT INTO staff (id, password) VALUES (?,?)")) {
            st.setString(1, username);
            st.setString(2, password);
            st.executeUpdate(); // Use executeUpdate for INSERT
            JOptionPane.showMessageDialog(this, "Staff added successfully.");
        } catch (SQLException ex) {
            Logger.getLogger(staff6_staff.class.getName()).log(Level.SEVERE, "SQL Error inserting staff.", ex);
            JOptionPane.showMessageDialog(this, "Database Error: Could not add staff. (Perhaps ID already exists?)", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
        fillTable();
    }
    
    void update() {
        String newUsername = b_user.getText().trim();
        String newPassword = b_pass.getText().trim();
        String currentId = value; // ID of the currently selected row

        if (newUsername.isEmpty() || newPassword.isEmpty()) {
             JOptionPane.showMessageDialog(this, "Username and password cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);
             return;
        }

        if (currentId == null || currentId.isEmpty()) {
             JOptionPane.showMessageDialog(this, "Please select a staff member to update.", "Selection Error", JOptionPane.ERROR_MESSAGE);
             return;
        }

        try {
            // Check if the new username already exists for a different user
            if (!currentId.equals(newUsername)) {
                try (PreparedStatement check = c.prepareStatement("SELECT id FROM staff WHERE id=?")) {
                    check.setString(1, newUsername);
                    try (ResultSet rs = check.executeQuery()) {
                        if (rs.next()) {
                            JOptionPane.showMessageDialog(this, "Sorry, this username is already used.", "Update Error", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                    }
                }
            }

            // Perform the update
            try (PreparedStatement st = c.prepareStatement("UPDATE staff SET id=?, password=? WHERE id=?")) {
                st.setString(1, newUsername);
                st.setString(2, newPassword);
                st.setString(3, currentId);
                st.executeUpdate();
                JOptionPane.showMessageDialog(this, "Staff updated successfully.");
                
                // Update tracker variables and clear fields
                value = newUsername; 
                b_user.setText(newUsername);
            }
        } catch (SQLException ex) {
            Logger.getLogger(staff6_staff.class.getName()).log(Level.SEVERE, "SQL Error updating staff.", ex);
            JOptionPane.showMessageDialog(this, "Database Error during update.", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
        fillTable();
    }
    
    public boolean isEmpty() {
        return t_table == null || t_table.getModel() == null || t_table.getModel().getRowCount() <= 0;
    }
    
    void delete() {
        int row = t_table.getSelectedRow();
        
        if (isEmpty()) {
            JOptionPane.showMessageDialog(this, "There is no staff to delete.", "Information", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        if(row < 0) {
            JOptionPane.showMessageDialog(this, "No staff member selected. Select a row to delete.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String idToDelete = t_table.getModel().getValueAt(row, 0).toString();
        
        try (PreparedStatement st = c.prepareStatement("DELETE FROM staff WHERE id=?")) {
             st.setString(1, idToDelete);
             st.executeUpdate();
             JOptionPane.showMessageDialog(this, "Staff deleted successfully.");
        } catch (SQLException ex) {
            Logger.getLogger(staff6_staff.class.getName()).log(Level.SEVERE, "SQL Error deleting staff.", ex);
            JOptionPane.showMessageDialog(this, "Database Error during deletion.", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
        fillTable();
        cleareActionPerformed(null); // Clear input fields
    }
    
    private void b_logoutActionPerformed(java.awt.event.ActionEvent evt) {
        new f1_main().setVisible(true);
        this.dispose();
    }

    private void deleteActionPerformed(java.awt.event.ActionEvent evt) {
       delete();
    }

    private void addActionPerformed(java.awt.event.ActionEvent evt) {
         String username = b_user.getText().trim();
         
         if (username.isEmpty()) {
             JOptionPane.showMessageDialog(this, "Username cannot be empty.", "Input Error", JOptionPane.ERROR_MESSAGE);
             return;
         }
         
         try (PreparedStatement st = c.prepareStatement("SELECT id FROM staff WHERE id=?")) {
             st.setString(1, username);
             try (ResultSet rs = st.executeQuery()) {
                 if(rs.next()) {
                     JOptionPane.showMessageDialog(this, "Sorry, this username is already used.", "Error", JOptionPane.ERROR_MESSAGE);
                 } else {
                     add();
                 }
             }
         } catch (SQLException ex) {
             Logger.getLogger(staff6_staff.class.getName()).log(Level.SEVERE, "SQL check error.", ex);
         }
    }
    
    void icon(){
        setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("iccon.png")));
    }
    
    private void updateActionPerformed(java.awt.event.ActionEvent evt) {
        update();
    }

    private void t_tableMouseClicked(java.awt.event.MouseEvent evt) {
        int row = t_table.getSelectedRow();
        if (row >= 0) {
            value = t_table.getModel().getValueAt(row, 0).toString(); // Store ID
            value2 = t_table.getModel().getValueAt(row, 1).toString(); // Store Password
            b_user.setText(value);
            b_pass.setText(value2);
        }
    }

    private void cleareActionPerformed(java.awt.event.ActionEvent evt) {
        b_user.setText("");
        b_pass.setText("");
        value = null; // Clear tracker variables
        value2 = null;
    }

    public static void main(String args[]) {
        SwingUtilities.invokeLater(() -> new staff6_staff().setVisible(true));
    }
}