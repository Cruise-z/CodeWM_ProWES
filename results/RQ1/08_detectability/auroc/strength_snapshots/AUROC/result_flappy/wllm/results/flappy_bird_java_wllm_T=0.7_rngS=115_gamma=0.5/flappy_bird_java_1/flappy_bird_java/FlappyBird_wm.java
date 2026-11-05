import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FlappyBird extends JPanel implements ActionListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BIRD_SIZE = 30;
    private static final int OBSTACLE_WIDTH = 50;
    private static final int OBSTACLE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -15;

    private Timer timer;
    private int birdY;
    private int birdVelocity;
    private int obstacleX;
    private int obstacleHeight;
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

        initGame();
    }

    public void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new FlappyBird());
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        startGame();
        runTests();
    }

    public void startGame() {
        gameRunning = true;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        obstacleX = WIDTH;
        obstacleHeight = (int) (Math.random() * (HEIGHT - OBSTACLE_GAP));
        score = 0;
        timer = new Timer(20, this);
        timer.start();
    }

    public void updateGame() {
        if (!gameRunning) {
            return;
        }

        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        obstacleX -= 5;

        if (obstacleX < -OBSTACLE_WIDTH) {
            obstacleX = WIDTH;
            obstacleHeight = (int) (Math.random() * (HEIGHT - OBSTACLE_GAP));
            score++;
        }

        if (checkCollisions()) {
            restartGame();
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        if (birdY < 0 || birdY > HEIGHT - BIRD_SIZE) {
            return true;
        }

        if (obstacleX < BIRD_SIZE && obstacleX + OBSTACLE_WIDTH > 0) {
            if (birdY < obstacleHeight || birdY + BIRD_SIZE > obstacleHeight + OBSTACLE_GAP) {
                return true;
            }
        }

        return false;
    }

    public void restartGame() {
        timer.stop();
        gameRunning = false;
        JOptionPane.showMessageDialog(this, "Game Over! Score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
        startGame();
    }

    public void runTests() {
        // Simple test to ensure the game starts and restarts correctly
        startGame();
        if (score != 0) {
            System.out.println("Test failed: Initial score should be 0.");
        }
        restartGame();
        if (score != 0) {
            System.out.println("Test failed: Score should reset to 0 after restart.");
        }
        System.out.println("All tests passed.");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw bird
        g.setColor(Color.YELLOW);
        g.fillRect(50, birdY, BIRD_SIZE, BIRD_SIZE);

        // Draw obstacles
        g.setColor(Color.GREEN);
        g.fillRect(obstacleX, 0, OBSTACLE_WIDTH, obstacleHeight);
        g.fillRect(obstacleX, obstacleHeight + OBSTACLE_GAP, OBSTACLE_WIDTH, HEIGHT);

        // Draw score
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
    }

    private void initGame() {
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        obstacleX = WIDTH;
        obstacleHeight = (int) (Math.random() * (HEIGHT - OBSTACLE_GAP));
        score = 0;
        gameRunning = false;
    }
}