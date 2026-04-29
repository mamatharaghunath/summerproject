import javax.swing.*;
import java.awt.*;

public class SnowmanBoard extends JPanel {
    private static final int ROWS = 4;
    private static final int COLS = 5;
    private static final int HOLE_SIZE = 70;
    private static final int GAP = 10;
    private static final int PADDING = 20;

    // 0 = empty, 1 = player 1, 2 = player 2
    private int[][] board = new int[ROWS][COLS];

    public SnowmanBoard() {
        setPreferredSize(new Dimension(
                COLS * (HOLE_SIZE + GAP) + PADDING * 2,
                ROWS * (HOLE_SIZE + GAP) + PADDING * 2
        ));

        // Example pieces
        board[1][0] = 1;

        board[2][1] = 2;
        board[3][0] = 1;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        // Smooth circles
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                            RenderingHints.VALUE_ANTIALIAS_ON);

        // Background
        g2.setColor(Color.WHITE);
        g2.fillRect(0, 0, getWidth(), getHeight());

        // Board rectangle
        g2.setColor(new Color(50, 120, 220));
        g2.fillRoundRect(
                PADDING / 2,
                PADDING / 2,
                COLS * (HOLE_SIZE + GAP) + GAP,
                ROWS * (HOLE_SIZE + GAP) + GAP,
                20, 20
        );

        // Draw holes / pieces
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                int x = PADDING + col * (HOLE_SIZE + GAP);
                int y = PADDING + row * (HOLE_SIZE + GAP);

                if (board[row][col] == 0) {
                    g2.setColor(Color.WHITE);
                } else if (board[row][col] == 1) {
                    g2.setColor(Color.RED);
                } else {
                    g2.setColor(Color.YELLOW);
                }

                g2.fillOval(x, y, HOLE_SIZE, HOLE_SIZE);
                g2.setColor(Color.BLACK);
                g2.drawOval(x, y, HOLE_SIZE, HOLE_SIZE);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Snowman Game Board");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new SnowmanBoard());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
