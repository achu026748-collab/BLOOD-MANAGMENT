import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException; 
import javax.swing.JOptionPane;

public class f6_specia extends JFrame {

    private JPanel jPanel1, jPanel2;
    private JLabel jLabel1, jLabel2, jLabel3;
    private JButton b_home;

    public f6_specia() {
        initComponents();
        setLocationRelativeTo(null);
        try {
            Connection c = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/blood_bank", "root", "root");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database connection error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("iccon.png")));
    }

    private void initComponents() {
        setTitle("Blood Bank");
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(600, 400);

        jPanel1 = new JPanel();
        jPanel1.setLayout(null);
        getContentPane().add(jPanel1);

        jPanel2 = new JPanel();
        jPanel2.setLayout(null);
        // Improved background color for better visibility
        jPanel2.setBackground(new Color(255, 100, 100, 180)); 
        jPanel2.setBounds(20, 120, 560, 160);
        jPanel1.add(jPanel2);

        jLabel2 = new JLabel("Please wait for specialist");
        jLabel2.setFont(new Font("Tahoma", Font.BOLD, 36));
        jLabel2.setBounds(0, 10, 560, 66);
        jPanel2.add(jLabel2);

        jLabel1 = new JLabel("to complete the blood donation....");
        jLabel1.setFont(new Font("Tahoma", Font.BOLD, 24));
        jLabel1.setBounds(0, 80, 560, 59);
        jPanel2.add(jLabel1);

        b_home = new JButton("Home page");
        b_home.setFont(new Font("Tahoma", Font.BOLD, 18));
        b_home.setBounds(390, 330, 180, 40);
        b_home.addActionListener(evt -> {
            new f1_main().setVisible(true);
            this.dispose();
        });
        jPanel1.add(b_home);

        jLabel3 = new JLabel(new ImageIcon(getClass().getResource("/img/1.jpg")));
        jLabel3.setBounds(0, 0, 600, 400);
        jPanel1.add(jLabel3);

        jPanel1.setComponentZOrder(jLabel3, jPanel1.getComponentCount() - 1);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new f6_specia().setVisible(true));
    }
}