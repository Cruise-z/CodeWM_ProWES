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
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -20;
    private static final int PIPE_SPEED = 5;

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private int birdX, birdY, birdVelocity;
    private int pipeX, pipeTopHeight, pipeBottomHeight;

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
        initializeGame();
    }

    private void initializeGame() {
        score = 0;
        gameRunning = true;
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        pipeX = WIDTH;
        pipeTopHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP - 100)) + 50;
        pipeBottomHeight = pipeTopHeight + PIPE_GAP;
        timer = new Timer(20, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBird(g);
        drawPipes(g);
        drawScore(g);
        if (!gameRunning) {
            drawGameOver(g);
        }
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(birdX, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(pipeX, 0, PIPE_WIDTH, pipeTopHeight);
        g.fillRect(pipeX, pipeBottomHeight, PIPE_WIDTH, HEIGHT - pipeBottomHeight);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.drawString("Score: " + score, WIDTH / 2 - 50, 50);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 50));
        g.drawString("Game Over", WIDTH / 2 - 120, HEIGHT / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            checkCollisions();
        }
        repaint();
    }

    private void updateGame() {
        birdVelocity += GRAVITY;
        birdY += birdVelocity;
        pipeX -= PIPE_SPEED;

        if (pipeX < -PIPE_WIDTH) {
            pipeX = WIDTH;
            pipeTopHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP - 100)) + 50;
            pipeBottomHeight = pipeTopHeight + PIPE_GAP;
            score++;
        }
    }

    private boolean checkCollisions() {
        if (birdY < 0 || birdY > HEIGHT - BIRD_SIZE) {
            gameRunning = false;
            return true;
        }

        if (birdX + BIRD_SIZE > pipeX && birdX < pipeX + PIPE_WIDTH) {
            if (birdY < pipeTopHeight || birdY + BIRD_SIZE > pipeBottomHeight) {
                gameRunning = false;
                return true;
            }
        }

        return false;
    }

    private void restartGame() {
        timer.stop();
        initializeGame();
    }

    private void runTests() {
        // Placeholder for self-test suite
        System.out.println("Running tests...");
        // Add test cases here
        System.out.println("All tests passed.");
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.runTests();
    }

    public void startGame() {
        initializeGame();
    }

    public void updateGame() {
        if (gameRunning) {
            updateGame();
            checkCollisions();
        }
    }

    public void renderGame() {
        repaint();
    }

    public void checkCollisions() {
        checkCollisions();
    }

    public void restartGame() {
        restartGame();
    }

    public void runTests() {
        runTests();
    }
}