import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TimerTortino {
    private JFrame frame;
    private JLabel label;
    private JButton startButton;
    private JLabel gifLabel;
    private Timer timer;
    private int timeLeft = 120; // 2 minuti in secondi

    public TimerTortino() {
        frame = new JFrame("Timer Tortino al Cioccolato");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 300);
        frame.setLayout(new BorderLayout());

        label = new JLabel("02:00", SwingConstants.CENTER);
        label.setFont(new Font("SansSerif", Font.BOLD, 48));
        frame.add(label, BorderLayout.NORTH);

        // Caricamento GIF Animata
        ImageIcon gifIcon = new ImageIcon("tortino.gif"); // Assicurati che il file esista
        gifLabel = new JLabel(gifIcon);
        frame.add(gifLabel, BorderLayout.CENTER);

        startButton = new JButton("Avvia Timer");
        startButton.setFont(new Font("SansSerif", Font.BOLD, 24));
        frame.add(startButton, BorderLayout.SOUTH);

        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                startTimer();
            }
        });

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void startTimer() {
        startButton.setEnabled(false);
        timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (timeLeft > 0) {
                    timeLeft--;
                    updateLabel();
                } else {
                    timer.stop();
                    JOptionPane.showMessageDialog(frame, "Il tortino è pronto!", "Timer", JOptionPane.INFORMATION_MESSAGE);
                    startButton.setEnabled(true);
                    timeLeft = 120; // Reset per riutilizzare il timer
                    updateLabel();
                }
            }
        });
        timer.start();
    }

    private void updateLabel() {
        int minutes = timeLeft / 60;
        int seconds = timeLeft % 60;
        label.setText(String.format("%02d:%02d", minutes, seconds));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TimerTortino());
    }
}
