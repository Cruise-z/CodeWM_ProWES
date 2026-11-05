import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class FlappyBird extends JPanel implements ActionListener, KeyListener {
    private int score;
    private boolean gameRunning;
    private Timer timer;
    private final int WIDTH = 800;
    private final int HEIGHT = 600;
    private final int GROUND_HEIGHT = 50;
    private final int BIRD_SIZE = 30;
    private final int PIPE_WIDTH = 70;
    private final int PIPE_GAP = 150;
    private final int GRAVITY = 2;
    private final int JUMP_STRENGTH = -20;
    private int birdY;
    private int birdVelocity;
    private int pipeX;
    private int pipeHeight;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setResizable(false);
        game.startGame();
    }

    public FlappyBird() {
        this.score = 0;
        this.gameRunning = false;
        this.birdY = HEIGHT / 2;
        this.birdVelocity = 0;
        this.pipeX = WIDTH;
        this.pipeHeight = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - PIPE_GAP));
        this.timer = new Timer(20, this);
        addKeyListener(this);
        setFocusable(true);
    }

    public void startGame() {
        this.gameRunning = true;
        this.timer.start();
    }

    public void updateGame() {
        if (!gameRunning) return;

        // Update bird position
        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        // Check if bird hits the ground
        if (birdY >= HEIGHT - GROUND_HEIGHT - BIRD_SIZE) {
            gameRunning = false;
            return;
        }

        // Move pipes
        pipeX -= 5;

        // Reset pipe position when off screen
        if (pipeX < -PIPE_WIDTH) {
            pipeX = WIDTH;
            pipeHeight = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - PIPE_GAP));
            score++;
        }

        // Check collisions
        if (checkCollisions()) {
            gameRunning = false;
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        // Check collision with pipe
        if (pipeX < BIRD_SIZE && pipeX + PIPE_WIDTH > 0) {
            if (birdY < pipeHeight || birdY + BIRD_SIZE > pipeHeight + PIPE_GAP) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        this.score = 0;
        this.birdY = HEIGHT / 2;
        this.birdVelocity = 0;
        this.pipeX = WIDTH;
        this.pipeHeight = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - PIPE_GAP));
        this.gameRunning = true;
    }

    public void runTests() {
        // Placeholder for tests
        System.out.println("Running tests...");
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
        g.setColor(Color.CYAN);
        g.fillRect(0, 0, WIDTH, HEIGHT - GROUND_HEIGHT);
        g.setColor(Color.GREEN);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(50, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(pipeX, 0, PIPE_WIDTH, pipeHeight);
        g.fillRect(pipeX, pipeHeight + PIPE_GAP, PIPE_WIDTH, HEIGHT - GROUND_HEIGHT - pipeHeight - PIPE_GAP);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            if (!gameRunning) {
                restartGame();
            } else {
                birdVelocity = JUMP_STRENGTH;
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Not used
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }
}