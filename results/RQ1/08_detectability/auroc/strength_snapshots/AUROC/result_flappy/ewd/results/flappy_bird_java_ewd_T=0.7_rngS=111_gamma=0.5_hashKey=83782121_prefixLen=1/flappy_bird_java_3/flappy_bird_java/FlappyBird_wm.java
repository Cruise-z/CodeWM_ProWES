import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FlappyBird extends JPanel implements ActionListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -20;
    private static final int OBSTACLE_WIDTH = 70;
    private static final int OBSTACLE_HEIGHT = 150;
    private static final int OBSTACLE_GAP = 150;
    private static final int OBSTACLE_SPEED = 5;

    private Timer timer;
    private int birdX, birdY, birdVelocity;
    private int obstacleX, obstacleHeight;
    private int score;
    private boolean gameRunning;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        initializeGame();
    }

    public void initializeGame() {
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        obstacleX = WIDTH;
        obstacleHeight = (int) (Math.random() * (HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP) + OBSTACLE_HEIGHT);
        score = 0;
        gameRunning = true;
    }

    public void startGame() {
        timer = new Timer(20, this);
        timer.start();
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
        g.fillOval(birdX, birdY, 30, 30);
    }

    private void drawObstacle(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(obstacleX, 0, OBSTACLE_WIDTH, obstacleHeight);
        g.fillRect(obstacleX, obstacleHeight + OBSTACLE_GAP, OBSTACLE_WIDTH, HEIGHT - obstacleHeight - OBSTACLE_GAP);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 25));
        g.drawString("Score: " + score, 10, 30);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    public void updateGame() {
        if (!gameRunning) {
            return;
        }
        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        obstacleX -= OBSTACLE_SPEED;

        if (obstacleX < -OBSTACLE_WIDTH) {
            obstacleX = WIDTH;
            obstacleHeight = (int) (Math.random() * (HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP) + OBSTACLE_HEIGHT);
            score++;
        }

        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }
    }

    public boolean checkCollisions() {
        if (birdY < 0 || birdY + 30 > HEIGHT) {
            return true;
        }
        if (obstacleX <= birdX && birdX <= obstacleX + OBSTACLE_WIDTH) {
            if (birdY <= obstacleHeight || birdY + 30 >= obstacleHeight + OBSTACLE_GAP) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        initializeGame();
        timer.restart();
    }

    public void runTests() {
        // Placeholder for self-test suite
        System.out.println("Running tests...");
        // Add test cases here
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                birdVelocity = JUMP_STRENGTH;
            } else if (e.getKeyCode() == KeyEvent.VK_R && !gameRunning) {
                restartGame();
            }
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.runTests();
        game.startGame();
    }
}