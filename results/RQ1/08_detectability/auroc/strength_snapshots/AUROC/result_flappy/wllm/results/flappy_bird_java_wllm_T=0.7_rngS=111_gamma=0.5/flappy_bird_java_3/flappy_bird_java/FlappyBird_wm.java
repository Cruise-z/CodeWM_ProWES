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
    private static final int BIRD_SIZE = 50;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 2;
    private static final int FLAP_STRENGTH = -20;
    private static final int PIPE_SPEED = 4;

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
        timer = new Timer(20, this);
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
        timer.start();
    }

    public void updateGame() {
        if (!gameRunning) return;

        // Update bird position
        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        // Check for ground collision
        if (birdY >= HEIGHT - GROUND_HEIGHT - BIRD_SIZE) {
            gameRunning = false;
            return;
        }

        // Update pipe position
        pipeX -= PIPE_SPEED;

        // Check for pipe collision
        if (checkCollisions()) {
            gameRunning = false;
            return;
        }

        // Generate new pipe if off screen
        if (pipeX < -PIPE_WIDTH) {
            pipeX = WIDTH;
            pipeHeight = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - PIPE_GAP));
            score++;
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        // Check bird collision with pipe
        if (pipeX < birdX + BIRD_SIZE && pipeX + PIPE_WIDTH > birdX) {
            if (birdY < pipeHeight || birdY + BIRD_SIZE > pipeHeight + PIPE_GAP) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        resetGame();
        timer.restart();
    }

    public void runTests() {
        // Placeholder for self-test suite
        System.out.println("Running tests...");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw sky background
        g.setColor(Color.CYAN);
        g.fillRect(0, 0, WIDTH, HEIGHT);

        // Draw ground
        g.setColor(Color.GREEN);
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
        if (gameRunning) {
            updateGame();
            renderGame();
        } else {
            timer.stop();
        }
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
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}

    private void resetGame() {
        birdY = (HEIGHT - BIRD_SIZE) / 2;
        birdVelocity = 0;
        pipeX = WIDTH;
        pipeHeight = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - PIPE_GAP));
        score = 0;
    }
}