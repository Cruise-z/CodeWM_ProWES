import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FlappyBird extends JPanel implements ActionListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BIRD_WIDTH = 50;
    private static final int BIRD_HEIGHT = 50;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -15;
    private static final int OBSTACLE_WIDTH = 70;
    private static final int OBSTACLE_HEIGHT = 200;
    private static final int OBSTACLE_GAP = 150;
    private static final int OBSTACLE_FREQUENCY = 100;

    private Timer timer;
    private int birdY;
    private int velocity;
    private int score;
    private boolean gameRunning;
    private int[] obstacleX;
    private int[] obstacleYTop;
    private int[] obstacleYBottom;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        birdY = HEIGHT / 2;
        velocity = 0;
        score = 0;
        gameRunning = true;
        obstacleX = new int[WIDTH / OBSTACLE_FREQUENCY];
        obstacleYTop = new int[obstacleX.length];
        obstacleYBottom = new int[obstacleX.length];
        initObstacles();
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    velocity = JUMP_STRENGTH;
                }
            }
        });
        setFocusable(true);
        timer = new Timer(20, this);
        timer.start();
    }

    private void initObstacles() {
        for (int i = 0; i < obstacleX.length; i++) {
            obstacleX[i] = WIDTH + i * OBSTACLE_FREQUENCY;
            obstacleYTop[i] = (int) (Math.random() * (HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP));
            obstacleYBottom[i] = obstacleYTop[i] + OBSTACLE_HEIGHT + OBSTACLE_GAP;
        }
    }

    public static void main(String[] args) {
        FlappyBird flappyBird = new FlappyBird();
        JFrame frame = new JFrame("Flappy Bird Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(flappyBird);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        flappyBird.startGame();
    }

    public void startGame() {
        birdY = HEIGHT / 2;
        velocity = 0;
        score = 0;
        gameRunning = true;
        initObstacles();
        timer.start();
    }

    public void updateGame() {
        if (!gameRunning) return;
        birdY += velocity;
        velocity += GRAVITY;

        for (int i = 0; i < obstacleX.length; i++) {
            obstacleX[i] -= 5;
            if (obstacleX[i] < -OBSTACLE_WIDTH) {
                obstacleX[i] = WIDTH;
                obstacleYTop[i] = (int) (Math.random() * (HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP));
                obstacleYBottom[i] = obstacleYTop[i] + OBSTACLE_HEIGHT + OBSTACLE_GAP;
            }
        }

        if (checkCollisions()) {
            gameRunning = false;
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        for (int i = 0; i < obstacleX.length; i++) {
            if (birdY < 0 || birdY > HEIGHT - BIRD_HEIGHT ||
                (obstacleX[i] < BIRD_WIDTH && obstacleX[i] + OBSTACLE_WIDTH > 0 &&
                 (birdY < obstacleYTop[i] || birdY + BIRD_HEIGHT > obstacleYBottom[i]))) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        if (!gameRunning) {
            startGame();
        }
    }

    public void runTests() {
        // Self-test suite can be implemented here if necessary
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
        g.fillRect(50, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawObstacles(Graphics g) {
        g.setColor(Color.GREEN);
        for (int i = 0; i < obstacleX.length; i++) {
            g.fillRect(obstacleX[i], 0, OBSTACLE_WIDTH, obstacleYTop[i]);
            g.fillRect(obstacleX[i], obstacleYBottom[i], OBSTACLE_WIDTH, HEIGHT - obstacleYBottom[i]);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, WIDTH - 150, 30);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            score++;
        }
        renderGame();
    }
}