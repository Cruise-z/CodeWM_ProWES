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
    private static final int BIRD_SIZE = 40;
    private static final int OBSTACLE_WIDTH = 70;
    private static final int OBSTACLE_HEIGHT = 200;
    private static final int GRAVITY = 2;
    private static final int FLAP_STRENGTH = 20;
    private static final int OBSTACLE_GAP = 150;
    private static final int OBSTACLE_INTERVAL = 150;

    private Timer timer;
    private int birdX;
    private int birdY;
    private int velocityY;
    private int score;
    private boolean gameRunning;
    private List<Obstacle> obstacles;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    velocityY = -FLAP_STRENGTH;
                }
            }
        });

        startGame();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.runTests();
    }

    public void startGame() {
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        velocityY = 0;
        score = 0;
        gameRunning = true;
        obstacles = new ArrayList<>();
        timer = new Timer(20, this);
        timer.start();
    }

    public void updateGame() {
        if (!gameRunning) {
            return;
        }

        birdY += velocityY;
        velocityY += GRAVITY;

        for (Obstacle obstacle : obstacles) {
            obstacle.move();
        }

        if (birdY > HEIGHT - BIRD_SIZE || birdY < 0) {
            gameRunning = false;
        }

        if (obstacles.isEmpty() || obstacles.get(obstacles.size() - 1).getX() < WIDTH - OBSTACLE_INTERVAL) {
            obstacles.add(new Obstacle(WIDTH));
        }

        checkCollisions();
    }

    public void renderGame() {
        repaint();
    }

    public void checkCollisions() {
        for (Obstacle obstacle : obstacles) {
            if (birdX + BIRD_SIZE > obstacle.getX() &&
                birdX < obstacle.getX() + OBSTACLE_WIDTH &&
                (birdY < obstacle.getTopHeight() || birdY + BIRD_SIZE > obstacle.getBottomHeight())) {
                gameRunning = false;
            }
        }

        for (Obstacle obstacle : obstacles) {
            if (obstacle.getX() + OBSTACLE_WIDTH < birdX) {
                score++;
                obstacles.remove(obstacle);
                break;
            }
        }
    }

    public void restartGame() {
        timer.stop();
        startGame();
    }

    public void runTests() {
        // Simple test to ensure the game starts correctly
        startGame();
        assert birdX == WIDTH / 4 : "Bird X position incorrect at start";
        assert birdY == HEIGHT / 2 : "Bird Y position incorrect at start";
        assert velocityY == 0 : "Initial velocity incorrect";
        assert score == 0 : "Score not reset";
        assert gameRunning : "Game not running after start";

        // Test obstacle generation
        updateGame();
        assert !obstacles.isEmpty() : "No obstacles generated";

        // Test collision detection
        Obstacle obstacle = obstacles.get(0);
        birdY = obstacle.getTopHeight() - BIRD_SIZE / 2;
        checkCollisions();
        assert !gameRunning : "Collision not detected";

        System.out.println("All tests passed.");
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
        g.fillOval(birdX, birdY, BIRD_SIZE, BIRD_SIZE);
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
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 20);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
    }

    private static class Obstacle {
        private int x;
        private int topHeight;
        private int bottomHeight;

        public Obstacle(int x) {
            this.x = x;
            int gapPosition = (int) (Math.random() * (HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP)) + OBSTACLE_HEIGHT;
            this.topHeight = gapPosition - OBSTACLE_HEIGHT;
            this.bottomHeight = gapPosition + OBSTACLE_GAP;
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

        public void move() {
            x -= 5;
        }
    }
}