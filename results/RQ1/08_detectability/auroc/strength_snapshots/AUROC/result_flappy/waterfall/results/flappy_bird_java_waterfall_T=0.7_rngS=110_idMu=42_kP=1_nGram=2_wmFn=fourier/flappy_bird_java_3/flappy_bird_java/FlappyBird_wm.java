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
    private static final int JUMP_STRENGTH = -20;
    private static final int OBSTACLE_WIDTH = 70;
    private static final int OBSTACLE_HEIGHT = 200;
    private static final int OBSTACLE_GAP = 150;
    private static final int OBSTACLE_FREQUENCY = 100;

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
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        obstacleX = WIDTH;
        obstacleYTop = generateObstacleHeight();
        obstacleYBottom = obstacleYTop + OBSTACLE_HEIGHT + OBSTACLE_GAP;
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    birdVelocity = JUMP_STRENGTH;
                }
            }
        });
        setFocusable(true);
    }

    public void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird flappyBird = new FlappyBird();
        frame.add(flappyBird);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        flappyBird.startGame();
        flappyBird.runTests();
    }

    public void startGame() {
        score = 0;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        obstacleX = WIDTH;
        obstacleYTop = generateObstacleHeight();
        obstacleYBottom = obstacleYTop + OBSTACLE_HEIGHT + OBSTACLE_GAP;
        gameRunning = true;
        timer = new Timer(20, this);
        timer.start();
    }

    public void updateGame() {
        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        if (obstacleX <= -OBSTACLE_WIDTH) {
            obstacleX = WIDTH;
            obstacleYTop = generateObstacleHeight();
            obstacleYBottom = obstacleYTop + OBSTACLE_HEIGHT + OBSTACLE_GAP;
            score++;
        } else {
            obstacleX -= 5;
        }

        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
            restartGame();
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        if (birdY < 0 || birdY > HEIGHT - BIRD_HEIGHT) {
            return true;
        }
        if (obstacleX <= BIRD_WIDTH && obstacleX >= 0) {
            if (birdY < obstacleYTop + OBSTACLE_HEIGHT || birdY + BIRD_HEIGHT > obstacleYBottom) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        JOptionPane.showMessageDialog(this, "Game Over! Your score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
        startGame();
    }

    public void runTests() {
        // Self-test suite can be implemented here if necessary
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
        g.fillRect(50, birdY, BIRD_WIDTH, BIRD_HEIGHT);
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

    private int generateObstacleHeight() {
        return (int) (Math.random() * (HEIGHT - OBSTACLE_HEIGHT - OBSTACLE_GAP));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            renderGame();
        }
    }
}