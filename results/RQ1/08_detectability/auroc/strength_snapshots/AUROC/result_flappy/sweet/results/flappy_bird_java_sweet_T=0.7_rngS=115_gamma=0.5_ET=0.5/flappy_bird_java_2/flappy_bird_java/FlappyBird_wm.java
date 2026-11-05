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
    private static final int OBSTACLE_HEIGHT = 400;
    private static final int OBSTACLE_GAP = 150;
    private static final int OBSTACLE_SPEED = 5;

    private int score;
    private boolean gameRunning;
    private Timer timer;
    private int birdX, birdY;
    private int birdVelocity;
    private List<Obstacle> obstacles;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        initGame();
    }

    private void initGame() {
        score = 0;
        gameRunning = true;
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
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
        if (!gameRunning) {
            drawGameOver(g);
        }
    }

    private void drawBackground(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(birdX, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawObstacles(Graphics g) {
        g.setColor(Color.ORANGE);
        for (Obstacle obstacle : obstacles) {
            g.fillRect(obstacle.getX(), obstacle.getYTop(), OBSTACLE_WIDTH, OBSTACLE_HEIGHT);
            g.fillRect(obstacle.getX(), obstacle.getYBottom(), OBSTACLE_WIDTH, OBSTACLE_HEIGHT);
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
        g.drawString("Game Over", WIDTH / 2 - 120, HEIGHT / 2);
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
        birdVelocity += 2;
        birdY += birdVelocity;

        for (Obstacle obstacle : obstacles) {
            obstacle.move();
        }

        if (birdY >= HEIGHT - GROUND_HEIGHT - BIRD_SIZE || birdY <= 0) {
            gameRunning = false;
        }

        for (Obstacle obstacle : obstacles) {
            if (checkCollision(obstacle)) {
                gameRunning = false;
                break;
            }
            if (obstacle.getX() < -OBSTACLE_WIDTH) {
                obstacles.remove(obstacle);
                obstacles.add(new Obstacle(WIDTH));
                score++;
                break;
            }
        }
    }

    private boolean checkCollision(Obstacle obstacle) {
        Rectangle birdRect = new Rectangle(birdX, birdY, BIRD_SIZE, BIRD_SIZE);
        Rectangle topRect = new Rectangle(obstacle.getX(), obstacle.getYTop(), OBSTACLE_WIDTH, OBSTACLE_HEIGHT);
        Rectangle bottomRect = new Rectangle(obstacle.getX(), obstacle.getYBottom(), OBSTACLE_WIDTH, OBSTACLE_HEIGHT);

        return birdRect.intersects(topRect) || birdRect.intersects(bottomRect);
    }

    private void restartGame() {
        timer.stop();
        initGame();
        timer.start();
    }

    private void runTests() {
        // Simple test to check if the bird can move vertically
        initGame();
        birdVelocity = -10;
        updateGame();
        assert birdY == HEIGHT / 2 - 10 : "Bird did not move up correctly";

        // Simple test to check if the bird falls due to gravity
        birdVelocity = 0;
        updateGame();
        assert birdY == HEIGHT / 2 - 10 + 2 : "Bird did not fall correctly";

        System.out.println("All tests passed.");
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.runTests(); // Run tests after the game window is initialized
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                birdVelocity = -15;
            }
            if (e.getKeyCode() == KeyEvent.VK_R && !gameRunning) {
                restartGame();
            }
        }
    }

    private static class Obstacle {
        private int x;
        private int yTop;
        private int yBottom;

        public Obstacle(int x) {
            this.x = x;
            this.yTop = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP));
            this.yBottom = yTop + OBSTACLE_HEIGHT + OBSTACLE_GAP;
        }

        public int getX() {
            return x;
        }

        public int getYTop() {
            return yTop;
        }

        public int getYBottom() {
            return yBottom;
        }

        public void move() {
            x -= OBSTACLE_SPEED;
        }
    }
}