import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FlappyBird extends JPanel implements ActionListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BIRD_WIDTH = 30;
    private static final int BIRD_HEIGHT = 30;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -15;
    private static final int OBSTACLE_WIDTH = 70;
    private static final int OBSTACLE_HEIGHT = 200;
    private static final int OBSTACLE_GAP = 150;
    private static final int OBSTACLE_SPEED = 5;
    private static final int REFRESH_RATE = 20;

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private int birdY;
    private int birdVelocity;
    private int obstacleX;
    private int obstacleYTop;
    private int obstacleYBottom;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                    birdVelocity = JUMP_STRENGTH;
                }
            }
        });
        initGame();
    }

    private void initGame() {
        score = 0;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        obstacleX = WIDTH;
        obstacleYTop = (int) (Math.random() * (HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP));
        obstacleYBottom = obstacleYTop + OBSTACLE_HEIGHT + OBSTACLE_GAP;
        gameRunning = true;
        timer = new Timer(REFRESH_RATE, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBird(g);
        drawObstacle(g);
        drawScore(g);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillRect(WIDTH / 2 - BIRD_WIDTH / 2, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawObstacle(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(obstacleX, 0, OBSTACLE_WIDTH, obstacleYTop);
        g.fillRect(obstacleX, obstacleYBottom, OBSTACLE_WIDTH, HEIGHT - obstacleYBottom);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 20);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            repaint();
        }
    }

    private void updateGame() {
        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        if (birdY < 0 || birdY > HEIGHT - BIRD_HEIGHT) {
            gameRunning = false;
        }

        obstacleX -= OBSTACLE_SPEED;
        if (obstacleX + OBSTACLE_WIDTH < 0) {
            obstacleX = WIDTH;
            obstacleYTop = (int) (Math.random() * (HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP));
            obstacleYBottom = obstacleYTop + OBSTACLE_HEIGHT + OBSTACLE_GAP;
            score++;
        }

        if (checkCollisions()) {
            gameRunning = false;
        }
    }

    private boolean checkCollisions() {
        return (obstacleX < WIDTH / 2 + BIRD_WIDTH / 2 && obstacleX + OBSTACLE_WIDTH > WIDTH / 2 - BIRD_WIDTH / 2 &&
                (birdY < obstacleYTop + OBSTACLE_HEIGHT || birdY + BIRD_HEIGHT > obstacleYBottom));
    }

    private void restartGame() {
        timer.stop();
        initGame();
    }

    private void runTests() {
        // Self-test suite can be implemented here if necessary
    }

    public void startGame() {
        JFrame frame = new JFrame("Flappy Bird");
        frame.add(this);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FlappyBird flappyBird = new FlappyBird();
            flappyBird.startGame();
        });
    }
}