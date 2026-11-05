import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class FlappyBird extends JPanel implements ActionListener, KeyListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int GROUND_HEIGHT = 100;
    private static final int BIRD_SIZE = 30;
    private static final int OBSTACLE_WIDTH = 70;
    private static final int OBSTACLE_GAP = 150;
    private static final int OBSTACLE_SPEED = 4;
    private static final int GRAVITY = 2;
    private static final int JUMP_STRENGTH = -20;

    private int birdX;
    private int birdY;
    private int birdVelocity;
    private int score;
    private boolean gameRunning;
    private Timer timer;
    private int[] obstacleX;
    private int[] obstacleY;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        addKeyListener(this);
        setFocusable(true);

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
    }

    public void startGame() {
        gameRunning = true;
        timer = new Timer(20, this);
        timer.start();
    }

    public void updateGame() {
        if (!gameRunning) {
            return;
        }

        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        for (int i = 0; i < obstacleX.length; i++) {
            obstacleX[i] -= OBSTACLE_SPEED;

            if (obstacleX[i] < -OBSTACLE_WIDTH) {
                obstacleX[i] = WIDTH;
                obstacleY[i] = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - OBSTACLE_GAP));
                score++;
            }
        }

        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        for (int i = 0; i < obstacleX.length; i++) {
            if (birdX < obstacleX[i] + OBSTACLE_WIDTH &&
                birdX + BIRD_SIZE > obstacleX[i] &&
                birdY < obstacleY[i] + OBSTACLE_GAP ||
                birdY + BIRD_SIZE > obstacleY[i] + OBSTACLE_GAP && birdY < obstacleY[i] + OBSTACLE_GAP + GROUND_HEIGHT ||
                birdY + BIRD_SIZE > HEIGHT - GROUND_HEIGHT || birdY < 0) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        resetGame();
        startGame();
    }

    public void runTests() {
        // Implement test cases here
        System.out.println("Running tests...");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw ground
        g.setColor(Color.GREEN);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);

        // Draw obstacles
        g.setColor(Color.ORANGE);
        for (int i = 0; i < obstacleX.length; i++) {
            g.fillRect(obstacleX[i], 0, OBSTACLE_WIDTH, obstacleY[i]);
            g.fillRect(obstacleX[i], obstacleY[i] + OBSTACLE_GAP, OBSTACLE_WIDTH, HEIGHT - GROUND_HEIGHT - obstacleY[i] - OBSTACLE_GAP);
        }

        // Draw bird
        g.setColor(Color.YELLOW);
        g.fillOval(birdX, birdY, BIRD_SIZE, BIRD_SIZE);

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

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
            birdVelocity = JUMP_STRENGTH;
        } else if (e.getKeyCode() == KeyEvent.VK_R && !gameRunning) {
            restartGame();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}

    private void resetGame() {
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        score = 0;
        obstacleX = new int[5];
        obstacleY = new int[5];

        for (int i = 0; i < obstacleX.length; i++) {
            obstacleX[i] = WIDTH + i * (WIDTH / 4);
            obstacleY[i] = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - OBSTACLE_GAP));
        }
    }
}