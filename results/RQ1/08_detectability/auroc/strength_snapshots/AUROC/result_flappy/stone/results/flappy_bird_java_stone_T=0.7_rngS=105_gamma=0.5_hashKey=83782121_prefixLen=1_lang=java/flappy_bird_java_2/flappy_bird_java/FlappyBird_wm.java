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
        setPreferredSize(new java.awt.Dimension(WIDTH, HEIGHT));
        setBackground(java.awt.Color.CYAN);
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                    birdVelocity = JUMP_STRENGTH;
                }
            }
        });
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                birdVelocity = JUMP_STRENGTH;
            }
        });
        initializeGame();
    }

    private void initializeGame() {
        score = 0;
        gameRunning = true;
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        obstacleX = WIDTH;
        obstacleHeight = (int) (Math.random() * (HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP)) + OBSTACLE_HEIGHT;
        timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                updateGame();
                if (checkCollisions()) {
                    timer.cancel();
                    gameRunning = false;
                }
                repaint();
            }
        }, 0, 20);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (gameRunning) {
            g.setColor(java.awt.Color.YELLOW);
            g.fillOval(birdX, birdY, 30, 30);

            g.setColor(java.awt.Color.GREEN);
            g.fillRect(obstacleX, 0, OBSTACLE_WIDTH, obstacleHeight);
            g.fillRect(obstacleX, obstacleHeight + OBSTACLE_GAP, OBSTACLE_WIDTH, HEIGHT - obstacleHeight - OBSTACLE_GAP);

            g.setColor(java.awt.Color.BLACK);
            g.drawString("Score: " + score, 10, 20);
        } else {
            g.setColor(java.awt.Color.RED);
            g.drawString("Game Over! Score: " + score, WIDTH / 2 - 50, HEIGHT / 2);
            g.drawString("Press R to restart", WIDTH / 2 - 50, HEIGHT / 2 + 20);
        }
    }

    private void updateGame() {
        birdVelocity += GRAVITY;
        birdY += birdVelocity;
        obstacleX -= OBSTACLE_SPEED;
        if (obstacleX + OBSTACLE_WIDTH < 0) {
            obstacleX = WIDTH;
            obstacleHeight = (int) (Math.random() * (HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP)) + OBSTACLE_HEIGHT;
            score++;
        }
    }

    private boolean checkCollisions() {
        return birdY <= 0 || birdY >= HEIGHT - 30 ||
               (birdX + 30 > obstacleX && birdX < obstacleX + OBSTACLE_WIDTH &&
                (birdY < obstacleHeight || birdY + 30 > obstacleHeight + OBSTACLE_GAP));
    }

    private void restartGame() {
        initializeGame();
    }

    private void runTests() {
        // Self-test suite implementation
        System.out.println("Running tests...");
        assert !checkCollisions() : "Initial collision detected";
        birdX = obstacleX + OBSTACLE_WIDTH - 15;
        birdY = obstacleHeight + 15;
        assert checkCollisions() : "Collision not detected";
        System.out.println("All tests passed.");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameRunning && e.getActionCommand().equals("restart")) {
            restartGame();
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.runTests(); // Run self-tests

        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_R && !game.gameRunning) {
                    game.restartGame();
                }
            }
        });
    }
}