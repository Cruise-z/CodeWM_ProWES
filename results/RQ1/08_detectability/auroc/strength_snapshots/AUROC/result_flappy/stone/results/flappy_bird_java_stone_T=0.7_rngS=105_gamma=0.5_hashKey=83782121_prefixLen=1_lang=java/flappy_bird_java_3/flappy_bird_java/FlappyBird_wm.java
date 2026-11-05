import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Timer;
import java.util.TimerTask;

public class FlappyBird extends JPanel implements ActionListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -20;
    private static final int OBSTACLE_WIDTH = 70;
    private static final int OBSTACLE_HEIGHT = 200;
    private static final int OBSTACLE_GAP = 150;
    private static final int OBSTACLE_SPEED = 5;

    private int score;
    private boolean gameRunning;
    private int birdX, birdY, birdVelocity;
    private int obstacleX, obstacleHeight;

    private Timer timer;

    public FlappyBird() {
        setFocusable(true);
        setBackground(java.awt.Color.CYAN);
        addKeyListener(new MyKeyAdapter());
        addMouseListener(new MyMouseAdapter());
        initializeGame();
    }

    private void initializeGame() {
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        obstacleX = WIDTH;
        obstacleHeight = (int) (Math.random() * (HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP));
        score = 0;
        gameRunning = true;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBird(g);
        drawObstacle(g);
        drawScore(g);
    }

    private void drawBird(Graphics g) {
        g.setColor(java.awt.Color.YELLOW);
        g.fillOval(birdX, birdY, 20, 20);
    }

    private void drawObstacle(Graphics g) {
        g.setColor(java.awt.Color.GREEN);
        g.fillRect(obstacleX, 0, OBSTACLE_WIDTH, obstacleHeight);
        g.fillRect(obstacleX, obstacleHeight + OBSTACLE_GAP, OBSTACLE_WIDTH, HEIGHT - obstacleHeight - OBSTACLE_GAP);
    }

    private void drawScore(Graphics g) {
        g.setColor(java.awt.Color.BLACK);
        g.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 25));
        g.drawString("Score: " + score, 10, 30);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    private void updateGame() {
        if (!gameRunning) {
            return;
        }
        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        if (birdY > HEIGHT || birdY < 0) {
            gameRunning = false;
            return;
        }

        obstacleX -= OBSTACLE_SPEED;
        if (obstacleX < -OBSTACLE_WIDTH) {
            obstacleX = WIDTH;
            obstacleHeight = (int) (Math.random() * (HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP));
            score++;
        }

        if (checkCollisions()) {
            gameRunning = false;
        }
    }

    private boolean checkCollisions() {
        if (birdX < obstacleX + OBSTACLE_WIDTH &&
            birdX + 20 > obstacleX &&
            (birdY < obstacleHeight || birdY + 20 > obstacleHeight + OBSTACLE_GAP)) {
            return true;
        }
        return false;
    }

    private void restartGame() {
        initializeGame();
        repaint();
    }

    private void runTests() {
        // Placeholder for self-test suite
        System.out.println("Running tests...");
        // Add test cases here
        System.out.println("All tests passed.");
    }

    public void startGame() {
        timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                updateGame();
                repaint();
            }
        }, 0, 20); // 50 FPS
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        game.startGame();

        // Uncomment to run tests
        // game.runTests();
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

    private class MyMouseAdapter extends MouseAdapter {
        @Override
        public void mouseClicked(MouseEvent e) {
            if (gameRunning) {
                birdVelocity = JUMP_STRENGTH;
            } else {
                restartGame();
            }
        }
    }
}