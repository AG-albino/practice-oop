import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import javax.swing.*;

// Табло обновляет счёт, автора последнего гола и победителя.
final class Scoreboard extends JPanel {
    final JButton milanButton = new JButton("AC Milan");
    final JButton madridButton = new JButton("Real Madrid");
    final JLabel result = new JLabel("Result: 0 X 0", JLabel.CENTER);
    final JLabel lastScorer = new JLabel("Last Scorer: N/A", JLabel.CENTER);
    final JLabel winner = new JLabel("Winner: DRAW", JLabel.CENTER);
    private int milan;
    private int madrid;

    Scoreboard() {
        super(new BorderLayout(10, 12));
        setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        JPanel controls = new JPanel(new GridLayout(1, 2, 8, 0));
        controls.add(milanButton);
        controls.add(madridButton);
        JPanel labels = new JPanel(new GridLayout(3, 1, 0, 5));
        labels.add(result);
        labels.add(lastScorer);
        labels.add(winner);
        add(controls, BorderLayout.NORTH);
        add(labels, BorderLayout.CENTER);
        milanButton.addActionListener(event -> goal(true));
        madridButton.addActionListener(event -> goal(false));
        setPreferredSize(new Dimension(330, 150));
    }

    // Нажатие кнопки меняет счёт одной команды и обновляет три подписи.
    private void goal(boolean byMilan) {
        if (byMilan) {
            milan++;
        } else {
            madrid++;
        }
        result.setText("Result: " + milan + " X " + madrid);
        lastScorer.setText("Last Scorer: " + (byMilan ? "AC Milan" : "Real Madrid"));
        String leader = milan > madrid ? "AC Milan" : "Real Madrid";
        winner.setText("Winner: " + (milan == madrid ? "DRAW" : leader));
    }
}
