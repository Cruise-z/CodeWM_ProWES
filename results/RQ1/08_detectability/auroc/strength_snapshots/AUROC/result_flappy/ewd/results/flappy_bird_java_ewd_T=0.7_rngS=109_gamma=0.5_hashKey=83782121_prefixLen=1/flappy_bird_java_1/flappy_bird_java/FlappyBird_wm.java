import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FlappyBird extends JPanel implements ActionListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BIRD_SIZE = 30;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -15;

    private Timer timer;
    private int birdX, birdY, birdVelocity;
    private int pipeX, pipeY;
    private int score;
    private boolean gameRunning;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    birdVelocity = JUMP_STRENGTH;
                }
            }
        });
        initGame();
    }

    private void initGame() {
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        pipeX = WIDTH;
        pipeY = HEIGHT / 2;
        score = 0;
        gameRunning = true;
        timer = new Timer(20, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBird(g);
        drawPipe(g);
        drawScore(g);
        if (!gameRunning) {
            drawGameOver(g);
        }
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(birdX, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawPipe(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(pipeX, 0, PIPE_WIDTH, pipeY - PIPE_GAP / 2);
        g.fillRect(pipeX, pipeY + PIPE_GAP / 2, PIPE_WIDTH, HEIGHT - pipeY - PIPE_GAP / 2);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 48));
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

            if (birdY < 0 || birdY > HEIGHT - BIRD_SIZE) {
                gameRunning = false;
            }

            pipeX -= 5;
            if (pipeX < -PIPE_WIDTH) {
                pipeX = WIDTH;
                pipeY = (int) (Math.random() * (HEIGHT - PIPE_GAP)) + PIPE_GAP / 2;
                score++;
            }

            if (checkCollisions()) {
                gameRunning = false;
            }
        }
    }

    private boolean checkCollisions() {
        return (birdX < pipeX + PIPE_WIDTH && birdX + BIRD_SIZE > pipeX &&
                (birdY < pipeY - PIPE_GAP / 2 || birdY + BIRD_SIZE > pipeY + PIPE_GAP / 2));
    }

    public void restartGame() {
        timer.stop();
        initGame();
    }

    public void runTests() {
        // Simple test to ensure the game starts and ends correctly
        initGame();
        birdY = HEIGHT - BIRD_SIZE; // Place bird at ground level
        updateGame(); // Should not collide
        assert gameRunning : "Game should be running after placing bird at ground";

        birdY = HEIGHT; // Place bird below ground
        updateGame(); // Should collide
        assert !gameRunning : "Game should not be running after placing bird below ground";

        birdY = pipeY - PIPE_GAP / 2 - BIRD_SIZE; // Place bird above upper pipe
        updateGame(); // Should collide
        assert !gameRunning : "Game should not be running after placing bird above upper pipe";

        birdY = pipeY + PIPE_GAP / 2; // Place bird below lower pipe
        updateGame(); // Should collide
        assert !gameRunning : "Game should not be running after placing bird below lower pipe";

        System.out.println("All tests passed.");
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.runTests(); // Run self-tests
    }
}