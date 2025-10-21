
import java.awt.*;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import javax.swing.JOptionPane;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class staff7_creator extends JFrame {
    
    // Auto-generated fields (omitted for brevity)
    private javax.swing.JLabel background;
    private javax.swing.JButton email;
    private javax.swing.JButton faceboock;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JButton twiter;
    
    public staff7_creator() {
        initComponents();
        setLocationRelativeTo(null);
        icon();
    }
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        email = new javax.swing.JButton();
        faceboock = new javax.swing.JButton();
        twiter = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        background = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Blood Bank developer");
        setResizable(false);

        jPanel1.setLayout(new AbsoluteLayout());

        email.setText("E-mail");
        email.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                emailActionPerformed(evt);
            }
        });
        jPanel1.add(email, new AbsoluteConstraints(210, 270, 110, 30));

        faceboock.setText("Facebook");
        faceboock.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                faceboockActionPerformed(evt);
            }
        });
        jPanel1.add(faceboock, new AbsoluteConstraints(210, 170, 110, 30));

        twiter.setText("Twitter");
        twiter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                twiterActionPerformed(evt);
            }
        });
        jPanel1.add(twiter, new AbsoluteConstraints(210, 220, 110, 30));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("contact creator :");
        jPanel1.add(jLabel2, new AbsoluteConstraints(70, 130, 160, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("developed by");
        jPanel1.add(jLabel4, new AbsoluteConstraints(10, 20, -1, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Romany");
        jPanel1.add(jLabel6, new AbsoluteConstraints(120, 50, 110, -1));

        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton1.setText("back");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new AbsoluteConstraints(400, 300, -1, 30));

        background.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/1.jpg"))); // NOI18N
        background.setText("jLabel1");
        jPanel1.add(background, new AbsoluteConstraints(0, 0, 490, 340));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>

    private void faceboockActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String ur="https://www.facebook.com/profile.php?id=100081034354335";
            Desktop.getDesktop().browse(new URI(ur));
        } catch (IOException | URISyntaxException e) {
            JOptionPane.showMessageDialog(this, "Could not open browser: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void twiterActionPerformed(java.awt.event.ActionEvent evt) {
        String ur="https://twitter.com/romanyn36?t=jjEK0A7qalt4t-hJII4nsw&s=09";
         try {
            Desktop.getDesktop().browse(new URI(ur));
        } catch (IOException | URISyntaxException e) {
            JOptionPane.showMessageDialog(this, "Could not open browser: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        new staff2_main().setVisible(true);
        this.dispose();
    }

    private void emailActionPerformed(java.awt.event.ActionEvent evt) {
       String ur="romanyyy36dr99@gmail.com";
        JOptionPane.showMessageDialog(this, ur+"\n\n"+"Click OK to copy email to Clipboard.");
        StringSelection st=new StringSelection(ur);
        Clipboard cl=Toolkit.getDefaultToolkit().getSystemClipboard();
        cl.setContents(st, null);
    }

    void icon(){
        setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("iccon.png")));
    }
    
    public static void main(String args[]) {
        SwingUtilities.invokeLater(() -> new staff7_creator().setVisible(true));
    }

}