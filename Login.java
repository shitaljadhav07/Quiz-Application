package Quiz;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {
    JTextField usernameField;
    JPasswordField passwordField;
    JButton loginBtn, registerBtn;

    public Login() {
        setTitle("Login");
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Full screen
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Background panel with stretched image
        JPanel bgPanel = new JPanel() {
            ImageIcon icon = new ImageIcon("back1.png");
            Image img = icon.getImage();

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(img, 0, 0, getWidth(), getHeight(), this);
            }
        };
        bgPanel.setLayout(new GridBagLayout()); // Centering

        // Login Box Panel (smaller size)
        JPanel box = new JPanel(new GridLayout(3, 2, 10, 10));
        box.setBackground(new Color(255, 255, 255, 180)); // White with transparency
        box.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel userLabel = new JLabel("Username:");
        usernameField = new JTextField(15);

        JLabel passLabel = new JLabel("Password:");
        passwordField = new JPasswordField(15);

        loginBtn = new JButton("Login");
        registerBtn = new JButton("Register");

        // Button styling (pop-up effect)
        styleButton(loginBtn);
        styleButton(registerBtn);

        box.add(userLabel); box.add(usernameField);
        box.add(passLabel); box.add(passwordField);
        box.add(loginBtn); box.add(registerBtn);

        bgPanel.add(box); // add box in center
        setContentPane(bgPanel);

        // Action Listeners
        loginBtn.addActionListener(this);
        registerBtn.addActionListener(this);
    }

    private void styleButton(JButton btn) {
        btn.setFont(new Font("Arial", Font.BOLD, 16));
        btn.setBackground(new Color(52, 152, 219));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.DARK_GRAY, 2),
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));

        // hover effect
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(41, 128, 185));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(52, 152, 219));
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginBtn) {
            String user = usernameField.getText();
            String pass = new String(passwordField.getPassword());

            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement pst = conn.prepareStatement("SELECT * FROM users WHERE username=? AND password=?")) {
                pst.setString(1, user);
                pst.setString(2, pass);
                try (ResultSet rs = pst.executeQuery()) {
                    if (rs.next()) {
                        JOptionPane.showMessageDialog(this, "Login Successful!");
                        new Home(user).setVisible(true);
                        this.dispose();
                    } else {
                        JOptionPane.showMessageDialog(this, "Invalid username or password!");
                    }
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
            }
        } else if (e.getSource() == registerBtn) {
            new Register().setVisible(true);
            this.dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Login().setVisible(true));
    }
}
