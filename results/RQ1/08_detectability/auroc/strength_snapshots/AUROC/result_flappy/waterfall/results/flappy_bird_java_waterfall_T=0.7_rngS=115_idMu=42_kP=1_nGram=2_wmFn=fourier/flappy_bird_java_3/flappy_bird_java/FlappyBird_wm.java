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
    private static final int OBSTACLE_HEIGHT = 200;
    private static final int OBSTACLE_GAP = 150;
    private static final int OBSTACLE_FREQUENCY = 100;

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private int birdY;
    private int birdVelocity;
    private int obstacleX;
    private int obstacleYTop;
    private int obstacleYBottom;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    birdVelocity = JUMP_STRENGTH;
                }
            }
        });
        setFocusable(true);
        startGame();
    }

    public void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird flappyBird = new FlappyBird();
        frame.add(flappyBird);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        flappyBird.runTests();
    }

    public void startGame() {
        score = 0;
        gameRunning = true;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        obstacleX = WIDTH;
        obstacleYTop = (int) (Math.random() * (HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP));
        obstacleYBottom = obstacleYTop + OBSTACLE_HEIGHT + OBSTACLE_GAP;
        timer = new Timer(20, this);
        timer.start();
    }

    public void updateGame() {
        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        if (obstacleX <= -OBSTACLE_WIDTH) {
            obstacleX = WIDTH;
            obstacleYTop = (int) (Math.random() * (HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP));
            obstacleYBottom = obstacleYTop + OBSTACLE_HEIGHT + OBSTACLE_GAP;
            score++;
        }

        obstacleX -= 5;

        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        if (birdY < 0 || birdY > HEIGHT - BIRD_HEIGHT) {
            return true;
        }
        if (obstacleX <= birdY + BIRD_WIDTH && obstacleX + OBSTACLE_WIDTH >= birdY) {
            if (birdY < obstacleYTop || birdY + BIRD_HEIGHT > obstacleYBottom) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        startGame();
    }

    public void runTests() {
        // Basic tests can be added here to ensure game mechanics work correctly
        System.out.println("Running tests...");
        // Example test: Check if the bird resets correctly
        startGame();
        if (score != 0 || birdY != HEIGHT / 2 || birdVelocity != 0 || !gameRunning) {
            System.err.println("Test failed: Initial state mismatch.");
        } else {
            System.out.println("Test passed: Initial state correct.");
        }
        // Add more tests as needed
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBird(g);
        drawObstacle(g);
        drawScore(g);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillRect(50, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawObstacle(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(obstacleX, 0, OBSTACLE_WIDTH, obstacleYTop);
        g.fillRect(obstacleX, obstacleYBottom, OBSTACLE_WIDTH, HEIGHT - obstacleYBottom);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, WIDTH - 150, 30);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            renderGame();
        }
    }
}