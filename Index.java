package Quiz;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Index extends JFrame implements ActionListener {
    JButton loginBtn, registerBtn;

    public Index() {
        setTitle("Index Page");
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Full screen
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Background Panel with Image
        JPanel bgPanel = new JPanel() {
            ImageIcon icon = new ImageIcon("b1.jpg");
            Image img = icon.getImage();

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Stretch image to full panel size
                g.drawImage(img, 0, 0, getWidth(), getHeight(), this);
            }
        };
        bgPanel.setLayout(null);

        // Heading
        JLabel heading = new JLabel("Welcome to Quiz App...!!", SwingConstants.CENTER);
        heading.setBounds(500, 150, 500, 60);
        heading.setFont(new Font("Arial", Font.BOLD, 36));
        heading.setForeground(Color.BLACK);
        bgPanel.add(heading);

        // Login Button
        loginBtn = new JButton("Login");
        loginBtn.setBounds(600, 400, 150, 50);
        loginBtn.setFont(new Font("Arial", Font.BOLD, 20));
        loginBtn.addActionListener(this);
        bgPanel.add(loginBtn);

        // Register Button
        registerBtn = new JButton("Register");
        registerBtn.setBounds(800, 400, 150, 50);
        registerBtn.setFont(new Font("Arial", Font.BOLD, 20));
        registerBtn.addActionListener(this);
        bgPanel.add(registerBtn);

        setContentPane(bgPanel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginBtn) {
            new Login().setVisible(true);
            this.dispose();
        } else if (e.getSource() == registerBtn) {
            new Register().setVisible(true);
            this.dispose();
        }
    }

    public static void main(String[] args) {
        new Index().setVisible(true);
    }
}
