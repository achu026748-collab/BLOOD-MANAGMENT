import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class f2_select extends JFrame {

    private JPanel jPanel1;
    private JButton b_donor, b_rec, b_staff1, jButton1;
    private JLabel jLabel1;

    public f2_select() {
        initComponents();
        setLocationRelativeTo(null);
        try {
            setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("iccon.png")));
        } catch (Exception e) {
            System.err.println("Icon file 'iccon.png' not found or could not be loaded.");
        }
    }

    private void initComponents() {
        setTitle("Blood Bank");
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(650, 450); 

        jPanel1 = new JPanel();
        jPanel1.setLayout(null);
        getContentPane().add(jPanel1);

        b_donor = new JButton("Donor");
        b_donor.setFont(new Font("Tahoma", Font.BOLD, 24));
        b_donor.setBackground(Color.WHITE);
        b_donor.setBounds(220, 150, 210, 40);
        b_donor.addActionListener(this::b_donorActionPerformed);
        jPanel1.add(b_donor);

        b_rec = new JButton("Recipient");
        b_rec.setFont(new Font("Tahoma", Font.BOLD, 24));
        b_rec.setBackground(Color.WHITE);
        b_rec.setBounds(220, 220, 210, 40);
        b_rec.addActionListener(this::b_recActionPerformed);
        jPanel1.add(b_rec);

        b_staff1 = new JButton("Back");
        b_staff1.setFont(new Font("Tahoma", Font.BOLD, 24));
        b_staff1.setBackground(Color.WHITE);
        b_staff1.setBounds(30, 360, 110, 40); 
        b_staff1.addActionListener(this::b_staff1ActionPerformed);
        jPanel1.add(b_staff1);

        jButton1 = new JButton("Staff");
        jButton1.setFont(new Font("Segoe UI", Font.BOLD, 24));
        jButton1.setBackground(Color.WHITE);
        jButton1.setBounds(500, 360, 120, 40); 
        jButton1.addActionListener(this::jButton1ActionPerformed);
        jPanel1.add(jButton1);
        
       
    }

    private void b_donorActionPerformed(ActionEvent evt) {
        new f3_donor().setVisible(true);
        this.dispose();
    }

    private void b_recActionPerformed(ActionEvent evt) {
        new f7_recipents().setVisible(true);
        this.dispose();
    }

    private void b_staff1ActionPerformed(ActionEvent evt) {
        new f1_main().setVisible(true);
        this.dispose();
    }

    private void jButton1ActionPerformed(ActionEvent evt) {
        new staff1_log().setVisible(true);
        this.dispose();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new f2_select().setVisible(true));
    }
}