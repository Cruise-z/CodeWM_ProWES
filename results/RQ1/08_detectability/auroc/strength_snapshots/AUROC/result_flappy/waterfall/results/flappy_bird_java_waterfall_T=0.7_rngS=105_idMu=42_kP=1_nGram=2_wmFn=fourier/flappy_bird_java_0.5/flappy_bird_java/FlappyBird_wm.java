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
    private static final int BIRD_WIDTH = 40;
    private static final int BIRD_HEIGHT = 30;
    private static final int OBSTACLE_WIDTH = 70;
    private static final int OBSTACLE_HEIGHT = 200;
    private static final int OBSTACLE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -15;

    private Timer timer;
    private int birdY;
    private int birdVelocity;
    private List<Rectangle> obstacles;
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
                    birdVelocity = FLAP_STRENGTH;
                }
            }
        });

        birdY = HEIGHT / 2;
        birdVelocity = 0;
        obstacles = new ArrayList<>();
        score = 0;
        gameRunning = true;

        timer = new Timer(20, this);
        timer.start();
    }

    public void startGame() {
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        obstacles.clear();
        score = 0;
        gameRunning = true;
        timer.start();
    }

    public void updateGame() {
        if (!gameRunning) {
            return;
        }

        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        for (Rectangle obstacle : obstacles) {
            obstacle.x -= 5;
        }

        if (obstacles.isEmpty() || obstacles.get(obstacles.size() - 1).x < WIDTH - 200) {
            addObstacle();
        }

        removeOffScreenObstacles();

        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        for (Rectangle obstacle : obstacles) {
            if (obstacle.intersects(new Rectangle(50, birdY, BIRD_WIDTH, BIRD_HEIGHT))) {
                return true;
            }
        }

        return birdY < 0 || birdY > HEIGHT - BIRD_HEIGHT;
    }

    public void restartGame() {
        startGame();
    }

    public void runTests() {
        // Self-test suite can be implemented here
        System.out.println("Running tests...");
        // Example test: Check initial state
        assert birdY == HEIGHT / 2 : "Initial bird position is incorrect";
        assert birdVelocity == 0 : "Initial bird velocity is incorrect";
        assert obstacles.isEmpty() : "Obstacles list should be empty at start";
        assert score == 0 : "Score should be zero at start";
        assert gameRunning : "Game should be running at start";

        System.out.println("All tests passed.");
    }

    private void addObstacle() {
        int yTop = (int) (Math.random() * (HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP));
        obstacles.add(new Rectangle(WIDTH, yTop, OBSTACLE_WIDTH, OBSTACLE_HEIGHT));
        obstacles.add(new Rectangle(WIDTH, yTop + OBSTACLE_HEIGHT + OBSTACLE_GAP, OBSTACLE_WIDTH, HEIGHT - yTop - OBSTACLE_HEIGHT - OBSTACLE_GAP));
        score++;
    }

    private void removeOffScreenObstacles() {
        obstacles.removeIf(rectangle -> rectangle.x < -OBSTACLE_WIDTH);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw bird
        g.setColor(Color.YELLOW);
        g.fillRect(50, birdY, BIRD_WIDTH, BIRD_HEIGHT);

        // Draw obstacles
        g.setColor(Color.GREEN);
        for (Rectangle obstacle : obstacles) {
            g.fillRect(obstacle.x, obstacle.y, obstacle.width, obstacle.height);
        }

        // Draw score
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, WIDTH - 150, 50);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.runTests(); // Run tests after setup
    }
}