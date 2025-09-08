package Quiz;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Register extends JFrame implements ActionListener {
    JTextField usernameField, emailField;
    JPasswordField passwordField;
    JButton registerBtn, backBtn;

    public Register() {
        setTitle("Register");
        setExtendedState(JFrame.MAXIMIZED_BOTH); // ✅ Full screen
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Custom panel for background image
        BackgroundPanel bg = new BackgroundPanel(new ImageIcon("back1.png").getImage());
        setContentPane(bg);
        bg.setLayout(new GridBagLayout()); // center layout

        // Main container box
        JPanel boxPanel = new JPanel(new BorderLayout());
        boxPanel.setPreferredSize(new Dimension(400, 250));
        boxPanel.setBackground(new Color(255, 255, 255, 200)); // semi-transparent white
       

        // Title
        JLabel title = new JLabel("Registration", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(Color.BLACK);
        title.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        boxPanel.add(title, BorderLayout.NORTH);

        // Form panel
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        formPanel.setOpaque(false);
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JLabel userLabel = new JLabel("Username:");
        userLabel.setForeground(Color.BLACK);
        usernameField = new JTextField();

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setForeground(Color.BLACK);
        emailField = new JTextField();

        JLabel passLabel = new JLabel("Password:");
        passLabel.setForeground(Color.BLACK);
        passwordField = new JPasswordField();

        formPanel.add(userLabel); formPanel.add(usernameField);
        formPanel.add(emailLabel); formPanel.add(emailField);
        formPanel.add(passLabel); formPanel.add(passwordField);

        // Button panel
        JPanel btnPanel = new JPanel();
        btnPanel.setOpaque(false);
        registerBtn = new JButton("Register");
        backBtn = new JButton("Back");
        btnPanel.add(registerBtn);
        btnPanel.add(backBtn);

        // Add panels to box
        boxPanel.add(formPanel, BorderLayout.CENTER);
        boxPanel.add(btnPanel, BorderLayout.SOUTH);

        // Add box to background
        bg.add(boxPanel, new GridBagConstraints());

        registerBtn.addActionListener(this);
        backBtn.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == registerBtn) {
            String user = usernameField.getText();
            String email = emailField.getText();
            String pass = new String(passwordField.getPassword());

            if (user.isEmpty() || email.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!");
                return;
            }

            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement pst = conn.prepareStatement(
                         "INSERT INTO users(username, email, password) VALUES(?, ?, ?)")) {
                pst.setString(1, user);
                pst.setString(2, email);
                pst.setString(3, pass);
                pst.executeUpdate();

                JOptionPane.showMessageDialog(this, "Registration Successful!");
                new Login().setVisible(true);
                this.dispose();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        } else if (e.getSource() == backBtn) {
            new Login().setVisible(true);
            this.dispose();
        }
    }
}

// ✅ Custom Panel class for full screen background image
class BackgroundPanel extends JPanel {
    private Image bgImage;

    public BackgroundPanel(Image img) {
        this.bgImage = img;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this); // resize image to fit
    }
}
