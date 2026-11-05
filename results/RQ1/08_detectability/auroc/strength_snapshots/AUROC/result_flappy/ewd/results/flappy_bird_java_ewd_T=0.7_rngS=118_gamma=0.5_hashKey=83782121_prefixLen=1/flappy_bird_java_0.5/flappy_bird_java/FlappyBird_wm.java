import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FlappyBird extends JPanel implements ActionListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int GROUND_HEIGHT = 50;
    private static final int BIRD_SIZE = 30;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -15;

    private Timer timer;
    private int birdX, birdY, birdVelocity;
    private int pipeX, pipeHeight;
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
                    birdVelocity = FLAP_STRENGTH;
                }
            }
        });
        initGame();
    }

    public void initGame() {
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        pipeX = WIDTH;
        pipeHeight = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - PIPE_GAP)) + PIPE_GAP / 2;
        score = 0;
        gameRunning = true;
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
        g.fillRect(pipeX, 0, PIPE_WIDTH, pipeHeight - PIPE_GAP / 2);
        g.fillRect(pipeX, pipeHeight + PIPE_GAP / 2, PIPE_WIDTH, HEIGHT - pipeHeight - PIPE_GAP / 2 - GROUND_HEIGHT);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 48));
        g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    public void updateGame() {
        if (gameRunning) {
            birdVelocity += GRAVITY;
            birdY += birdVelocity;

            if (birdY < 0 || birdY > HEIGHT - BIRD_SIZE - GROUND_HEIGHT) {
                gameRunning = false;
            }

            pipeX -= 5;
            if (pipeX < -PIPE_WIDTH) {
                pipeX = WIDTH;
                pipeHeight = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - PIPE_GAP)) + PIPE_GAP / 2;
                score++;
            }

            if (checkCollisions()) {
                gameRunning = false;
            }
        }
    }

    public boolean checkCollisions() {
        return (birdX + BIRD_SIZE > pipeX && birdX < pipeX + PIPE_WIDTH &&
                (birdY < pipeHeight - PIPE_GAP / 2 || birdY + BIRD_SIZE > pipeHeight + PIPE_GAP / 2))
                || birdY > HEIGHT - BIRD_SIZE - GROUND_HEIGHT;
    }

    public void restartGame() {
        timer.stop();
        initGame();
    }

    public void runTests() {
        // Simple test to ensure the game starts and runs without crashing
        System.out.println("Running tests...");
        initGame();
        for (int i = 0; i < 100; i++) {
            updateGame();
        }
        System.out.println("Tests completed.");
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
        game.startGame();
    }

    public void startGame() {
        // Game initialization and starting logic
        initGame();
    }

    public void renderGame() {
        // Rendering logic (handled by paintComponent)
    }
}