import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

public class FlappyBird extends JPanel implements ActionListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int GROUND_HEIGHT = 100;
    private static final int BIRD_SIZE = 30;
    private static final int OBSTACLE_WIDTH = 70;
    private static final int OBSTACLE_GAP = 150;
    private static final int OBSTACLE_SPEED = 5;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -15;

    private Timer timer;
    private int birdY;
    private int birdVelocity;
    private List<Obstacle> obstacles;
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
    }

    private void resetGame() {
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        obstacles = new ArrayList<>();
        score = 0;
        gameRunning = true;
        timer = new Timer(20, this);
        timer.start();
    }

    public void startGame() {
        if (!gameRunning) {
            resetGame();
        }
    }

    public void updateGame() {
        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        for (Obstacle obstacle : obstacles) {
            obstacle.x -= OBSTACLE_SPEED;
        }

        if (obstacles.isEmpty() || obstacles.get(obstacles.size() - 1).x < WIDTH - OBSTACLE_WIDTH - OBSTACLE_GAP) {
            obstacles.add(new Obstacle());
        }

        if (birdY > HEIGHT - GROUND_HEIGHT || birdY < 0) {
            gameRunning = false;
            timer.stop();
        }

        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        for (Obstacle obstacle : obstacles) {
            if (birdY < obstacle.y || birdY + BIRD_SIZE > obstacle.y + obstacle.height) {
                if (birdX() >= obstacle.x && birdX() <= obstacle.x + OBSTACLE_WIDTH) {
                    return true;
                }
            } else {
                if (birdX() >= obstacle.x && birdX() <= obstacle.x + OBSTACLE_WIDTH) {
                    return true;
                }
            }
            if (birdX() == obstacle.x + OBSTACLE_WIDTH) {
                score++;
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
        // Placeholder for self-test suite
        System.out.println("Running tests...");
        // Add test cases here
        System.out.println("Tests completed.");
    }

    private int birdX() {
        return WIDTH / 2 - BIRD_SIZE / 2;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBird(g);
        drawObstacles(g);
        drawGround(g);
        drawScore(g);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(birdX(), birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawObstacles(Graphics g) {
        g.setColor(Color.GREEN);
        for (Obstacle obstacle : obstacles) {
            g.fillRect(obstacle.x, 0, OBSTACLE_WIDTH, obstacle.y);
            g.fillRect(obstacle.x, obstacle.y + obstacle.height, OBSTACLE_WIDTH, HEIGHT - obstacle.y - obstacle.height);
        }
    }

    private void drawGround(Graphics g) {
        g.setColor(Color.ORANGE);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            renderGame();
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird flappyBird = new FlappyBird();
        frame.add(flappyBird);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        flappyBird.startGame();
        flappyBird.runTests();
    }

    private static class Obstacle {
        int x;
        int y;
        int height;

        Obstacle() {
            x = WIDTH;
            height = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - OBSTACLE_GAP)) + OBSTACLE_GAP / 2;
            y = height - OBSTACLE_GAP;
        }
    }
}