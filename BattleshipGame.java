import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BattleshipGame extends JFrame {
    private GameBoard board;
    private StatsPanel statsPanel;
    private JButton[][] buttons;
    private int totalHits, totalMisses, strikeCounter, missCounter;

    public BattleshipGame() {
        setTitle("Battleship");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setSize(600, 700);

        board = new GameBoard();
        statsPanel = new StatsPanel();
        add(statsPanel, BorderLayout.SOUTH);

        JPanel gridPanel = new JPanel(new GridLayout(10, 10));
        buttons = new JButton[10][10];
        for (int r = 0; r < 10; r++) {
            for (int c = 0; c < 10; c++) {
                JButton btn = new JButton("~");
                btn.setBackground(Color.CYAN);
                btn.addActionListener(new CellClickListener(r, c));
                buttons[r][c] = btn;
                gridPanel.add(btn);
            }
        }
        add(gridPanel, BorderLayout.CENTER);

        statsPanel.getPlayAgainButton().addActionListener(e -> resetGame());
        statsPanel.getQuitButton().addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "Quit game?", "Exit", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION)
                System.exit(0);
        });

        resetGame();
        setVisible(true);
    }

    private class CellClickListener implements ActionListener {
        private int row, col;

        public CellClickListener(int r, int c) {
            row = r;
            col = c;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            boolean hit = board.checkHit(row, col);
            buttons[row][col].setEnabled(false);
            if (hit) {
                buttons[row][col].setBackground(Color.RED);
                totalHits++;
                missCounter = 0;
                if (board.allShipsSunk()) {
                    JOptionPane.showMessageDialog(BattleshipGame.this, "You sunk all ships! You win!");
                    resetGame();
                }
            } else {
                buttons[row][col].setBackground(Color.YELLOW);
                totalMisses++;
                missCounter++;
                if (missCounter == 5) {
                    strikeCounter++;
                    missCounter = 0;
                }
                if (strikeCounter == 3) {
                    JOptionPane.showMessageDialog(BattleshipGame.this, "Three strikes! You lose!");
                    resetGame();
                }
            }
            statsPanel.updateStats(totalHits, totalMisses, strikeCounter);
        }
    }

    private void resetGame() {
        board = new GameBoard();
        totalHits = totalMisses = strikeCounter = missCounter = 0;
        statsPanel.updateStats(0, 0, 0);
        for (int r = 0; r < 10; r++) {
            for (int c = 0; c < 10; c++) {
                buttons[r][c].setEnabled(true);
                buttons[r][c].setText("~");
                buttons[r][c].setBackground(Color.CYAN);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(BattleshipGame::new);
    }
}
