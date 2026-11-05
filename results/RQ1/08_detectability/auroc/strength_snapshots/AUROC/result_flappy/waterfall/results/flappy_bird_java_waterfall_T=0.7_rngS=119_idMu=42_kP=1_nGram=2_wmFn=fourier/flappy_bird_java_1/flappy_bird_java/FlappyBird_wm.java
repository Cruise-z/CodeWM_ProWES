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
    private static final int GAP = 150;
    private static final int OBSTACLE_WIDTH = 50;
    private static final int OBSTACLE_SPEED = 5;
    private static final int GRAVITY = 2;
    private static final int JUMP_STRENGTH = -20;

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private int birdY;
    private List<Rectangle> obstacles;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        birdY = HEIGHT / 2;
        obstacles = new ArrayList<>();
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    birdY += JUMP_STRENGTH;
                }
            }
        });
        setFocusable(true);
        startGame();
    }

    public void startGame() {
        score = 0;
        gameRunning = true;
        birdY = HEIGHT / 2;
        obstacles.clear();
        timer = new Timer(20, this);
        timer.start();
    }

    public void updateGame() {
        if (!gameRunning) {
            return;
        }

        birdY += GRAVITY;

        for (Rectangle obstacle : obstacles) {
            obstacle.x -= OBSTACLE_SPEED;
        }

        if (obstacles.isEmpty() || obstacles.get(obstacles.size() - 1).x < WIDTH - 200) {
            int obstacleHeight = (int) (Math.random() * (HEIGHT - GAP - 50)) + 25;
            obstacles.add(new Rectangle(WIDTH, 0, OBSTACLE_WIDTH, obstacleHeight));
            obstacles.add(new Rectangle(WIDTH, obstacleHeight + GAP, OBSTACLE_WIDTH, HEIGHT - obstacleHeight - GAP));
        }

        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }

        if (obstacles.get(0).x + OBSTACLE_WIDTH < 0) {
            obstacles.remove(0);
            obstacles.remove(0);
            score++;
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        if (birdY <= 0 || birdY >= HEIGHT - BIRD_SIZE) {
            return true;
        }

        for (Rectangle obstacle : obstacles) {
            if (obstacle.intersects(birdY, birdY + BIRD_SIZE, BIRD_SIZE, BIRD_SIZE)) {
                return true;
            }
        }

        return false;
    }

    public void restartGame() {
        startGame();
    }

    public void runTests() {
        // Simple self-test suite
        assert !gameRunning : "Game should not be running initially";
        startGame();
        assert gameRunning : "Game should be running after startGame()";
        assert score == 0 : "Score should be zero at start";

        birdY = HEIGHT - BIRD_SIZE;
        updateGame();
        assert !gameRunning : "Game should stop when bird hits the ground";

        System.out.println("All tests passed.");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.YELLOW);
        g.fillRect(0, birdY, BIRD_SIZE, BIRD_SIZE);

        g.setColor(Color.GREEN);
        for (Rectangle obstacle : obstacles) {
            g.fillRect(obstacle.x, obstacle.y, obstacle.width, obstacle.height);
        }

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 20);

        if (!gameRunning) {
            g.setFont(new Font("Arial", Font.BOLD, 50));
            g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
        }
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
        frame.setVisible(true);
        flappyBird.runTests();
    }
}