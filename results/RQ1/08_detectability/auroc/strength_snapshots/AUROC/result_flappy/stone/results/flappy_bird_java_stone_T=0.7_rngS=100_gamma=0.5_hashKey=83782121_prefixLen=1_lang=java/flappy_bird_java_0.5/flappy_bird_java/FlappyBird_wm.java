import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FlappyBird extends JPanel implements ActionListener {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BIRD_WIDTH = 50;
    private static final int BIRD_HEIGHT = 50;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -20;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int PIPE_SPEED = 5;

    private Timer timer;
    private int birdY;
    private int birdVelocity;
    private int[] pipeX;
    private int[] pipeY;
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
        timer = new Timer(20, this);
        timer.start();
    }

    private void initializeGame() {
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        pipeX = new int[3];
        pipeY = new int[3];
        score = 0;
        gameRunning = true;

        for (int i = 0; i < pipeX.length; i++) {
            pipeX[i] = WIDTH + i * 200;
            pipeY[i] = (int) (Math.random() * (HEIGHT - PIPE_GAP)) + PIPE_GAP / 2;
        }
    }

    public void startGame() {
        initializeGame();
        repaint();
    }

    public void updateGame() {
        if (!gameRunning) {
            return;
        }

        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        for (int i = 0; i < pipeX.length; i++) {
            pipeX[i] -= PIPE_SPEED;
            if (pipeX[i] < -PIPE_WIDTH) {
                pipeX[i] = WIDTH;
                pipeY[i] = (int) (Math.random() * (HEIGHT - PIPE_GAP)) + PIPE_GAP / 2;
                score++;
            }
        }

        if (checkCollisions()) {
            gameRunning = false;
        }
    }

    public void renderGame() {
        repaint();
    }

    private boolean checkCollisions() {
        for (int i = 0; i < pipeX.length; i++) {
            if (birdY <= 0 || birdY + BIRD_HEIGHT >= HEIGHT) {
                return true;
            }
            if (birdXCollision(pipeX[i]) && birdYCollision(pipeY[i])) {
                return true;
            }
        }
        return false;
    }

    private boolean birdXCollision(int pipeX) {
        return birdY > pipeX - PIPE_WIDTH && birdY < pipeX + PIPE_WIDTH;
    }

    private boolean birdYCollision(int pipeY) {
        return birdY < pipeY - PIPE_GAP / 2 || birdY + BIRD_HEIGHT > pipeY + PIPE_GAP / 2;
    }

    public void restartGame() {
        initializeGame();
        repaint();
    }

    public void runTests() {
        // Self-test suite can be implemented here
        System.out.println("Running tests...");
        // Example test: Check initial game state
        assert birdY == HEIGHT / 2 : "Initial bird Y position incorrect";
        assert birdVelocity == 0 : "Initial bird velocity incorrect";
        assert score == 0 : "Initial score incorrect";
        assert gameRunning : "Game should be running initially";
        System.out.println("All tests passed.");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBird(g);
        drawPipes(g);
        drawScore(g);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillRect(WIDTH / 4, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        for (int i = 0; i < pipeX.length; i++) {
            g.fillRect(pipeX[i], 0, PIPE_WIDTH, pipeY[i] - PIPE_GAP / 2);
            g.fillRect(pipeX[i], pipeY[i] + PIPE_GAP / 2, PIPE_WIDTH, HEIGHT - (pipeY[i] + PIPE_GAP / 2));
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, WIDTH - 150, 50);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.runTests(); // Run self-test suite
    }
}