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
    private static final int JUMP_STRENGTH = 20;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int PIPE_SPEED = 5;

    private Timer timer;
    private int birdX, birdY;
    private int pipeX, pipeYTop, pipeYBottom;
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
                    birdY -= JUMP_STRENGTH;
                }
            }
        });

        resetGame();
        timer = new Timer(20, this);
        timer.start();
    }

    private void resetGame() {
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        pipeX = WIDTH;
        pipeYTop = (int) (Math.random() * (HEIGHT - PIPE_GAP - 50)) + 25;
        pipeYBottom = pipeYTop + PIPE_GAP;
        score = 0;
        gameRunning = true;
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
        g.fillRect(birdX, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(pipeX, 0, PIPE_WIDTH, pipeYTop);
        g.fillRect(pipeX, pipeYBottom, PIPE_WIDTH, HEIGHT - pipeYBottom);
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
        if (gameRunning) {
            updateGame();
            repaint();
        }
    }

    private void updateGame() {
        birdY += GRAVITY;
        pipeX -= PIPE_SPEED;

        if (pipeX + PIPE_WIDTH < 0) {
            pipeX = WIDTH;
            pipeYTop = (int) (Math.random() * (HEIGHT - PIPE_GAP - 50)) + 25;
            pipeYBottom = pipeYTop + PIPE_GAP;
            score++;
        }

        if (checkCollisions()) {
            gameRunning = false;
        }
    }

    private boolean checkCollisions() {
        return (birdY <= 0 || birdY >= HEIGHT - BIRD_HEIGHT ||
                (birdX + BIRD_WIDTH > pipeX && birdX < pipeX + PIPE_WIDTH &&
                 (birdY < pipeYTop || birdY + BIRD_HEIGHT > pipeYBottom)));
    }

    public void startGame() {
        if (!gameRunning) {
            resetGame();
            timer.start();
        }
    }

    public void updateGame() {
        // Update game state
    }

    public void renderGame() {
        // Render the game
    }

    public boolean checkCollisions() {
        // Check for collisions
        return false;
    }

    public void restartGame() {
        // Restart the game
    }

    public void runTests() {
        // Run self-test suite
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird flappyBird = new FlappyBird();
        frame.add(flappyBird);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}