package Quiz;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class QuizFrame extends JFrame implements ActionListener {
    JLabel questionLabel, timerLabel;
    JRadioButton opt1, opt2, opt3, opt4;
    ButtonGroup options;
    JButton nextBtn, submitBtn;
    int currentQuestion = 0, score = 0, timeLeft = 30;

    String username;  
    List<String[]> questions = new ArrayList<>();
    Timer timer;

    public QuizFrame(String username) {   
        this.username = username;

        setTitle("Quiz - Welcome " + username);
        setSize(800, 600);   // bigger window for better UI
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 🔹 Full-screen background panel
        JPanel bgPanel = new JPanel() {
            Image bg = new ImageIcon("back2"
            		+ ".jpg").getImage();

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
            }
        };
        bgPanel.setLayout(new BorderLayout());
        setContentPane(bgPanel);

        // Top panel
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        questionLabel = new JLabel("Question will appear here");
        questionLabel.setFont(new Font("Arial", Font.BOLD, 18));
        questionLabel.setForeground(Color.BLACK);
        timerLabel = new JLabel("Time: " + timeLeft);
        timerLabel.setFont(new Font("Arial", Font.BOLD, 16));
        timerLabel.setForeground(Color.RED);
        topPanel.add(questionLabel, BorderLayout.CENTER);
        topPanel.add(timerLabel, BorderLayout.EAST);

        // Options
        JPanel optionsPanel = new JPanel(new GridLayout(4, 1, 10, 10));
        optionsPanel.setOpaque(false);
        opt1 = new JRadioButton();
        opt2 = new JRadioButton();
        opt3 = new JRadioButton();
        opt4 = new JRadioButton();
        for (JRadioButton opt : new JRadioButton[]{opt1, opt2, opt3, opt4}) {
            opt.setOpaque(false);
            opt.setForeground(Color.BLACK);
            opt.setFont(new Font("Arial", Font.PLAIN, 16));
            optionsPanel.add(opt);
        }
        options = new ButtonGroup();
        options.add(opt1);
        options.add(opt2);
        options.add(opt3);
        options.add(opt4);

        // Buttons
        JPanel btnPanel = new JPanel();
        btnPanel.setOpaque(false);
        nextBtn = new JButton("Next");
        submitBtn = new JButton("Submit");
        btnPanel.add(nextBtn);
        btnPanel.add(submitBtn);

        bgPanel.add(topPanel, BorderLayout.NORTH);
        bgPanel.add(optionsPanel, BorderLayout.CENTER);
        bgPanel.add(btnPanel, BorderLayout.SOUTH);

        nextBtn.addActionListener(this);
        submitBtn.addActionListener(this);

        // Load questions
        loadQuestionsFromDB();

        if (!questions.isEmpty()) {
            showQuestion(0);
            startTimer();
        } else {
            JOptionPane.showMessageDialog(this, "No questions found in database!");
        }
    }

    private void loadQuestionsFromDB() {
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM questions")) {

            while (rs.next()) {
                String[] q = new String[6];
                q[0] = rs.getString("question_text"); // question
                q[1] = rs.getString("option_a");     // A
                q[2] = rs.getString("option_b");     // B
                q[3] = rs.getString("option_c");     // C
                q[4] = rs.getString("option_d");     // D
                q[5] = rs.getString("correct_option"); // "A","B","C","D"
                questions.add(q);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading questions: " + ex.getMessage());
        }
    }

    private void showQuestion(int index) {
        if (index < questions.size()) {
            String[] q = questions.get(index);
            questionLabel.setText("Q" + (index + 1) + ": " + q[0]);
            opt1.setText("A. " + q[1]);
            opt2.setText("B. " + q[2]);
            opt3.setText("C. " + q[3]);
            opt4.setText("D. " + q[4]);
            options.clearSelection();
        }
    }

    private void startTimer() {
        timer = new Timer(1000, e -> {
            timeLeft--;
            timerLabel.setText("Time: " + timeLeft);
            if (timeLeft <= 0) {
                nextQuestion();
            }
        });
        timer.start();
    }

    private void nextQuestion() {
        checkAnswer();
        currentQuestion++;
        if (currentQuestion < questions.size()) {
            showQuestion(currentQuestion);
            timeLeft = 30;
        } else {
            endQuiz();
        }
    }

    private void checkAnswer() {
        String selected = null;

        if (opt1.isSelected()) selected = "A";
        if (opt2.isSelected()) selected = "B";
        if (opt3.isSelected()) selected = "C";
        if (opt4.isSelected()) selected = "D";

        if (selected != null && selected.equalsIgnoreCase(questions.get(currentQuestion)[5])) {
            score++;
        }
    }

    private void endQuiz() {
        timer.stop();

        // Save score into DB
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO scores(username, score, total) VALUES(?,?,?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, username);
            pst.setInt(2, score);
            pst.setInt(3, questions.size());
            pst.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        JOptionPane.showMessageDialog(this, username + ", your score: " + score + "/" + questions.size());
        this.dispose();
        new Home(username).setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == nextBtn) {
            nextQuestion();
        } else if (e.getSource() == submitBtn) {
            checkAnswer();
            endQuiz();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new QuizFrame("TestUser").setVisible(true));
    }
}
