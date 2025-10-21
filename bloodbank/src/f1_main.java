import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class f1_main extends JFrame {

    private JLabel jLabel1, jLabel4, background;
    private JButton jButton1;

    public f1_main() {
        initComponents();
        setLocationRelativeTo(null);
        setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("iccon.png")));
    }

    private void initComponents() {
        setTitle("Blood Bank");
        setResizable(false); 
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(640, 410);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        getContentPane().add(panel);

        // Labels
        jLabel1 = new JLabel("Welcome to");
        jLabel1.setFont(new Font("Tahoma", Font.BOLD, 36));
        jLabel1.setForeground(Color.BLACK); 
        jLabel1.setBounds(190, 80, 240, 70);
        panel.add(jLabel1);

        jLabel4 = new JLabel("blood bank");
        jLabel4.setFont(new Font("Tahoma", Font.BOLD, 36));
        jLabel4.setForeground(Color.BLACK);
        jLabel4.setBounds(200, 150, 300, 50);
        panel.add(jLabel4);

        // Button
        jButton1 = new JButton("continue");
        jButton1.setFont(new Font("Tahoma", Font.BOLD, 14));
        jButton1.setBounds(500, 320, 110, 40);
        jButton1.addActionListener(this::jButton1ActionPerformed);
        
        jButton1.setOpaque(true);
        jButton1.setBackground(new Color(240, 240, 240));
        jButton1.setBorder(BorderFactory.createRaisedBevelBorder());
        panel.add(jButton1);

        
    }

    private void jButton1ActionPerformed(ActionEvent evt) {
        new f2_select().setVisible(true);
        this.dispose();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new f1_main().setVisible(true));
    }
}