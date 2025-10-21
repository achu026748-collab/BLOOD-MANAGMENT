import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class f3_donor extends JFrame {

    private JPanel jPanel1;
    private JButton jButton1, jButton2, jButton3;
    private JLabel jLabel1;

    public f3_donor() {
        initComponents();
        setLocationRelativeTo(null);
        setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("iccon.png")));
    }

    private void initComponents() {
        setTitle("Blood Bank");
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(650, 410);

        jPanel1 = new JPanel();
        jPanel1.setLayout(null);
        getContentPane().add(jPanel1);

        jButton1 = new JButton("  Log in", new ImageIcon(getClass().getResource("/imgs/if_login_173049.png")));
        jButton1.setFont(new Font("Tahoma", Font.BOLD, 24));
        jButton1.setBackground(Color.WHITE);
        jButton1.setBounds(220, 140, 180, 40);
        jButton1.addActionListener(this::jButton1ActionPerformed);
        jPanel1.add(jButton1);

        jButton2 = new JButton("   Sign up", new ImageIcon(getClass().getResource("/imgs/Add-group-icon.png")));
        jButton2.setFont(new Font("Tahoma", Font.BOLD, 24));
        jButton2.setBackground(Color.WHITE);
        jButton2.setBounds(220, 200, 180, 40);
        jButton2.addActionListener(this::jButton2ActionPerformed);
        jPanel1.add(jButton2);

        jButton3 = new JButton("Back");
        jButton3.setFont(new Font("Tahoma", Font.BOLD, 18));
        jButton3.setBounds(490, 330, 120, 40);
        jButton3.addActionListener(this::jButton3ActionPerformed);
        jPanel1.add(jButton3);

        
    }

    private void jButton1ActionPerformed(ActionEvent evt) {
        new login1().setVisible(true);
        this.dispose();
    }

    private void jButton2ActionPerformed(ActionEvent evt) {
        new signup().setVisible(true);
        this.dispose();
    }

    private void jButton3ActionPerformed(ActionEvent evt) {
        new f2_select().setVisible(true);
        this.dispose();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new f3_donor().setVisible(true));
    }
}