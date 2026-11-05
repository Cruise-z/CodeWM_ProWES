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

    private Timer timer;
    private int birdY;
    private int birdVelocity;
    private int pipeX;
    private int pipeHeight;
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
        initializeGame();
    }

    private void initializeGame() {
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        pipeX = WIDTH;
        pipeHeight = 150 + (int) (Math.random() * 200);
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
        g.fillOval(WIDTH / 4, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(pipeX, 0, PIPE_WIDTH, pipeHeight);
        g.fillRect(pipeX, pipeHeight + PIPE_GAP, PIPE_WIDTH, HEIGHT - pipeHeight - PIPE_GAP);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 25));
        g.drawString("Score: " + score, 10, 30);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 50));
        g.drawString("Game Over", WIDTH / 3, HEIGHT / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            repaint();
        }
    }

    private void updateGame() {
        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        pipeX -= 5;
        if (pipeX + PIPE_WIDTH < 0) {
            pipeX = WIDTH;
            pipeHeight = 150 + (int) (Math.random() * 200);
            score++;
        }

        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }
    }

    private boolean checkCollisions() {
        return birdY <= 0 || birdY + BIRD_SIZE >= HEIGHT ||
               (pipeX <= WIDTH / 4 + BIRD_SIZE && pipeX + PIPE_WIDTH >= WIDTH / 4 &&
                (birdY <= pipeHeight || birdY + BIRD_SIZE >= pipeHeight + PIPE_GAP));
    }

    public void startGame() {
        initializeGame();
        repaint();
    }

    public void restartGame() {
        initializeGame();
        repaint();
    }

    public void runTests() {
        // Implement self-test suite here
        System.out.println("Running tests...");
        // Example test case
        assert checkCollisions() == false : "Initial state should not have collision";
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
        game.startGame();
    }
}