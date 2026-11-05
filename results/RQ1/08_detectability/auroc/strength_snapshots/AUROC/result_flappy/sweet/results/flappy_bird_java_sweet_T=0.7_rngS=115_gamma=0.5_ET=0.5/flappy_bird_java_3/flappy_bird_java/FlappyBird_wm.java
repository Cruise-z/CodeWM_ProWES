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
    private static final int OBSTACLE_SPEED = 4;
    private static final int GRAVITY = 2;
    private static final int FLAP_STRENGTH = -20;

    private int score;
    private boolean gameRunning;
    private Timer timer;
    private int birdY;
    private List<Obstacle> obstacles;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        game.startGame();
    }

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    birdY += FLAP_STRENGTH;
                }
            }
        });
        timer = new Timer(20, this);
        obstacles = new ArrayList<>();
        score = 0;
    }

    public void startGame() {
        gameRunning = true;
        birdY = HEIGHT / 2;
        obstacles.clear();
        score = 0;
        timer.start();
    }

    public void updateGame() {
        birdY += GRAVITY;
        for (Obstacle obstacle : obstacles) {
            obstacle.update();
        }
        removePassedObstacles();
        generateNewObstacle();
        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }
    }

    public void renderGame() {
        repaint();
    }

    public void checkCollisions() {
        for (Obstacle obstacle : obstacles) {
            if (obstacle.collidesWith(birdY)) {
                return true;
            }
        }
        return birdY >= HEIGHT - GROUND_HEIGHT || birdY <= 0;
    }

    public void restartGame() {
        startGame();
    }

    public void runTests() {
        // Simple test to ensure the game starts and stops correctly
        startGame();
        if (!gameRunning) {
            System.out.println("Test failed: Game did not start.");
            return;
        }
        timer.stop();
        if (gameRunning) {
            System.out.println("Test failed: Game did not stop.");
            return;
        }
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
        g.fillOval(WIDTH / 4, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawObstacles(Graphics g) {
        for (Obstacle obstacle : obstacles) {
            obstacle.draw(g);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    private void generateNewObstacle() {
        if (obstacles.isEmpty() || obstacles.get(obstacles.size() - 1).getX() < WIDTH - OBSTACLE_WIDTH * 2) {
            int randomHeight = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP)) + OBSTACLE_HEIGHT / 2;
            obstacles.add(new Obstacle(WIDTH, randomHeight));
        }
    }

    private void removePassedObstacles() {
        obstacles.removeIf(obstacle -> obstacle.getX() + OBSTACLE_WIDTH < 0);
        for (Obstacle obstacle : obstacles) {
            if (!obstacle.isCounted() && obstacle.getX() + OBSTACLE_WIDTH < WIDTH / 4) {
                score++;
                obstacle.setCounted(true);
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            renderGame();
        }
    }

    private static class Obstacle {
        private int x;
        private int yTop;
        private boolean counted;

        public Obstacle(int x, int yTop) {
            this.x = x;
            this.yTop = yTop;
            this.counted = false;
        }

        public void update() {
            x -= OBSTACLE_SPEED;
        }

        public void draw(Graphics g) {
            g.setColor(Color.ORANGE);
            g.fillRect(x, 0, OBSTACLE_WIDTH, yTop);
            g.fillRect(x, yTop + OBSTACLE_GAP, OBSTACLE_WIDTH, HEIGHT - GROUND_HEIGHT - yTop - OBSTACLE_GAP);
        }

        public int getX() {
            return x;
        }

        public boolean collidesWith(int birdY) {
            return (x < WIDTH / 4 + BIRD_SIZE && x + OBSTACLE_WIDTH > WIDTH / 4 &&
                    (birdY < yTop || birdY + BIRD_SIZE > yTop + OBSTACLE_GAP));
        }

        public boolean isCounted() {
            return counted;
        }

        public void setCounted(boolean counted) {
            this.counted = counted;
        }
    }
}