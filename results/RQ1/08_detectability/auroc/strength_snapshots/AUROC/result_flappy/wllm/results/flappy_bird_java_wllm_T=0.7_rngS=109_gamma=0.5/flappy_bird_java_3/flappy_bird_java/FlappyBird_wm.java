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
    private final int BIRD_SIZE = 40;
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

        // Check for ground collision
        if (birdY >= HEIGHT - GROUND_HEIGHT - BIRD_SIZE) {
            gameRunning = false;
            return;
        }

        // Move pipes
        pipeX -= 5;

        // Reset pipes when off screen
        if (pipeX < -PIPE_WIDTH) {
            pipeX = WIDTH;
            pipeHeight = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - PIPE_GAP));
            score++;
        }

        // Check for pipe collision
        if (checkCollisions()) {
            gameRunning = false;
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        // Check top pipe collision
        if (birdY < pipeHeight && birdXCollision()) {
            return true;
        }

        // Check bottom pipe collision
        if (birdY > pipeHeight + PIPE_GAP && birdXCollision()) {
            return true;
        }

        return false;
    }

    private boolean birdXCollision() {
        return birdX() < pipeX + PIPE_WIDTH && birdX() + BIRD_SIZE > pipeX;
    }

    private int birdX() {
        return WIDTH / 4; // Fixed horizontal position for simplicity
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

        // Draw sky
        g.setColor(Color.CYAN);
        g.fillRect(0, 0, WIDTH, HEIGHT - GROUND_HEIGHT);

        // Draw ground
        g.setColor(Color.GREEN);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);

        // Draw bird
        g.setColor(Color.YELLOW);
        g.fillOval(birdX(), birdY, BIRD_SIZE, BIRD_SIZE);

        // Draw top pipe
        g.setColor(Color.GREEN);
        g.fillRect(pipeX, 0, PIPE_WIDTH, pipeHeight);

        // Draw bottom pipe
        g.fillRect(pipeX, pipeHeight + PIPE_GAP, PIPE_WIDTH, HEIGHT - GROUND_HEIGHT - pipeHeight - PIPE_GAP);

        // Draw score
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            renderGame();
        } else {
            timer.stop();
            JOptionPane.showMessageDialog(this, "Game Over! Score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
            restartGame();
            timer.start();
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
            birdVelocity = JUMP_STRENGTH;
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