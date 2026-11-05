import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FlappyBird extends JPanel implements ActionListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BIRD_SIZE = 50;
    private static final int GAP = 150;
    private static final int OBSTACLE_WIDTH = 75;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -20;

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private int birdY;
    private int obstacleX;
    private int obstacleY;
    private int velocityY;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        birdY = HEIGHT / 2;
        obstacleX = WIDTH;
        obstacleY = HEIGHT / 2;
        velocityY = 0;
        score = 0;
        gameRunning = true;

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    velocityY = JUMP_STRENGTH;
                }
            }
        });
        setFocusable(true);
        startGame();
    }

    public void startGame() {
        timer = new Timer(20, this);
        timer.start();
    }

    public void updateGame() {
        if (!gameRunning) {
            return;
        }

        birdY += velocityY;
        velocityY += GRAVITY;

        if (obstacleX < -OBSTACLE_WIDTH) {
            obstacleX = WIDTH;
            obstacleY = (int) (Math.random() * (HEIGHT - GAP));
            score++;
        } else {
            obstacleX -= 5;
        }

        if (checkCollisions()) {
            gameRunning = false;
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        if (birdY < 0 || birdY > HEIGHT - BIRD_SIZE) {
            return true;
        }
        if (obstacleX < BIRD_SIZE && obstacleX > 0) {
            if (birdY < obstacleY || birdY > obstacleY + GAP) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        birdY = HEIGHT / 2;
        obstacleX = WIDTH;
        obstacleY = HEIGHT / 2;
        velocityY = 0;
        score = 0;
        gameRunning = true;
    }

    public void runTests() {
        // Simple self-test to ensure the game components are initialized correctly
        System.out.println("Running tests...");
        System.out.println("Initial score: " + score);
        System.out.println("Initial bird position: " + birdY);
        System.out.println("Initial obstacle position: (" + obstacleX + ", " + obstacleY + ")");
        System.out.println("Tests completed.");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBackground(g);
        drawBird(g);
        drawObstacle(g);
        drawScore(g);
    }

    private void drawBackground(Graphics g) {
        g.setColor(Color.CYAN);
        g.fillRect(0, 0, WIDTH, HEIGHT);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillRect(WIDTH / 4, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawObstacle(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(obstacleX, 0, OBSTACLE_WIDTH, obstacleY);
        g.fillRect(obstacleX, obstacleY + GAP, OBSTACLE_WIDTH, HEIGHT);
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
        FlappyBird flappyBird = new FlappyBird();
        frame.add(flappyBird);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        flappyBird.runTests();
    }
}