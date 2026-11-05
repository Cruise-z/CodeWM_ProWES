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
    private static final int BIRD_SIZE = 40;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 2;
    private static final int FLAP_STRENGTH = -20;

    private int birdX;
    private int birdY;
    private int birdVelocity;
    private int pipeX;
    private int pipeHeight;
    private int score;
    private boolean gameRunning;
    private Timer timer;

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

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(game);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.startGame();
        game.runTests(); // Run tests after the game starts
    }

    public void startGame() {
        resetGame();
        timer = new Timer(20, this);
        timer.start();
    }

    public void updateGame() {
        if (gameRunning) {
            birdVelocity += GRAVITY;
            birdY += birdVelocity;

            pipeX -= 5;

            if (pipeX < -PIPE_WIDTH) {
                pipeX = WIDTH;
                pipeHeight = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - PIPE_GAP)) + PIPE_GAP / 2;
                score++;
            }

            if (checkCollisions()) {
                gameRunning = false;
                timer.stop();
            }
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        return birdY >= HEIGHT - GROUND_HEIGHT || birdY <= 0 ||
               (birdX + BIRD_SIZE > pipeX && birdX < pipeX + PIPE_WIDTH &&
               (birdY < pipeHeight || birdY + BIRD_SIZE > pipeHeight + PIPE_GAP));
    }

    public void restartGame() {
        resetGame();
        timer.start();
    }

    public void runTests() {
        // Simple test cases to verify game mechanics
        System.out.println("Running tests...");

        // Test collision detection
        birdX = 0;
        birdY = 0;
        pipeX = 0;
        pipeHeight = 0;
        System.out.println("Test 1 (Expected: true): " + checkCollisions());

        birdX = 0;
        birdY = HEIGHT - GROUND_HEIGHT - BIRD_SIZE;
        System.out.println("Test 2 (Expected: true): " + checkCollisions());

        birdX = 0;
        birdY = PIPE_HEIGHT + PIPE_GAP / 2;
        System.out.println("Test 3 (Expected: false): " + checkCollisions());

        System.out.println("Tests completed.");
    }

    private void resetGame() {
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        pipeX = WIDTH;
        pipeHeight = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - PIPE_GAP)) + PIPE_GAP / 2;
        score = 0;
        gameRunning = true;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw ground
        g.setColor(Color.ORANGE);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);

        // Draw bird
        g.setColor(Color.YELLOW);
        g.fillOval(birdX, birdY, BIRD_SIZE, BIRD_SIZE);

        // Draw pipes
        g.setColor(Color.GREEN);
        g.fillRect(pipeX, 0, PIPE_WIDTH, pipeHeight);
        g.fillRect(pipeX, pipeHeight + PIPE_GAP, PIPE_WIDTH, HEIGHT - pipeHeight - PIPE_GAP);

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
            birdVelocity = FLAP_STRENGTH;
        } else if (e.getKeyCode() == KeyEvent.VK_R && !gameRunning) {
            restartGame();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Not used
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }
}