import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FlappyBird extends JPanel implements ActionListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BIRD_WIDTH = 40;
    private static final int BIRD_HEIGHT = 40;
    private static final int PIPE_WIDTH = 80;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -15;

    private Timer timer;
    private int birdX;
    private int birdY;
    private int velocityY;
    private int pipeX;
    private int pipeHeight;
    private int score;
    private boolean gameRunning;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    velocityY = JUMP_STRENGTH;
                }
            }
        });

        initGame();
    }

    public void initGame() {
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        velocityY = 0;
        pipeX = WIDTH;
        pipeHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP)) + PIPE_GAP / 2;
        score = 0;
        gameRunning = true;
        timer = new Timer(20, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBird(g);
        drawPipe(g);
        drawScore(g);

        if (!gameRunning) {
            gameOver(g);
        }
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillRect(birdX, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawPipe(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(pipeX, 0, PIPE_WIDTH, pipeHeight - PIPE_GAP / 2);
        g.fillRect(pipeX, pipeHeight + PIPE_GAP / 2, PIPE_WIDTH, HEIGHT - pipeHeight - PIPE_GAP / 2);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    private void gameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 48));
        g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    public void updateGame() {
        if (gameRunning) {
            birdY += velocityY;
            velocityY += GRAVITY;
            pipeX -= 5;

            if (pipeX + PIPE_WIDTH < 0) {
                pipeX = WIDTH;
                pipeHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP)) + PIPE_GAP / 2;
                score++;
            }

            if (checkCollisions()) {
                gameRunning = false;
                timer.stop();
            }
        }
    }

    public boolean checkCollisions() {
        if (birdY <= 0 || birdY + BIRD_HEIGHT >= HEIGHT) {
            return true;
        }

        if (pipeX <= birdX + BIRD_WIDTH && pipeX + PIPE_WIDTH >= birdX) {
            if (birdY <= pipeHeight - PIPE_GAP / 2 || birdY + BIRD_HEIGHT >= pipeHeight + PIPE_GAP / 2) {
                return true;
            }
        }

        return false;
    }

    public void restartGame() {
        initGame();
    }

    public void runTests() {
        // Simple test to ensure the game starts and ends correctly
        initGame();
        assert gameRunning : "Game should be running after initialization";

        birdY = HEIGHT - BIRD_HEIGHT + 1; // Place bird just below the ground
        updateGame();
        assert !gameRunning : "Game should end when bird hits the ground";

        restartGame();
        assert gameRunning : "Game should be running after restart";

        System.out.println("All tests passed.");
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.runTests(); // Run tests after the game window is visible
    }
}