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
    private static final int BIRD_SIZE = 50;
    private static final int OBSTACLE_WIDTH = 70;
    private static final int OBSTACLE_GAP = 150;
    private static final int OBSTACLE_SPEED = 5;
    private static final int GRAVITY = 2;
    private static final int JUMP_STRENGTH = -20;

    private Timer timer;
    private int birdX;
    private int birdY;
    private int birdVelocity;
    private List<Obstacle> obstacles;
    private int score;
    private boolean gameRunning;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        obstacles = new ArrayList<>();
        score = 0;
        gameRunning = false;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBird(g);
        drawObstacles(g);
        drawGround(g);
        drawScore(g);
        if (!gameRunning) {
            drawGameOver(g);
        }
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(birdX, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawObstacles(Graphics g) {
        g.setColor(Color.GREEN);
        for (Obstacle obstacle : obstacles) {
            g.fillRect(obstacle.getX(), 0, OBSTACLE_WIDTH, obstacle.getTopHeight());
            g.fillRect(obstacle.getX(), obstacle.getBottomHeight(), OBSTACLE_WIDTH, HEIGHT - obstacle.getBottomHeight());
        }
    }

    private void drawGround(Graphics g) {
        g.setColor(Color.ORANGE);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.drawString("Score: " + score, 10, 30);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 50));
        g.drawString("Game Over", WIDTH / 2 - 120, HEIGHT / 2);
        g.drawString("Press Enter to Restart", WIDTH / 2 - 200, HEIGHT / 2 + 50);
    }

    private void updateGame() {
        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        for (Obstacle obstacle : obstacles) {
            obstacle.move();
            if (obstacle.getX() + OBSTACLE_WIDTH < 0) {
                obstacles.remove(obstacle);
                score++;
            }
        }

        if (birdY + BIRD_SIZE > HEIGHT - GROUND_HEIGHT || birdY < 0 || checkCollisions()) {
            gameRunning = false;
        }

        if (obstacles.isEmpty() || obstacles.get(obstacles.size() - 1).getX() < WIDTH - OBSTACLE_WIDTH * 3) {
            addObstacle();
        }
    }

    private void addObstacle() {
        int topHeight = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - OBSTACLE_GAP));
        obstacles.add(new Obstacle(WIDTH, topHeight));
    }

    private boolean checkCollisions() {
        for (Obstacle obstacle : obstacles) {
            if (birdX < obstacle.getX() + OBSTACLE_WIDTH &&
                birdX + BIRD_SIZE > obstacle.getX() &&
                (birdY < obstacle.getTopHeight() || birdY + BIRD_SIZE > obstacle.getBottomHeight())) {
                return true;
            }
        }
        return false;
    }

    private void restartGame() {
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        obstacles.clear();
        score = 0;
        gameRunning = true;
    }

    private void runTests() {
        // Placeholder for tests
        System.out.println("Running tests...");
        // Add test cases here
    }

    public void startGame() {
        timer = new Timer(20, this);
        timer.start();
        restartGame();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
        }
        repaint();
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                birdVelocity = JUMP_STRENGTH;
            } else if (e.getKeyCode() == KeyEvent.VK_ENTER && !gameRunning) {
                restartGame();
            }
        }
    }

    private static class Obstacle {
        private int x;
        private final int topHeight;
        private final int bottomHeight;

        public Obstacle(int x, int topHeight) {
            this.x = x;
            this.topHeight = topHeight;
            this.bottomHeight = topHeight + OBSTACLE_GAP;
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

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.startGame();
        game.runTests(); // Run self-tests
    }
}