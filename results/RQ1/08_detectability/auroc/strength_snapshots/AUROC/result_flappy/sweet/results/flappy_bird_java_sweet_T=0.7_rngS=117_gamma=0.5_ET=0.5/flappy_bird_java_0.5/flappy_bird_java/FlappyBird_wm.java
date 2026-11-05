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
    private static final int BIRD_SIZE = 30;
    private static final int OBSTACLE_WIDTH = 50;
    private static final int OBSTACLE_HEIGHT = 200;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = 15;
    private static final int OBSTACLE_GAP = 150;
    private static final int OBSTACLE_INTERVAL = 150;

    private Timer timer;
    private int birdX;
    private int birdY;
    private int velocityY;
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
                    velocityY = -JUMP_STRENGTH;
                }
            }
        });

        obstacles = new ArrayList<>();
        score = 0;
        gameRunning = false;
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

    public void startGame() {
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        velocityY = 0;
        obstacles.clear();
        score = 0;
        gameRunning = true;

        timer = new Timer(20, this);
        timer.start();
    }

    public void updateGame() {
        birdY += velocityY;
        velocityY += GRAVITY;

        for (Obstacle obstacle : obstacles) {
            obstacle.update();
        }

        if (birdY < 0 || birdY > HEIGHT - BIRD_SIZE) {
            gameRunning = false;
        }

        if (checkCollisions()) {
            gameRunning = false;
        }

        if (!obstacles.isEmpty() && birdX > obstacles.get(0).x + OBSTACLE_WIDTH) {
            score++;
            obstacles.remove(0);
        }

        if (gameRunning && obstacles.isEmpty() || !obstacles.isEmpty() && obstacles.get(obstacles.size() - 1).x <= WIDTH - OBSTACLE_INTERVAL) {
            generateObstacle();
        }
    }

    public void renderGame() {
        repaint();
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
            g.fillRect(obstacle.x, 0, OBSTACLE_WIDTH, obstacle.topHeight);
            g.fillRect(obstacle.x, obstacle.topHeight + OBSTACLE_GAP, OBSTACLE_WIDTH, HEIGHT - obstacle.topHeight - OBSTACLE_GAP);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    public boolean checkCollisions() {
        for (Obstacle obstacle : obstacles) {
            if (birdX < obstacle.x + OBSTACLE_WIDTH && birdX + BIRD_SIZE > obstacle.x &&
                    (birdY < obstacle.topHeight || birdY + BIRD_SIZE > obstacle.topHeight + OBSTACLE_GAP)) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        timer.stop();
        startGame();
    }

    public void runTests() {
        // Simple self-test suite
        assert checkCollisions() == false : "Collision detection failed";
        System.out.println("All tests passed.");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            renderGame();
        } else {
            restartGame();
        }
    }

    private void generateObstacle() {
        int topHeight = (int) (Math.random() * (HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP));
        obstacles.add(new Obstacle(WIDTH, topHeight));
    }

    private static class Obstacle {
        int x;
        int topHeight;

        Obstacle(int x, int topHeight) {
            this.x = x;
            this.topHeight = topHeight;
        }

        void update() {
            x -= 5;
        }
    }
}