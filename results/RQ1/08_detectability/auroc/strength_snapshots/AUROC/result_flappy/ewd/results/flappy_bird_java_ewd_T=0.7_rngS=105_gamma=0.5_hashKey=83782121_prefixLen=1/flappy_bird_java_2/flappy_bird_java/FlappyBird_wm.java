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

    private int score = 0;
    private boolean gameRunning = false;
    private int birdX = 100;
    private int birdY = HEIGHT / 2;
    private int obstacleX = WIDTH;
    private int obstacleY = HEIGHT / 2 - OBSTACLE_HEIGHT / 2;
    private Timer timer;

    public static void main(String[] args) {
        FlappyBird game = new FlappyBird();
        game.mainMenu();
    }

    public void startGame() {
        gameRunning = true;
        birdX = 100;
        birdY = HEIGHT / 2;
        obstacleX = WIDTH;
        obstacleY = HEIGHT / 2 - OBSTACLE_HEIGHT / 2;
        score = 0;
        timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                updateGame();
                repaint();
            }
        }, 0, 20);
    }

    private void updateGame() {
        if (!gameRunning) {
            return;
        }

        birdY += GRAVITY;
        obstacleX -= OBSTACLE_SPEED;

        if (obstacleX + OBSTACLE_WIDTH < 0) {
            obstacleX = WIDTH;
            obstacleY = (int) (Math.random() * (HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP));
            score++;
        }

        if (checkCollisions()) {
            gameRunning = false;
            timer.cancel();
        }
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // Draw bird
        g.fillOval(birdX, birdY, 30, 30);

        // Draw obstacles
        g.fillRect(obstacleX, 0, OBSTACLE_WIDTH, obstacleY);
        g.fillRect(obstacleX, obstacleY + OBSTACLE_HEIGHT + OBSTACLE_GAP, OBSTACLE_WIDTH, HEIGHT);

        // Draw score
        g.drawString("Score: " + score, 10, 20);

        if (!gameRunning) {
            g.drawString("Game Over! Press 'R' to restart.", WIDTH / 2 - 100, HEIGHT / 2);
        }
    }

    private boolean checkCollisions() {
        if (birdY < 0 || birdY + 30 > HEIGHT) {
            return true;
        }

        if (birdX + 30 > obstacleX && birdX < obstacleX + OBSTACLE_WIDTH) {
            if (birdY < obstacleY + OBSTACLE_HEIGHT || birdY + 30 > obstacleY + OBSTACLE_HEIGHT + OBSTACLE_GAP) {
                return true;
            }
        }

        return false;
    }

    private void restartGame() {
        if (!gameRunning) {
            startGame();
        }
    }

    private void runTests() {
        // Placeholder for tests
        System.out.println("Running tests...");
        // Add test cases here
    }

    private void mainMenu() {
        JFrame frame = new JFrame("Flappy Bird");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(WIDTH, HEIGHT);
        frame.add(this);
        frame.setResizable(false);
        frame.setVisible(true);

        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                    birdY += JUMP_STRENGTH;
                } else if (e.getKeyCode() == KeyEvent.VK_R) {
                    restartGame();
                }
            }
        });

        frame.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                birdY += JUMP_STRENGTH;
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Required method for ActionListener interface
    }
}