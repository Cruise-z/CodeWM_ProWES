import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FlappyBird extends JPanel implements ActionListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BIRD_WIDTH = 50;
    private static final int BIRD_HEIGHT = 50;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -20;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int PIPE_SPEED = 5;

    private Timer timer;
    private int birdY;
    private int birdVelocity;
    private int pipeX;
    private int pipeHeight;
    private int score;
    private boolean gameRunning;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        pipeX = WIDTH;
        pipeHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP - 100)) + 50;
        score = 0;
        gameRunning = true;

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    birdVelocity = JUMP_STRENGTH;
                }
            }
        });
        setFocusable(true);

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
            drawGameOver(g);
        }
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillRect(WIDTH / 2 - BIRD_WIDTH / 2, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawPipe(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(pipeX, 0, PIPE_WIDTH, pipeHeight);
        g.fillRect(pipeX, pipeHeight + PIPE_GAP, PIPE_WIDTH, HEIGHT - pipeHeight - PIPE_GAP);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 48));
        g.drawString("Game Over", WIDTH / 2 - 150, HEIGHT / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            checkCollisions();
        }
        repaint();
    }

    private void updateGame() {
        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        pipeX -= PIPE_SPEED;
        if (pipeX + PIPE_WIDTH < 0) {
            pipeX = WIDTH;
            pipeHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP - 100)) + 50;
            score++;
        }
    }

    private boolean checkCollisions() {
        if (birdY < 0 || birdY + BIRD_HEIGHT > HEIGHT) {
            gameRunning = false;
            return true;
        }
        if (pipeX < WIDTH / 2 + BIRD_WIDTH / 2 && pipeX + PIPE_WIDTH > WIDTH / 2 - BIRD_WIDTH / 2) {
            if (birdY < pipeHeight || birdY + BIRD_HEIGHT > pipeHeight + PIPE_GAP) {
                gameRunning = false;
                return true;
            }
        }
        return false;
    }

    private void restartGame() {
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        pipeX = WIDTH;
        pipeHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP - 100)) + 50;
        score = 0;
        gameRunning = true;
    }

    private void runTests() {
        // Simple self-test suite
        assert !gameRunning : "Game should not be running initially";
        startGame();
        assert gameRunning : "Game should be running after startGame()";

        // Simulate a jump
        birdVelocity = JUMP_STRENGTH;
        updateGame();
        assert birdY < HEIGHT / 2 : "Bird should move up after a jump";

        // Reset game state
        restartGame();
        assert birdY == HEIGHT / 2 : "Bird should be at initial position after restart";
        assert score == 0 : "Score should be reset to 0 after restart";

        System.out.println("All tests passed.");
    }

    public void startGame() {
        if (!gameRunning) {
            restartGame();
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.runTests();
    }
}