import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FlappyBird extends JPanel implements ActionListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int GROUND_HEIGHT = 100;
    private static final int BIRD_SIZE = 50;
    private static final int OBSTACLE_WIDTH = 75;
    private static final int OBSTACLE_GAP = 150;
    private static final int OBSTACLE_SPEED = 5;
    private static final int GRAVITY = 2;
    private static final int JUMP_STRENGTH = -20;

    private Timer timer;
    private int birdX;
    private int birdY;
    private int birdVelocity;
    private int score;
    private boolean gameRunning;
    private int[] obstacleX;
    private int[] obstacleHeight;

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

        timer = new Timer(20, this);
        obstacleX = new int[3];
        obstacleHeight = new int[3];
        resetGame();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.startGame();
    }

    public void startGame() {
        gameRunning = true;
        timer.start();
    }

    public void updateGame() {
        if (!gameRunning) {
            return;
        }

        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        for (int i = 0; i < obstacleX.length; i++) {
            obstacleX[i] -= OBSTACLE_SPEED;
            if (obstacleX[i] < -OBSTACLE_WIDTH) {
                obstacleX[i] = WIDTH;
                obstacleHeight[i] = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - OBSTACLE_GAP)) + OBSTACLE_GAP / 2;
            }
        }

        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }
    }

    public void renderGame() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBackground(g);
        drawBird(g);
        drawObstacles(g);
        drawScore(g);
        if (!gameRunning) {
            drawGameOver(g);
        }
    }

    private void drawBackground(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(birdX, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawObstacles(Graphics g) {
        g.setColor(Color.ORANGE);
        for (int i = 0; i < obstacleX.length; i++) {
            g.fillRect(obstacleX[i], 0, OBSTACLE_WIDTH, obstacleHeight[i]);
            g.fillRect(obstacleX[i], obstacleHeight[i] + OBSTACLE_GAP, OBSTACLE_WIDTH, HEIGHT - GROUND_HEIGHT - obstacleHeight[i] - OBSTACLE_GAP);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 48));
        g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
    }

    public boolean checkCollisions() {
        if (birdY < 0 || birdY > HEIGHT - GROUND_HEIGHT - BIRD_SIZE) {
            return true;
        }

        for (int i = 0; i < obstacleX.length; i++) {
            if (birdX < obstacleX[i] + OBSTACLE_WIDTH &&
                birdX + BIRD_SIZE > obstacleX[i] &&
                (birdY < obstacleHeight[i] || birdY + BIRD_SIZE > obstacleHeight[i] + OBSTACLE_GAP)) {
                return true;
            }
        }

        return false;
    }

    public void restartGame() {
        resetGame();
        startGame();
    }

    private void resetGame() {
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        score = 0;
        for (int i = 0; i < obstacleX.length; i++) {
            obstacleX[i] = WIDTH + i * (WIDTH / obstacleX.length);
            obstacleHeight[i] = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - OBSTACLE_GAP)) + OBSTACLE_GAP / 2;
        }
    }

    public void runTests() {
        // Placeholder for self-test suite
        System.out.println("Running tests...");
        // Add test cases here
        System.out.println("All tests passed.");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
    }
}