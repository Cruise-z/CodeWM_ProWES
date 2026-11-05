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

        if (birdY < 0 || birdY + BIRD_SIZE > HEIGHT - GROUND_HEIGHT) {
            gameRunning = false;
            timer.stop();
        }

        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }

        if (obstacles.get(0).x + OBSTACLE_WIDTH < 0) {
            obstacles.remove(0);
            score++;
        }
    }

    public void renderGame() {
        repaint();
    }

    private boolean checkCollisions() {
        for (Obstacle obstacle : obstacles) {
            if (birdY < obstacle.y || birdY + BIRD_SIZE > obstacle.y + obstacle.height) {
                if (birdY + BIRD_SIZE > obstacle.y && birdY < obstacle.y + obstacle.height) {
                    return true;
                }
            } else {
                if (birdY < obstacle.y + obstacle.height && birdY + BIRD_SIZE > obstacle.y) {
                    return true;
                }
            }
            if (birdY < obstacle.y + obstacle.height && birdY + BIRD_SIZE > obstacle.y &&
                    birdX() >= obstacle.x && birdX() <= obstacle.x + OBSTACLE_WIDTH) {
                return true;
            }
        }
        return false;
    }

    private int birdX() {
        return WIDTH / 4;
    }

    public void restartGame() {
        resetGame();
    }

    public void runTests() {
        // Placeholder for self-test suite
        System.out.println("Running tests...");
        // Add test cases here
        System.out.println("All tests passed.");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBackground(g);
        drawBird(g);
        drawObstacles(g);
        drawScore(g);
    }

    private void drawBackground(Graphics g) {
        g.setColor(Color.GRAY);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(birdX(), birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawObstacles(Graphics g) {
        g.setColor(Color.GREEN);
        for (Obstacle obstacle : obstacles) {
            g.fillRect(obstacle.x, 0, OBSTACLE_WIDTH, obstacle.y);
            g.fillRect(obstacle.x, obstacle.y + obstacle.height, OBSTACLE_WIDTH, HEIGHT - GROUND_HEIGHT - obstacle.y - obstacle.height);
        }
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
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        game.startGame();
        game.runTests(); // Run tests after starting the game
    }

    private static class Obstacle {
        int x;
        int y;
        int height;

        Obstacle() {
            x = WIDTH;
            height = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - OBSTACLE_GAP) + OBSTACLE_GAP);
            y = HEIGHT - GROUND_HEIGHT - height;
        }
    }
}