import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FlappyBird extends JPanel implements ActionListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int GROUND_HEIGHT = 100;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -20;
    private static final int PIPE_SPEED = 5;

    private Timer timer;
    private int birdX = 100;
    private int birdY = HEIGHT / 2;
    private int birdVelocity = 0;
    private int pipeX = WIDTH;
    private int pipeHeight;
    private int score = 0;
    private boolean gameRunning = false;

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
        initializePipes();
    }

    private void initializePipes() {
        pipeHeight = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - PIPE_GAP)) + 50;
    }

    public void startGame() {
        birdX = 100;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        pipeX = WIDTH;
        initializePipes();
        score = 0;
        gameRunning = true;
        timer = new Timer(20, this);
        timer.start();
    }

    public void updateGame() {
        if (!gameRunning) return;

        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        if (birdY > HEIGHT - GROUND_HEIGHT || birdY < 0) {
            gameRunning = false;
            timer.stop();
        }

        pipeX -= PIPE_SPEED;
        if (pipeX < -PIPE_WIDTH) {
            pipeX = WIDTH;
            initializePipes();
            score++;
        }

        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        if (birdY >= HEIGHT - GROUND_HEIGHT) {
            return true;
        }
        if (birdY <= 0) {
            return true;
        }
        if (birdX + 50 > pipeX && birdX < pipeX + PIPE_WIDTH) {
            if (birdY < pipeHeight || birdY + 50 > pipeHeight + PIPE_GAP) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        if (!gameRunning) {
            startGame();
        }
    }

    public void runTests() {
        // Placeholder for self-test suite
        System.out.println("Running tests...");
        // Add test cases here
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBackground(g);
        drawBird(g);
        drawPipes(g);
        drawScore(g);
    }

    private void drawBackground(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(birdX, birdY, 50, 50);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(pipeX, 0, PIPE_WIDTH, pipeHeight);
        g.fillRect(pipeX, pipeHeight + PIPE_GAP, PIPE_WIDTH, HEIGHT - GROUND_HEIGHT - pipeHeight - PIPE_GAP);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.drawString("Score: " + score, 10, 40);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.runTests(); // Run self-test suite
        game.startGame(); // Start the game
    }
}