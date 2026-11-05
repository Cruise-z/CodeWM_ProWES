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
    private static final int OBSTACLE_WIDTH = 70;
    private static final int OBSTACLE_HEIGHT = 300;
    private static final int OBSTACLE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -20;
    private static final int OBSTACLE_SPEED = 5;

    private Timer timer;
    private int birdX;
    private int birdY;
    private int score;
    private boolean gameRunning;
    private int[] obstacleX;
    private int[] obstacleYTop;
    private int[] obstacleYBottom;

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

        initializeGame();
    }

    private void initializeGame() {
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        score = 0;
        gameRunning = true;
        obstacleX = new int[3];
        obstacleYTop = new int[3];
        obstacleYBottom = new int[3];

        for (int i = 0; i < 3; i++) {
            obstacleX[i] = WIDTH + i * (WIDTH / 3);
            obstacleYTop[i] = (int) (Math.random() * (HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP));
            obstacleYBottom[i] = obstacleYTop[i] + OBSTACLE_HEIGHT + OBSTACLE_GAP;
        }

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
    }

    private void drawBackground(Graphics g) {
        g.setColor(Color.CYAN);
        g.fillRect(0, 0, WIDTH, HEIGHT);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(birdX, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawObstacles(Graphics g) {
        g.setColor(Color.GREEN);
        for (int i = 0; i < 3; i++) {
            g.fillRect(obstacleX[i], 0, OBSTACLE_WIDTH, obstacleYTop[i]);
            g.fillRect(obstacleX[i], obstacleYBottom[i], OBSTACLE_WIDTH, HEIGHT - obstacleYBottom[i]);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            repaint();
        }
    }

    private void updateGame() {
        birdY += GRAVITY;

        for (int i = 0; i < 3; i++) {
            obstacleX[i] -= OBSTACLE_SPEED;
            if (obstacleX[i] < -OBSTACLE_WIDTH) {
                obstacleX[i] = WIDTH;
                obstacleYTop[i] = (int) (Math.random() * (HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP));
                obstacleYBottom[i] = obstacleYTop[i] + OBSTACLE_HEIGHT + OBSTACLE_GAP;
                score++;
            }
        }

        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }
    }

    private boolean checkCollisions() {
        for (int i = 0; i < 3; i++) {
            if (birdX < obstacleX[i] + OBSTACLE_WIDTH &&
                birdX + BIRD_SIZE > obstacleX[i] &&
                (birdY < obstacleYTop[i] || birdY + BIRD_SIZE > obstacleYBottom[i])) {
                return true;
            }
        }
        return birdY < 0 || birdY + BIRD_SIZE > HEIGHT;
    }

    private void restartGame() {
        initializeGame();
    }

    private void runTests() {
        // Self-test suite can be implemented here
        System.out.println("Running tests...");
        // Example test: Check initial bird position
        if (birdX == WIDTH / 4 && birdY == HEIGHT / 2) {
            System.out.println("Test passed: Initial bird position");
        } else {
            System.out.println("Test failed: Initial bird position");
        }
        // Add more tests as needed
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.runTests();
    }
}