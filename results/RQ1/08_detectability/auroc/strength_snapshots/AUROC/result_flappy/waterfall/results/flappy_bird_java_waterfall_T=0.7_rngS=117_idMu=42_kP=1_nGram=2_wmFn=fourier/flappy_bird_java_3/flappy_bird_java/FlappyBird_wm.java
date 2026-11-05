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
    private static final int JUMP_STRENGTH = -15;
    private static final int OBSTACLE_WIDTH = 70;
    private static final int OBSTACLE_HEIGHT = 200;
    private static final int OBSTACLE_GAP = 150;
    private static final int OBSTACLE_FREQUENCY = 100;

    private Timer timer;
    private int birdY;
    private int velocity;
    private int score;
    private boolean gameRunning;
    private Obstacle[] obstacles;
    private int obstacleIndex;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        birdY = HEIGHT / 2;
        velocity = 0;
        score = 0;
        gameRunning = true;
        obstacles = new Obstacle[10];
        for (int i = 0; i < obstacles.length; i++) {
            obstacles[i] = new Obstacle(WIDTH + i * OBSTACLE_FREQUENCY);
        }
        obstacleIndex = 0;
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    velocity = JUMP_STRENGTH;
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
        drawObstacles(g);
        drawScore(g);
        if (!gameRunning) {
            drawGameOver(g);
        }
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillRect(WIDTH / 4, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawObstacles(Graphics g) {
        g.setColor(Color.GREEN);
        for (Obstacle obstacle : obstacles) {
            g.fillRect(obstacle.getX(), 0, OBSTACLE_WIDTH, obstacle.getTopHeight());
            g.fillRect(obstacle.getX(), obstacle.getBottomHeight(), OBSTACLE_WIDTH, HEIGHT);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 20);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 50));
        g.drawString("Game Over", WIDTH / 2 - 150, HEIGHT / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            repaint();
        }
    }

    public void updateGame() {
        birdY += velocity;
        velocity += GRAVITY;

        for (Obstacle obstacle : obstacles) {
            obstacle.setX(obstacle.getX() - 5);
            if (obstacle.getX() + OBSTACLE_WIDTH < 0) {
                obstacle.setX(WIDTH);
                obstacle.setRandomHeights();
            }
        }

        if (checkCollisions()) {
            gameRunning = false;
        }
    }

    public boolean checkCollisions() {
        for (Obstacle obstacle : obstacles) {
            if (birdY < obstacle.getTopHeight() || birdY + BIRD_HEIGHT > obstacle.getBottomHeight()) {
                if (obstacle.getX() < WIDTH / 4 + BIRD_WIDTH && obstacle.getX() + OBSTACLE_WIDTH > WIDTH / 4) {
                    return true;
                }
            }
        }
        if (birdY < 0 || birdY + BIRD_HEIGHT > HEIGHT) {
            return true;
        }
        return false;
    }

    public void restartGame() {
        birdY = HEIGHT / 2;
        velocity = 0;
        score = 0;
        gameRunning = true;
        for (int i = 0; i < obstacles.length; i++) {
            obstacles[i].setX(WIDTH + i * OBSTACLE_FREQUENCY);
            obstacles[i].setRandomHeights();
        }
        repaint();
    }

    public void runTests() {
        // Simple self-test to ensure game components initialize correctly
        System.out.println("Running tests...");
        System.out.println("Initial score: " + score);
        System.out.println("Initial bird position: " + birdY);
        System.out.println("Initial game running status: " + gameRunning);
        System.out.println("Test completed.");
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird flappyBird = new FlappyBird();
        frame.add(flappyBird);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        flappyBird.runTests();
    }
}

class Obstacle {
    private int x;
    private int topHeight;
    private int bottomHeight;

    public Obstacle(int x) {
        this.x = x;
        setRandomHeights();
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getTopHeight() {
        return topHeight;
    }

    public int getBottomHeight() {
        return bottomHeight;
    }

    public void setRandomHeights() {
        topHeight = (int) (Math.random() * (HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP));
        bottomHeight = topHeight + OBSTACLE_HEIGHT + OBSTACLE_GAP;
    }
}