import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class FlappyBird implements ActionListener, KeyListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int GROUND_HEIGHT = 100;
    private static final int BIRD_SIZE = 30;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 2;
    private static final int FLAP_STRENGTH = -20;

    private int birdY;
    private int birdVelocity;
    private int pipeX;
    private int pipeHeight;
    private int score;
    private boolean gameRunning;
    private Timer timer;
    private JFrame frame;
    private JPanel panel;

    public FlappyBird() {
        this.birdY = HEIGHT / 2;
        this.birdVelocity = 0;
        this.pipeX = WIDTH;
        this.pipeHeight = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - PIPE_GAP));
        this.score = 0;
        this.gameRunning = true;

        this.frame = new JFrame("Flappy Bird");
        this.panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawBackground(g);
                drawBird(g);
                drawPipes(g);
                drawScore(g);
                if (!gameRunning) {
                    drawGameOver(g);
                }
            }
        };

        this.frame.addKeyListener(this);
        this.frame.add(panel);
        this.frame.setSize(WIDTH, HEIGHT);
        this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.frame.setVisible(true);

        this.timer = new Timer(20, this);
        this.timer.start();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(FlappyBird::new);
    }

    public void startGame() {
        this.birdY = HEIGHT / 2;
        this.birdVelocity = 0;
        this.pipeX = WIDTH;
        this.pipeHeight = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - PIPE_GAP));
        this.score = 0;
        this.gameRunning = true;
    }

    public void updateGame() {
        if (!gameRunning) {
            return;
        }

        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        if (birdY >= HEIGHT - GROUND_HEIGHT - BIRD_SIZE || birdY <= 0) {
            gameRunning = false;
            return;
        }

        pipeX -= 5;

        if (pipeX + PIPE_WIDTH < 0) {
            pipeX = WIDTH;
            pipeHeight = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - PIPE_GAP));
            score++;
        }

        if (checkCollisions()) {
            gameRunning = false;
        }
    }

    public void renderGame() {
        panel.repaint();
    }

    public boolean checkCollisions() {
        return (birdY >= pipeHeight + PIPE_GAP && birdY <= pipeHeight + PIPE_GAP + BIRD_SIZE && pipeX <= BIRD_SIZE)
                || (birdY >= 0 && birdY <= pipeHeight + BIRD_SIZE && pipeX <= BIRD_SIZE)
                || (birdY >= HEIGHT - GROUND_HEIGHT - BIRD_SIZE && pipeX <= BIRD_SIZE);
    }

    public void restartGame() {
        startGame();
    }

    public void runTests() {
        // Placeholder for tests
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
            birdVelocity = FLAP_STRENGTH;
        } else if (e.getKeyCode() == KeyEvent.VK_R && !gameRunning) {
            restartGame();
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
        g.setColor(Color.GRAY);
        g.fillRect(pipeX, 0, PIPE_WIDTH, pipeHeight);
        g.fillRect(pipeX, pipeHeight + PIPE_GAP, PIPE_WIDTH, HEIGHT - GROUND_HEIGHT - pipeHeight - PIPE_GAP);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 48));
        g.drawString("Game Over", WIDTH / 2 - 150, HEIGHT / 2);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Press R to Restart", WIDTH / 2 - 150, HEIGHT / 2 + 40);
    }
}