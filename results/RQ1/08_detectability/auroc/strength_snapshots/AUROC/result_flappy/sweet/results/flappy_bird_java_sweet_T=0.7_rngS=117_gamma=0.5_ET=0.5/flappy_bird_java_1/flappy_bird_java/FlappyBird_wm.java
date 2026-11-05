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

        initializeGame();
    }

    private void initializeGame() {
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        velocityY = 0;
        score = 0;
        gameRunning = true;
        obstacles = new ArrayList<>();
        timer = new Timer(20, this);
        timer.start();
    }

    public void startGame() {
        initializeGame();
        repaint();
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

        if (birdY >= HEIGHT - BIRD_SIZE || birdY <= 0 || checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }

        if (obstacles.isEmpty() || obstacles.get(obstacles.size() - 1).getX() < WIDTH - OBSTACLE_INTERVAL) {
            obstacles.add(new Obstacle());
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        for (Obstacle obstacle : obstacles) {
            if (birdX + BIRD_SIZE > obstacle.getX() && birdX < obstacle.getX() + OBSTACLE_WIDTH) {
                if (birdY < obstacle.getY() || birdY + BIRD_SIZE > obstacle.getY() + OBSTACLE_HEIGHT + OBSTACLE_GAP) {
                    return true;
                }
            }
        }
        return false;
    }

    public void restartGame() {
        initializeGame();
        repaint();
    }

    public void runTests() {
        // Placeholder for self-test suite
        System.out.println("Running tests...");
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
        g.fillRect(birdX, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawObstacles(Graphics g) {
        g.setColor(Color.GREEN);
        for (Obstacle obstacle : obstacles) {
            g.fillRect(obstacle.getX(), obstacle.getY(), OBSTACLE_WIDTH, OBSTACLE_HEIGHT);
            g.fillRect(obstacle.getX(), obstacle.getY() + OBSTACLE_HEIGHT + OBSTACLE_GAP, OBSTACLE_WIDTH, HEIGHT - obstacle.getY() - OBSTACLE_HEIGHT - OBSTACLE_GAP);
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

        game.startGame();
        game.runTests();
    }

    private static class Obstacle {
        private int x;
        private int y;

        public Obstacle() {
            x = WIDTH;
            y = (int) (Math.random() * (HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP));
        }

        public void move() {
            x -= 5;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }
    }
}