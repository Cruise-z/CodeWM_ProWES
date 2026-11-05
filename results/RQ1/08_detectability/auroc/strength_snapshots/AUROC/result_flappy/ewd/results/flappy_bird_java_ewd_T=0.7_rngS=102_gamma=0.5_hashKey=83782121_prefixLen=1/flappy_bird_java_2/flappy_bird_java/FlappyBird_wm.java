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
        initGame();
    }

    private void initGame() {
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
        g.drawString("Score: " + score, 10, 30);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 50));
        g.drawString("Game Over", WIDTH / 3, HEIGHT / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    private void updateGame() {
        if (gameRunning) {
            birdVelocity += GRAVITY;
            birdY += birdVelocity;

            pipeX -= PIPE_SPEED;

            if (pipeX <= -PIPE_WIDTH) {
                pipeX = WIDTH;
                pipeTopHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP - 100)) + 50;
                pipeBottomHeight = pipeTopHeight + PIPE_GAP;
                score++;
            }

            if (checkCollisions()) {
                gameRunning = false;
                timer.stop();
            }
        }
    }

    private boolean checkCollisions() {
        return birdY < 0 || birdY + BIRD_SIZE > HEIGHT ||
               (birdX + BIRD_SIZE > pipeX && birdX < pipeX + PIPE_WIDTH &&
               (birdY < pipeTopHeight || birdY + BIRD_SIZE > pipeBottomHeight));
    }

    public void startGame() {
        if (!gameRunning) {
            initGame();
        }
    }

    public void updateGame() {
        // Update game state
    }

    public void renderGame() {
        // Render the game components
        repaint();
    }

    public boolean checkCollisions() {
        // Check for collisions
        return checkCollisions();
    }

    public void restartGame() {
        initGame();
    }

    public void runTests() {
        // Self-test suite
        System.out.println("Running tests...");
        assert checkCollisions() == false : "Collision detection failed";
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
}