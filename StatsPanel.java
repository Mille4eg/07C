import javax.swing.*;
import java.awt.*;

public class StatsPanel extends JPanel {
    private JLabel totalHitsLabel;
    private JLabel totalMissesLabel;
    private JLabel strikeCounterLabel;
    private JLabel missCounterLabel;
    private JButton playAgainButton;
    private JButton quitButton;

    public StatsPanel() {
        setLayout(new GridLayout(3, 2, 5, 5));
        totalHitsLabel = new JLabel("Total Hits: 0");
        totalMissesLabel = new JLabel("Total Misses: 0");
        strikeCounterLabel = new JLabel("Strikes: 0");
        missCounterLabel = new JLabel("Misses: 0");
        playAgainButton = new JButton("Play Again");
        quitButton = new JButton("Quit");

        add(totalHitsLabel);
        add(totalMissesLabel);
        add(strikeCounterLabel);
        add(missCounterLabel);
        add(playAgainButton);
        add(quitButton);
    }

    public void updateStats(int hits, int misses, int strikes) {
        totalHitsLabel.setText("Total Hits: " + hits);
        totalMissesLabel.setText("Total Misses: " + misses);
        strikeCounterLabel.setText("Strikes: " + strikes);
    }

    public JButton getPlayAgainButton() {
        return playAgainButton;
    }

    public JButton getQuitButton() {
        return quitButton;
    }
}
