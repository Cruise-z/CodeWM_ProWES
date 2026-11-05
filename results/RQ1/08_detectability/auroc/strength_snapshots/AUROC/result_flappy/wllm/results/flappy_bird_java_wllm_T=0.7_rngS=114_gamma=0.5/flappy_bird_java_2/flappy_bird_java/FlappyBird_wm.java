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
    private static final int OBSTACLE_SPEED = 4;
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

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.startGame();
        game.runTests();
    }

    public void startGame() {
        timer = new Timer(20, this);
        timer.start();
        gameRunning = true;
    }

    public void updateGame() {
        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        for (Obstacle obstacle : obstacles) {
            obstacle.move();
        }

        removePassedObstacles();
        generateNewObstacles();
        checkCollisions();
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        if (birdY >= HEIGHT - GROUND_HEIGHT || birdY <= 0) {
            gameOver();
            return true;
        }

        for (Obstacle obstacle : obstacles) {
            if (birdY + BIRD_SIZE > obstacle.getYBottom() || birdY < obstacle.getYTop()) {
                if (birdXCollision(obstacle)) {
                    gameOver();
                    return true;
                }
            } else if (!obstacle.getScored()) {
                score++;
                obstacle.setScored(true);
            }
        }
        return false;
    }

    public void restartGame() {
        resetGame();
        startGame();
    }

    public void runTests() {
        // Simple test cases can be added here
        System.out.println("Running tests...");
        assert true : "Dummy test passed";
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
            g.setColor(Color.ORANGE);
            g.fillRect(obstacle.getX(), 0, OBSTACLE_WIDTH, obstacle.getYTop());
            g.fillRect(obstacle.getX(), obstacle.getYBottom(), OBSTACLE_WIDTH, HEIGHT);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    private void resetGame() {
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        obstacles = new ArrayList<>();
        score = 0;
    }

    private void generateNewObstacles() {
        Obstacle lastObstacle = obstacles.isEmpty() ? null : obstacles.get(obstacles.size() - 1);
        if (lastObstacle == null || lastObstacle.getX() < WIDTH - OBSTACLE_WIDTH * 2) {
            int yTop = (int) (Math.random() * (HEIGHT - OBSTACLE_GAP - GROUND_HEIGHT)) + 50;
            obstacles.add(new Obstacle(WIDTH, yTop));
        }
    }

    private void removePassedObstacles() {
        obstacles.removeIf(obstacle -> obstacle.getX() < -OBSTACLE_WIDTH);
    }

    private boolean birdXCollision(Obstacle obstacle) {
        return WIDTH / 4 < obstacle.getX() + OBSTACLE_WIDTH && WIDTH / 4 + BIRD_SIZE > obstacle.getX();
    }

    private void gameOver() {
        timer.stop();
        gameRunning = false;
        JOptionPane.showMessageDialog(this, "Game Over! Your Score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
        restartGame();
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
        private final int yTop;
        private final int yBottom;
        private boolean scored;

        public Obstacle(int x, int yTop) {
            this.x = x;
            this.yTop = yTop;
            this.yBottom = yTop + OBSTACLE_GAP;
            this.scored = false;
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

        public boolean getScored() {
            return scored;
        }

        public void setScored(boolean scored) {
            this.scored = scored;
        }

        public void move() {
            x -= OBSTACLE_SPEED;
        }
    }
}