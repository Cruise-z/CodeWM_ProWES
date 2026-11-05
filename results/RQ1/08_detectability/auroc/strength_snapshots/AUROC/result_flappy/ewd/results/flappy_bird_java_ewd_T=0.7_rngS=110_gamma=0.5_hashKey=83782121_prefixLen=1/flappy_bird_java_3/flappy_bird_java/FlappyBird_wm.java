import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FlappyBird {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -20;
    private static final int BIRD_SIZE = 30;
    private static final int PIPE_SPEED = 5;

    private JFrame frame;
    private Timer timer;
    private int score;
    private boolean gameRunning;
    private int birdY;
    private int birdVelocity;
    private int pipeX;
    private int pipeY;

    public FlappyBird() {
        initializeGame();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(FlappyBird::new);
    }

    private void initializeGame() {
        frame = new JFrame("Flappy Bird");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(WIDTH, HEIGHT);
        frame.setResizable(false);
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    birdVelocity = FLAP_STRENGTH;
                }
            }
        });
        frame.setVisible(true);

        birdY = HEIGHT / 2;
        birdVelocity = 0;
        pipeX = WIDTH;
        pipeY = (int) (Math.random() * (HEIGHT - PIPE_GAP));

        timer = new Timer(20, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                renderGame();
                if (checkCollisions()) {
                    timer.stop();
                    restartGame();
                }
            }
        });
    }

    public void startGame() {
        score = 0;
        gameRunning = true;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        pipeX = WIDTH;
        pipeY = (int) (Math.random() * (HEIGHT - PIPE_GAP));
        timer.start();
    }

    private void updateGame() {
        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        if (birdY < 0) {
            birdY = 0;
            birdVelocity = 0;
        }

        pipeX -= PIPE_SPEED;

        if (pipeX < -PIPE_WIDTH) {
            pipeX = WIDTH;
            pipeY = (int) (Math.random() * (HEIGHT - PIPE_GAP));
            score++;
        }
    }

    private void renderGame() {
        frame.getGraphics().clearRect(0, 0, WIDTH, HEIGHT);

        // Draw bird
        frame.getGraphics().setColor(Color.YELLOW);
        frame.getGraphics().fillOval(50, birdY, BIRD_SIZE, BIRD_SIZE);

        // Draw pipes
        frame.getGraphics().setColor(Color.GREEN);
        frame.getGraphics().fillRect(pipeX, 0, PIPE_WIDTH, pipeY);
        frame.getGraphics().fillRect(pipeX, pipeY + PIPE_GAP, PIPE_WIDTH, HEIGHT);

        // Draw score
        frame.getGraphics().setColor(Color.BLACK);
        frame.getGraphics().setFont(new Font("Arial", Font.BOLD, 24));
        frame.getGraphics().drawString("Score: " + score, 10, 30);
    }

    private boolean checkCollisions() {
        if (birdY + BIRD_SIZE > HEIGHT || birdY < 0) {
            return true;
        }
        if (pipeX <= 50 + BIRD_SIZE && pipeX + PIPE_WIDTH >= 50) {
            if (birdY <= pipeY || birdY + BIRD_SIZE >= pipeY + PIPE_GAP) {
                return true;
            }
        }
        return false;
    }

    private void restartGame() {
        JOptionPane.showMessageDialog(frame, "Game Over! Score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
        startGame();
    }

    public void runTests() {
        // Placeholder for self-test suite
        System.out.println("Running tests...");
        // Add test cases here
    }
}