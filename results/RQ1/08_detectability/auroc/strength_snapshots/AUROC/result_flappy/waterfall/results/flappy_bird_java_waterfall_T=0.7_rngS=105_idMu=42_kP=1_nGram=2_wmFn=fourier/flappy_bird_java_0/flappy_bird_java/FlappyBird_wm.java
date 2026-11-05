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
    private static final int OBSTACLE_SPEED = 3;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = 15;

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private int birdY;
    private List<Obstacle> obstacles;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    birdY -= JUMP_STRENGTH;
                } else if (e.getKeyCode() == KeyEvent.VK_ENTER && !gameRunning) {
                    startGame();
                }
            }
        });

        obstacles = new ArrayList<>();
        birdY = HEIGHT / 2;
        score = 0;
        gameRunning = false;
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

    public void startGame() {
        gameRunning = true;
        birdY = HEIGHT / 2;
        score = 0;
        obstacles.clear();
        timer = new Timer(20, this);
        timer.start();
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

        birdY += GRAVITY;
        for (Obstacle obstacle : obstacles) {
            obstacle.x -= OBSTACLE_SPEED;
        }

        if (obstacles.isEmpty() || obstacles.get(obstacles.size() - 1).x < WIDTH - OBSTACLE_WIDTH * 3) {
            obstacles.add(new Obstacle());
        }

        for (Obstacle obstacle : obstacles) {
            if (birdY <= 0 || birdY >= HEIGHT - GROUND_HEIGHT - BIRD_SIZE || checkCollision(obstacle)) {
                gameRunning = false;
                timer.stop();
                break;
            }

            if (obstacle.x < -OBSTACLE_WIDTH) {
                obstacles.remove(obstacle);
                score++;
                break;
            }
        }
    }

    public void renderGame(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);

        g.setColor(Color.YELLOW);
        g.fillOval((WIDTH - BIRD_SIZE) / 2, birdY, BIRD_SIZE, BIRD_SIZE);

        g.setColor(Color.GRAY);
        for (Obstacle obstacle : obstacles) {
            g.fillRect(obstacle.x, 0, OBSTACLE_WIDTH, obstacle.topHeight);
            g.fillRect(obstacle.x, obstacle.topHeight + OBSTACLE_GAP, OBSTACLE_WIDTH, HEIGHT - GROUND_HEIGHT - obstacle.topHeight - OBSTACLE_GAP);
        }

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);

        if (!gameRunning) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 48));
            g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
            g.drawString("Press Enter to Restart", WIDTH / 2 - 150, HEIGHT / 2 + 50);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
    }

    public boolean checkCollisions(Obstacle obstacle) {
        int birdX = (WIDTH - BIRD_SIZE) / 2;
        return (birdX + BIRD_SIZE > obstacle.x && birdX < obstacle.x + OBSTACLE_WIDTH &&
                (birdY < obstacle.topHeight || birdY + BIRD_SIZE > obstacle.topHeight + OBSTACLE_GAP));
    }

    public void restartGame() {
        startGame();
    }

    public void runTests() {
        // Simple test to ensure the game starts and runs
        startGame();
        assert gameRunning : "Game should be running after startGame()";
        assert score == 0 : "Score should be 0 at game start";

        // Simulate a jump
        birdY -= JUMP_STRENGTH;
        updateGame();
        assert birdY < HEIGHT / 2 : "Bird should have moved up after jumping";

        // Simulate a game over condition
        birdY = HEIGHT - GROUND_HEIGHT - BIRD_SIZE + 1;
        updateGame();
        assert !gameRunning : "Game should be over after bird hits the ground";

        System.out.println("All tests passed.");
    }

    private static class Obstacle {
        int x;
        int topHeight;

        Obstacle() {
            x = WIDTH;
            topHeight = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - OBSTACLE_GAP));
        }
    }
}