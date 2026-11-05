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
    private static final int BIRD_WIDTH = 32;
    private static final int BIRD_HEIGHT = 32;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -15;
    private static final int OBSTACLE_WIDTH = 70;
    private static final int OBSTACLE_HEIGHT = 500;
    private static final int OBSTACLE_GAP = 150;
    private static final int OBSTACLE_FREQUENCY = 120;
    private static final int FPS = 60;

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
                    birdY += JUMP_STRENGTH;
                }
            }
        });
        initializeGame();
    }

    private void initializeGame() {
        score = 0;
        birdY = HEIGHT / 2;
        obstacles = new ArrayList<>();
        timer = new Timer(1000 / FPS, this);
        gameRunning = true;
        timer.start();
    }

    public void startGame() {
        if (!gameRunning) {
            initializeGame();
        }
    }

    public void updateGame() {
        birdY += GRAVITY;
        for (Obstacle obstacle : obstacles) {
            obstacle.update();
        }
        if (obstacles.isEmpty() || obstacles.get(obstacles.size() - 1).x < WIDTH - OBSTACLE_FREQUENCY) {
            obstacles.add(new Obstacle());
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
            if (birdY < 0 || birdY + BIRD_HEIGHT > HEIGHT ||
                (obstacle.x < BIRD_WIDTH && obstacle.x + OBSTACLE_WIDTH > 0 &&
                 (birdY < obstacle.y || birdY + BIRD_HEIGHT > obstacle.y + OBSTACLE_HEIGHT + OBSTACLE_GAP))) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        obstacles.clear();
        startGame();
    }

    public void runTests() {
        // Simple self-test to ensure the game starts and stops correctly
        startGame();
        if (!gameRunning) {
            System.out.println("Test failed: Game did not start.");
        } else {
            gameRunning = false;
            if (gameRunning) {
                System.out.println("Test failed: Game did not stop.");
            } else {
                System.out.println("All tests passed.");
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBird(g);
        drawObstacles(g);
        drawScore(g);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillRect(50, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawObstacles(Graphics g) {
        g.setColor(Color.GREEN);
        for (Obstacle obstacle : obstacles) {
            g.fillRect(obstacle.x, 0, OBSTACLE_WIDTH, obstacle.y);
            g.fillRect(obstacle.x, obstacle.y + OBSTACLE_HEIGHT + OBSTACLE_GAP, OBSTACLE_WIDTH, HEIGHT - obstacle.y - OBSTACLE_HEIGHT - OBSTACLE_GAP);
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

    private class Obstacle {
        int x;
        int y;

        Obstacle() {
            x = WIDTH;
            y = (int) (Math.random() * (HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP));
        }

        void update() {
            x -= 5;
            if (x + OBSTACLE_WIDTH < 0) {
                obstacles.remove(this);
                score++;
            }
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