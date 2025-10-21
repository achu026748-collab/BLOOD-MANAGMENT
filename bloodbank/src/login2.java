import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class login2 extends JFrame {
    private Connection c;
    private JButton btnContinue, btnUpdate;
    private JPanel panel;
    private JLabel background;

    public login2() {
        initComponents();
        setLocationRelativeTo(null);

        try {
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/blood_bank", "root", "root");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database connection error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

        setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("iccon.png")));
    }

    private void initComponents() {
        setTitle("Blood Bank");
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(650, 400);

        panel = new JPanel();
        panel.setLayout(null);
        getContentPane().add(panel);

        btnContinue = new JButton("Continue");
        btnContinue.setFont(new Font("Tahoma", Font.BOLD, 14));
        btnContinue.setBounds(260, 190, 120, 40);
        btnContinue.addActionListener(evt -> {
            new f6_specia().setVisible(true);
            this.dispose();
        });
        panel.add(btnContinue);

        btnUpdate = new JButton("Update Data");
        btnUpdate.setFont(new Font("Tahoma", Font.BOLD, 14));
        btnUpdate.setBounds(260, 140, 120, 40);
        btnUpdate.addActionListener(evt -> {
            new login3().setVisible(true);
            this.dispose();
        });
        panel.add(btnUpdate);

 
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new login2().setVisible(true));
    }
}