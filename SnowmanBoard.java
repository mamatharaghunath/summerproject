import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
//This class is from internet search
public class SnowmanBoard extends JPanel {
    private static final int ROWS = 4;
    private static final int COLS = 5;
    private static final int HOLE_SIZE = 70;
    private static final int GAP = 10;
    private static final int PADDING = 20;

    private int[][] board = new int[ROWS][COLS];

    private BufferedImage smallBallImg;
    private BufferedImage largeBallImg;
    private BufferedImage rHeadImg;

    public SnowmanBoard() {
        try {
            smallBallImg = ImageIO.read(getClass().getResource("/snowball_small.png"));
            largeBallImg = ImageIO.read(getClass().getResource("/snowball_large.png"));
            rHeadImg = ImageIO.read(getClass().getResource("/head_red.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }

        board[1][0] = 1;
        board[2][1] = 2;
        board[3][0] = 3;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
	// Smooth circles
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
	//Background
        g2.setColor(new Color(50, 120, 220));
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
	for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                int x = PADDING + col * (HOLE_SIZE + GAP);
                int y = PADDING + row * (HOLE_SIZE + GAP);

                // draw hole
                g2.setColor(Color.WHITE);
                g2.fillOval(x, y, HOLE_SIZE, HOLE_SIZE);
                g2.setColor(Color.BLACK);
                g2.drawOval(x, y, HOLE_SIZE, HOLE_SIZE);

                // draw image on top of hole
                if (board[row][col] == 1 && smallBallImg != null) {
			Shape oldClip = g2.getClip();
			g2.setClip(new java.awt.geom.Ellipse2D.Double(x, y, HOLE_SIZE, HOLE_SIZE));
                	g2.drawImage(smallBallImg, x, y, HOLE_SIZE, HOLE_SIZE, null);
			g2.setClip(oldClip);	
                } else if (board[row][col] == 2 && largeBallImg != null) {
			Shape oldClip = g2.getClip();
			g2.setClip(new java.awt.geom.Ellipse2D.Double(x, y, HOLE_SIZE, HOLE_SIZE));
                	g2.drawImage(largeBallImg, x, y, HOLE_SIZE, HOLE_SIZE, null);
			g2.setClip(oldClip);	
                } else if (board[row][col] == 3 && rHeadImg != null) {
			Shape oldClip = g2.getClip();
			g2.setClip(new java.awt.geom.Ellipse2D.Double(x, y, HOLE_SIZE, HOLE_SIZE));
                	g2.drawImage(rHeadImg, x, y, HOLE_SIZE, HOLE_SIZE, null);
			g2.setClip(oldClip);	
                }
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
