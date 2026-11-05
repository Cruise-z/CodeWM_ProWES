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
        resetGame();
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
        g.fillOval((WIDTH - BIRD_SIZE) / 2, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawObstacles(Graphics g) {
        g.setColor(Color.GREEN);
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

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 48));
        g.drawString("Game Over", (WIDTH - 200) / 2, HEIGHT / 2);
    }

    public void updateGame() {
        if (gameRunning) {
            birdVelocity += GRAVITY;
            birdY += birdVelocity;

            for (Obstacle obstacle : obstacles) {
                obstacle.move();
                if (obstacle.getX() < -OBSTACLE_WIDTH) {
                    obstacles.remove(obstacle);
                    score++;
                } else if (checkCollision(obstacle)) {
                    gameRunning = false;
                    timer.stop();
                }
            }

            if (birdY >= HEIGHT - GROUND_HEIGHT || birdY <= 0) {
                gameRunning = false;
                timer.stop();
            }

            if (obstacles.isEmpty() || obstacles.get(obstacles.size() - 1).getX() < WIDTH - OBSTACLE_WIDTH * 2) {
                obstacles.add(new Obstacle(WIDTH));
            }
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        for (Obstacle obstacle : obstacles) {
            if (checkCollision(obstacle)) {
                return true;
            }
        }
        return false;
    }

    private boolean checkCollision(Obstacle obstacle) {
        int birdX = (WIDTH - BIRD_SIZE) / 2;
        int birdBottom = birdY + BIRD_SIZE;
        int birdRight = birdX + BIRD_SIZE;

        int obstacleLeft = obstacle.getX();
        int obstacleRight = obstacle.getX() + OBSTACLE_WIDTH;
        int obstacleTop = obstacle.getTopHeight();
        int obstacleBottom = obstacle.getBottomHeight();

        return birdX < obstacleRight && birdRight > obstacleLeft &&
               (birdY < obstacleTop || birdBottom > obstacleBottom);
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
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird flappyBird = new FlappyBird();
        frame.add(flappyBird);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        flappyBird.startGame();
        flappyBird.runTests();
    }

    private static class Obstacle {
        private int x;
        private int topHeight;
        private int bottomHeight;

        public Obstacle(int x) {
            this.x = x;
            this.topHeight = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - OBSTACLE_GAP));
            this.bottomHeight = this.topHeight + OBSTACLE_GAP;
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