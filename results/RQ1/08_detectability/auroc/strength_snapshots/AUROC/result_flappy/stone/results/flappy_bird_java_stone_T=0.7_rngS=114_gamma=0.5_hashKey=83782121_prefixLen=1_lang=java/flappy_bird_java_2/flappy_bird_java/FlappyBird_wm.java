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
    private static final int OBSTACLE_HEIGHT = 500;
    private static final int OBSTACLE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -20;
    private static final int OBSTACLE_SPEED = 5;

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private int birdY;
    private List<Obstacle> obstacles;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        initializeGame();
    }

    private void initializeGame() {
        birdY = HEIGHT / 2;
        score = 0;
        gameRunning = true;
        obstacles = new ArrayList<>();
        obstacles.add(new Obstacle(WIDTH));
        timer = new Timer(20, this);
        timer.start();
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
        g.fillOval(WIDTH / 4, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawObstacles(Graphics g) {
        g.setColor(Color.ORANGE);
        for (Obstacle obstacle : obstacles) {
            g.fillRect(obstacle.getX(), 0, OBSTACLE_WIDTH, obstacle.getTopHeight());
            g.fillRect(obstacle.getX(), obstacle.getBottomHeight(), OBSTACLE_WIDTH, OBSTACLE_HEIGHT);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    private void updateGame() {
        if (!gameRunning) {
            return;
        }
        birdY += GRAVITY;
        moveObstacles();
        checkCollisions();
        removePassedObstacles();
    }

    private void moveObstacles() {
        for (Obstacle obstacle : obstacles) {
            obstacle.move();
        }
    }

    private void checkCollisions() {
        if (birdY >= HEIGHT - GROUND_HEIGHT || birdY <= 0) {
            gameRunning = false;
            timer.stop();
            return;
        }
        for (Obstacle obstacle : obstacles) {
            if (obstacle.collidesWith(birdY)) {
                gameRunning = false;
                timer.stop();
                return;
            }
        }
    }

    private void removePassedObstacles() {
        obstacles.removeIf(obstacle -> obstacle.getX() + OBSTACLE_WIDTH < 0);
    }

    private void restartGame() {
        initializeGame();
        repaint();
    }

    private void runTests() {
        // Placeholder for self-test suite
        System.out.println("Running tests...");
        // Add test cases here
    }

    public void startGame() {
        if (!gameRunning) {
            restartGame();
        }
    }

    public void updateGame() {
        // Game update logic handled in actionPerformed
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        // Collision detection logic handled in actionPerformed
        return !gameRunning;
    }

    public void restartGame() {
        initializeGame();
    }

    public void runTests() {
        // Placeholder for self-test suite
        System.out.println("Running tests...");
        // Add test cases here
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                birdY += FLAP_STRENGTH;
            } else if (e.getKeyCode() == KeyEvent.VK_R && !gameRunning) {
                restartGame();
            }
        }
    }

    private static class Obstacle {
        private int x;
        private int topHeight;
        private int bottomHeight;

        public Obstacle(int x) {
            this.x = x;
            int gapPosition = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - OBSTACLE_GAP));
            this.topHeight = gapPosition;
            this.bottomHeight = gapPosition + OBSTACLE_GAP;
        }

        public void move() {
            x -= OBSTACLE_SPEED;
        }

        public boolean collidesWith(int birdY) {
            return x < WIDTH / 4 + BIRD_SIZE && x + OBSTACLE_WIDTH > WIDTH / 4 &&
                    (birdY < topHeight || birdY + BIRD_SIZE > bottomHeight);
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

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        game.runTests(); // Run self-tests
    }
}