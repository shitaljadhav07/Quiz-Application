package Quiz;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Home extends JFrame implements ActionListener {
    JButton startBtn, exitBtn, instructionBtn;
    String username;

    public Home(String user) {
        this.username = user;

        setTitle("Home - Quiz App");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Full screen background image
        setContentPane(new JLabel(new ImageIcon(new ImageIcon("b10.png")
                .getImage().getScaledInstance(1600, 1200, Image.SCALE_SMOOTH))));
        setLayout(null);

        // Welcome Label
        JLabel welcome = new JLabel("Welcome, " + username+"...!!", SwingConstants.CENTER);
        welcome.setBounds(400, 80, 500, 50);
        welcome.setFont(new Font("Arial", Font.BOLD, 28));
        welcome.setForeground(Color.BLACK);
        add(welcome);

        // Instruction Button
        instructionBtn = createStyledButton("Instructions", 350, 220);
        instructionBtn.addActionListener(this);
        add(instructionBtn);

        // Start Quiz Button
        startBtn = createStyledButton("Start Quiz", 350, 300);
        startBtn.addActionListener(this);
        add(startBtn);

        // Exit Button
        exitBtn = createStyledButton("Exit", 350, 380);
        exitBtn.addActionListener(this);
        add(exitBtn);
    }

    // 🔹 Custom method to style buttons
    private JButton createStyledButton(String text, int x, int y) {
        JButton btn = new JButton(text);
        btn.setBounds(x, y, 200, 50);
        btn.setFont(new Font("Arial", Font.BOLD, 18));
        btn.setBackground(new Color(0, 102, 204));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createRaisedBevelBorder()); 
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Hover Effect
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(51, 153, 255));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(0, 102, 204));
            }
        });

        return btn;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == instructionBtn) {
            JOptionPane.showMessageDialog(this,
                    "📌 Instructions:\n\n1. Each question has 4 options.\n2. Select the correct answer.\n3."
                    + " Click Next to move to the next question.\n4. At the end, submit to see your score.",
                    "Instructions", JOptionPane.INFORMATION_MESSAGE);
        } else if (e.getSource() == startBtn) {
            new QuizFrame(username).setVisible(true);
            this.dispose();
        } else if (e.getSource() == exitBtn) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new Home("Shital").setVisible(true);
    }
}
