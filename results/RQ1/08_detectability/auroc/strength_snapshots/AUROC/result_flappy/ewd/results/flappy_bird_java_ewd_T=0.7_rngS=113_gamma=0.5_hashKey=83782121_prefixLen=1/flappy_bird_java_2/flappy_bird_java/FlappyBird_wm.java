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
    private int birdY = HEIGHT / 2;
    private int birdVelocity = 0;
    private int pipeX = WIDTH;
    private int pipeY = HEIGHT / 2 - PIPE_GAP / 2;
    private int score = 0;
    private boolean gameRunning = true;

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
        timer = new Timer(20, this);
        timer.start();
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
        g.fillOval(WIDTH / 4, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(pipeX, 0, PIPE_WIDTH, pipeY);
        g.fillRect(pipeX, pipeY + PIPE_GAP, PIPE_WIDTH, HEIGHT - pipeY - PIPE_GAP);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 25));
        g.drawString("Score: " + score, 10, 30);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    private void updateGame() {
        if (!gameRunning) {
            return;
        }

        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        if (birdY < 0 || birdY > HEIGHT - BIRD_SIZE) {
            gameRunning = false;
            timer.stop();
        }

        movePipes();
        checkCollisions();
    }

    private void movePipes() {
        pipeX -= 5;
        if (pipeX < -PIPE_WIDTH) {
            pipeX = WIDTH;
            pipeY = (int) (Math.random() * (HEIGHT - PIPE_GAP - 50)) + 25;
            score++;
        }
    }

    private void checkCollisions() {
        if (birdY < 0 || birdY + BIRD_SIZE > HEIGHT) {
            gameRunning = false;
            return;
        }

        if (pipeX <= WIDTH / 4 + BIRD_SIZE && pipeX + PIPE_WIDTH >= WIDTH / 4) {
            if (birdY <= pipeY || birdY + BIRD_SIZE >= pipeY + PIPE_GAP) {
                gameRunning = false;
            }
        }
    }

    private void restartGame() {
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        pipeX = WIDTH;
        pipeY = HEIGHT / 2 - PIPE_GAP / 2;
        score = 0;
        gameRunning = true;
        timer.restart();
    }

    private void runTests() {
        // Implement test cases here
        System.out.println("Running tests...");
        // Example test: Check initial state
        assert birdY == HEIGHT / 2 : "Initial bird position incorrect";
        assert birdVelocity == 0 : "Initial bird velocity incorrect";
        assert pipeX == WIDTH : "Initial pipe X position incorrect";
        assert pipeY == HEIGHT / 2 - PIPE_GAP / 2 : "Initial pipe Y position incorrect";
        assert score == 0 : "Initial score incorrect";
        assert gameRunning : "Game should be running initially";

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

        game.runTests(); // Run self-tests after setting up the game window
    }
}