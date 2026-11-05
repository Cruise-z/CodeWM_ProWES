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
    private static final int GRAVITY = 2;
    private static final int JUMP_STRENGTH = -20;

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

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        game.startGame();
        game.runTests();
    }

    public void startGame() {
        gameRunning = true;
        timer = new Timer(20, this);
        timer.start();
    }

    public void updateGame() {
        if (!gameRunning) {
            return;
        }

        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        for (Obstacle obstacle : obstacles) {
            obstacle.move();
            if (obstacle.getX() + OBSTACLE_WIDTH < 0) {
                obstacles.remove(obstacle);
                score++;
            }
        }

        if (birdY >= HEIGHT - GROUND_HEIGHT || birdY <= 0 || checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }

        if (Math.random() < 0.02) {
            obstacles.add(new Obstacle(WIDTH));
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        for (Obstacle obstacle : obstacles) {
            if (birdY < obstacle.getTopHeight() || birdY + BIRD_SIZE > obstacle.getBottomHeight()) {
                if (birdX() >= obstacle.getX() && birdX() <= obstacle.getX() + OBSTACLE_WIDTH) {
                    return true;
                }
            }
        }
        return false;
    }

    public void restartGame() {
        resetGame();
        startGame();
    }

    public void runTests() {
        // Simple test to check initial state
        assert score == 0 : "Score should be zero at the start.";
        assert !gameRunning : "Game should not be running at the start.";

        // Test obstacle movement
        obstacles.add(new Obstacle(WIDTH));
        int initialX = obstacles.get(0).getX();
        updateGame();
        assert obstacles.get(0).getX() < initialX : "Obstacle should move to the left.";

        // Test collision detection
        birdY = obstacles.get(0).getTopHeight() - BIRD_SIZE;
        assert checkCollisions() : "Collision should be detected when bird hits top of obstacle.";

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
        g.setColor(Color.GREEN);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(birdX(), birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawObstacles(Graphics g) {
        g.setColor(Color.ORANGE);
        for (Obstacle obstacle : obstacles) {
            g.fillRect(obstacle.getX(), 0, OBSTACLE_WIDTH, obstacle.getTopHeight());
            g.fillRect(obstacle.getX(), obstacle.getBottomHeight(), OBSTACLE_WIDTH, HEIGHT - obstacle.getBottomHeight());
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    private int birdX() {
        return WIDTH / 4;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
    }

    private void resetGame() {
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        obstacles = new ArrayList<>();
        score = 0;
    }

    private static class Obstacle {
        private int x;
        private int topHeight;
        private int bottomHeight;

        public Obstacle(int x) {
            this.x = x;
            int gapPosition = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - OBSTACLE_GAP)) + OBSTACLE_GAP / 2;
            this.topHeight = gapPosition - OBSTACLE_GAP / 2;
            this.bottomHeight = gapPosition + OBSTACLE_GAP / 2;
        }

        public void move() {
            x -= OBSTACLE_SPEED;
        }

        public int getX() {
            return x;
        }

        public int getTopHeight() {
            return topHeight;
        }

        public int getBottomHeight() {
            return bottomHeight;
        }
    }
}