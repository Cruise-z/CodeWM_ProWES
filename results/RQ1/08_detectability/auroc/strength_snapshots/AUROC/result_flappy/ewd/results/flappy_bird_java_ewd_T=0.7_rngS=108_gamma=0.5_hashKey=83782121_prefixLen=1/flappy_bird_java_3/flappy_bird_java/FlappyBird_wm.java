import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FlappyBird {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BIRD_SIZE = 50;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -20;

    private JFrame frame;
    private Timer timer;
    private int birdX, birdY, birdVelocity;
    private int pipeX, pipeY;
    private int score;
    private boolean gameRunning;

    public FlappyBird() {
        frame = new JFrame("Flappy Bird");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(WIDTH, HEIGHT);
        frame.setLayout(null);
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    birdVelocity = JUMP_STRENGTH;
                }
            }
        });
        frame.setVisible(true);

        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        pipeX = WIDTH;
        pipeY = HEIGHT / 2;
        score = 0;
        gameRunning = true;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(FlappyBird::new);
    }

    public void startGame() {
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
        timer.start();
    }

    private void updateGame() {
        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        if (birdY < 0) {
            birdY = 0;
            birdVelocity = 0;
        }

        pipeX -= 5;
        if (pipeX < -PIPE_WIDTH) {
            pipeX = WIDTH;
            pipeY = (int) (Math.random() * (HEIGHT - PIPE_GAP));
            score++;
        }
    }

    private void renderGame() {
        frame.getGraphics().clearRect(0, 0, WIDTH, HEIGHT);

        // Draw bird
        frame.getGraphics().fillOval(birdX, birdY, BIRD_SIZE, BIRD_SIZE);

        // Draw pipes
        frame.getGraphics().fillRect(pipeX, 0, PIPE_WIDTH, pipeY);
        frame.getGraphics().fillRect(pipeX, pipeY + PIPE_GAP, PIPE_WIDTH, HEIGHT);

        // Draw score
        frame.getGraphics().setFont(new Font("Arial", Font.BOLD, 24));
        frame.getGraphics().drawString("Score: " + score, 10, 30);
    }

    private boolean checkCollisions() {
        if (birdY + BIRD_SIZE > HEIGHT || birdY < 0) {
            return true;
        }

        if (birdX + BIRD_SIZE > pipeX && birdX < pipeX + PIPE_WIDTH) {
            if (birdY < pipeY || birdY + BIRD_SIZE > pipeY + PIPE_GAP) {
                return true;
            }
        }

        return false;
    }

    private void restartGame() {
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        pipeX = WIDTH;
        pipeY = HEIGHT / 2;
        score = 0;
        gameRunning = true;
        startGame();
    }

    public void runTests() {
        // Placeholder for tests
        System.out.println("Running tests...");
        // Example test: Check initial state
        assert birdX == WIDTH / 4 : "Initial birdX is incorrect";
        assert birdY == HEIGHT / 2 : "Initial birdY is incorrect";
        assert birdVelocity == 0 : "Initial birdVelocity is incorrect";
        assert pipeX == WIDTH : "Initial pipeX is incorrect";
        assert score == 0 : "Initial score is incorrect";
        assert gameRunning : "Game should be running initially";

        System.out.println("All tests passed.");
    }
}