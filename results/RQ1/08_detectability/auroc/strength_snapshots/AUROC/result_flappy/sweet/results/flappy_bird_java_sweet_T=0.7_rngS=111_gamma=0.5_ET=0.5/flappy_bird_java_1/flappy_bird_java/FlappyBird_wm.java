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
    private static final int BIRD_SIZE = 40;
    private static final int OBSTACLE_WIDTH = 70;
    private static final int OBSTACLE_GAP = 150;
    private static final int OBSTACLE_SPEED = 4;
    private static final int GRAVITY = 2;
    private static final int JUMP_STRENGTH = -15;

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
        obstacleX = new int[5];
        obstacleHeight = new int[5];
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

        // Update bird position
        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        // Check collision with ground or ceiling
        if (birdY >= HEIGHT - GROUND_HEIGHT || birdY <= 0) {
            gameRunning = false;
            return;
        }

        // Update obstacle positions
        for (int i = 0; i < obstacleX.length; i++) {
            obstacleX[i] -= OBSTACLE_SPEED;
            if (obstacleX[i] < -OBSTACLE_WIDTH) {
                obstacleX[i] = WIDTH;
                obstacleHeight[i] = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - OBSTACLE_GAP)) + OBSTACLE_GAP / 2;
            }
        }

        // Check collisions with obstacles
        if (checkCollisions()) {
            gameRunning = false;
            return;
        }

        // Update score
        for (int i = 0; i < obstacleX.length; i++) {
            if (obstacleX[i] + OBSTACLE_WIDTH < birdX && !obstaclePassed(i)) {
                score++;
                markObstacleAsPassed(i);
            }
        }
    }

    private boolean checkCollisions() {
        for (int i = 0; i < obstacleX.length; i++) {
            if (birdX < obstacleX[i] + OBSTACLE_WIDTH &&
                birdX + BIRD_SIZE > obstacleX[i] &&
                (birdY < obstacleHeight[i] || birdY + BIRD_SIZE > obstacleHeight[i] + OBSTACLE_GAP)) {
                return true;
            }
        }
        return false;
    }

    private boolean obstaclePassed(int index) {
        return obstacleHeight[index] < 0;
    }

    private void markObstacleAsPassed(int index) {
        obstacleHeight[index] = -1;
    }

    public void renderGame() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw sky
        g.setColor(Color.CYAN);
        g.fillRect(0, 0, WIDTH, HEIGHT);

        // Draw ground
        g.setColor(Color.GREEN);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);

        // Draw bird
        g.setColor(Color.YELLOW);
        g.fillOval(birdX, birdY, BIRD_SIZE, BIRD_SIZE);

        // Draw obstacles
        g.setColor(Color.ORANGE);
        for (int i = 0; i < obstacleX.length; i++) {
            g.fillRect(obstacleX[i], 0, OBSTACLE_WIDTH, obstacleHeight[i]);
            g.fillRect(obstacleX[i], obstacleHeight[i] + OBSTACLE_GAP, OBSTACLE_WIDTH, HEIGHT - GROUND_HEIGHT - obstacleHeight[i] - OBSTACLE_GAP);
        }

        // Draw score
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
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
        gameRunning = false;

        for (int i = 0; i < obstacleX.length; i++) {
            obstacleX[i] = WIDTH + i * (WIDTH / obstacleX.length);
            obstacleHeight[i] = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - OBSTACLE_GAP)) + OBSTACLE_GAP / 2;
        }
    }

    public void runTests() {
        // Simple test to ensure the game starts and runs without crashing
        startGame();
        for (int i = 0; i < 100; i++) {
            updateGame();
            renderGame();
        }
        restartGame();
        System.out.println("Test completed successfully.");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
    }
}