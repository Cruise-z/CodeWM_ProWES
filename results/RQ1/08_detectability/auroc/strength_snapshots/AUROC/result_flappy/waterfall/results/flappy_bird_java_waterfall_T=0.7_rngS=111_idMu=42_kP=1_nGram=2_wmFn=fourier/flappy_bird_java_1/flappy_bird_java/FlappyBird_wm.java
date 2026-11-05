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
    private static final int GRAVITY = 2;
    private static final int JUMP_STRENGTH = -20;
    private static final int OBSTACLE_WIDTH = 70;
    private static final int OBSTACLE_HEIGHT = 300;
    private static final int OBSTACLE_GAP = 150;
    private static final int OBSTACLE_SPEED = 5;

    private Timer timer;
    private int birdY;
    private int birdVelocity;
    private int obstacleX;
    private int obstacleY;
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
                    birdVelocity = JUMP_STRENGTH;
                }
            }
        });

        resetGame();
        timer = new Timer(20, this);
        timer.start();
    }

    public void resetGame() {
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        obstacleX = WIDTH;
        obstacleY = generateRandomObstacleY();
        score = 0;
        gameRunning = true;
    }

    private int generateRandomObstacleY() {
        return (int) (Math.random() * (HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP)) + OBSTACLE_HEIGHT;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    public void updateGame() {
        if (!gameRunning) {
            return;
        }

        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        obstacleX -= OBSTACLE_SPEED;

        if (obstacleX + OBSTACLE_WIDTH < 0) {
            obstacleX = WIDTH;
            obstacleY = generateRandomObstacleY();
            score++;
        }

        if (checkCollisions()) {
            gameRunning = false;
        }
    }

    public void renderGame(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.YELLOW);
        g2d.fillRect(obstacleX, 0, OBSTACLE_WIDTH, obstacleY - OBSTACLE_GAP / 2);

        g2d.setColor(Color.GREEN);
        g2d.fillRect(obstacleX, obstacleY + OBSTACLE_GAP / 2, OBSTACLE_WIDTH, HEIGHT);

        g2d.setColor(Color.RED);
        g2d.fillOval((WIDTH - BIRD_WIDTH) / 2, birdY, BIRD_WIDTH, BIRD_HEIGHT);

        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Arial", Font.BOLD, 24));
        g2d.drawString("Score: " + score, 10, 30);

        if (!gameRunning) {
            g2d.setFont(new Font("Arial", Font.BOLD, 48));
            g2d.drawString("Game Over!", WIDTH / 2 - 100, HEIGHT / 2);
            g2d.drawString("Press R to Restart", WIDTH / 2 - 150, HEIGHT / 2 + 50);
        }
    }

    public boolean checkCollisions() {
        if (birdY < 0 || birdY + BIRD_HEIGHT > HEIGHT) {
            return true;
        }

        if (obstacleX <= (WIDTH - BIRD_WIDTH) / 2 + BIRD_WIDTH && obstacleX + OBSTACLE_WIDTH >= (WIDTH - BIRD_WIDTH) / 2) {
            if (birdY <= obstacleY - OBSTACLE_GAP / 2 || birdY + BIRD_HEIGHT >= obstacleY + OBSTACLE_GAP / 2) {
                return true;
            }
        }

        return false;
    }

    public void restartGame() {
        if (!gameRunning) {
            resetGame();
        }
    }

    public void runTests() {
        // Simple self-test to ensure basic functionality
        System.out.println("Running tests...");

        // Test collision detection
        birdY = 0;
        assert checkCollisions() : "Collision at top boundary failed";

        birdY = HEIGHT - BIRD_HEIGHT;
        assert checkCollisions() : "Collision at bottom boundary failed";

        birdY = HEIGHT / 2;
        obstacleX = (WIDTH - BIRD_WIDTH) / 2;
        obstacleY = HEIGHT / 2;
        assert checkCollisions() : "Collision with obstacle failed";

        birdY = HEIGHT / 2 - OBSTACLE_HEIGHT - OBSTACLE_GAP / 2;
        assert !checkCollisions() : "Non-collision failed";

        System.out.println("All tests passed!");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird flappyBird = new FlappyBird();
        frame.add(flappyBird);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_R) {
                    flappyBird.restartGame();
                }
            }
        });

        flappyBird.runTests();
    }
}