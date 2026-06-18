import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class GuessNumberGame extends JFrame {

    private JTextField txtGuess;
    private JButton btnGuess;
    private JButton btnPlayAgain;
    private JLabel lblResult;

    private int targetNumber;

    public GuessNumberGame() {

        setTitle("Game Tebak Angka");
        setSize(300, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Random random = new Random();
        targetNumber = random.nextInt(100) + 1;

        JLabel lblTitle = new JLabel("Tebak Angka (1 - 100)");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        txtGuess = new JTextField();
        txtGuess.setMaximumSize(new Dimension(150, 30));

        btnGuess = new JButton("Tebak Angka");
        btnGuess.setAlignmentX(Component.CENTER_ALIGNMENT);

        lblResult = new JLabel("Silakan mulai menebak!");
        lblResult.setAlignmentX(Component.CENTER_ALIGNMENT);

        btnPlayAgain = new JButton("Main Lagi");
        btnPlayAgain.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnPlayAgain.setVisible(false);

        btnGuess.addActionListener(e -> checkGuess());

        btnPlayAgain.addActionListener(e -> resetGame());

        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));

        add(Box.createVerticalStrut(20));
        add(lblTitle);
        add(Box.createVerticalStrut(15));
        add(txtGuess);
        add(Box.createVerticalStrut(10));
        add(btnGuess);
        add(Box.createVerticalStrut(10));
        add(lblResult);
        add(Box.createVerticalStrut(10));
        add(btnPlayAgain);

        setVisible(true);
    }

    private void checkGuess() {

        try {

            int guess = Integer.parseInt(txtGuess.getText());

            if (guess < 1 || guess > 100) {
                lblResult.setText("Masukkan angka 1 - 100!");
                return;
            }

            if (guess > targetNumber) {

                lblResult.setForeground(Color.RED);
                lblResult.setText("Terlalu Tinggi!");

            } else if (guess < targetNumber) {

                lblResult.setForeground(Color.RED);
                lblResult.setText("Terlalu Rendah!");

            } else {

                lblResult.setForeground(new Color(0, 128, 0));
                lblResult.setText("Benar! Angkanya " + targetNumber);

                btnGuess.setEnabled(false);
                txtGuess.setEnabled(false);
                btnPlayAgain.setVisible(true);
            }

        } catch (NumberFormatException e) {

            lblResult.setForeground(Color.RED);
            lblResult.setText("Input harus angka!");
        }
    }

    private void resetGame() {

        Random random = new Random();
        targetNumber = random.nextInt(100) + 1;

        txtGuess.setText("");
        txtGuess.setEnabled(true);

        btnGuess.setEnabled(true);

        lblResult.setForeground(Color.BLACK);
        lblResult.setText("Silakan mulai menebak!");

        btnPlayAgain.setVisible(false);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new GuessNumberGame();
        });
    }
}