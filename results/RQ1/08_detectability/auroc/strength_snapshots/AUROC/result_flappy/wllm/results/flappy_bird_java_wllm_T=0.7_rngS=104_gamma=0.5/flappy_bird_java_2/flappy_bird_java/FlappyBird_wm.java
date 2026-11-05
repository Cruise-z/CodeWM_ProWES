import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.List;

public class FlappyBird extends JPanel implements ActionListener, KeyListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int GROUND_HEIGHT = 50;
    private static final int BIRD_SIZE = 40;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int PIPE_SPEED = 3;

    private int score;
    private boolean gameRunning;
    private Timer timer;
    private int birdY;
    private int birdVelocity;
    private List<Pipe> pipes;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(this);

        resetGame();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.startGame();
        game.runTests();
    }

    public void startGame() {
        gameRunning = true;
        timer = new Timer(20, this);
        timer.start();
    }

    public void updateGame() {
        if (!gameRunning) return;

        // Update bird position
        birdVelocity += 2; // Gravity effect
        birdY += birdVelocity;

        // Check ground collision
        if (birdY >= HEIGHT - GROUND_HEIGHT - BIRD_SIZE) {
            gameRunning = false;
            return;
        }

        // Update pipe positions
        for (Pipe pipe : pipes) {
            pipe.x -= PIPE_SPEED;

            // Check pipe collision
            if (pipe.collidesWith(birdY)) {
                gameRunning = false;
                return;
            }

            // Check if pipe has passed bird
            if (pipe.x + PIPE_WIDTH < 0) {
                pipes.remove(pipe);
                score++;
            }
        }

        // Add new pipes
        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).x < WIDTH - 200) {
            pipes.add(new Pipe());
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        // Collisions are checked in updateGame method
        return !gameRunning;
    }

    public void restartGame() {
        resetGame();
        startGame();
    }

    public void runTests() {
        // Simple test to ensure the game starts and updates correctly
        System.out.println("Running tests...");
        startGame();
        for (int i = 0; i < 100; i++) {
            updateGame();
            System.out.println("Score: " + score + ", Bird Y: " + birdY);
        }
        System.out.println("Tests completed.");
    }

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

    private void drawBackground(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval((WIDTH - BIRD_SIZE) / 2, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawPipes(Graphics g) {
        for (Pipe pipe : pipes) {
            g.setColor(Color.GRAY);
            g.fillRect(pipe.x, 0, PIPE_WIDTH, pipe.topHeight);
            g.fillRect(pipe.x, pipe.topHeight + PIPE_GAP, PIPE_WIDTH, HEIGHT - pipe.topHeight - PIPE_GAP);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 20, 30);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 48));
        g.drawString("Game Over", (WIDTH - 200) / 2, HEIGHT / 2);
    }

    private void resetGame() {
        score = 0;
        gameRunning = true;
        birdY = (HEIGHT - BIRD_SIZE) / 2;
        birdVelocity = 0;
        pipes = new ArrayList<>();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
            birdVelocity = -15; // Flap upwards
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

    private static class Pipe {
        int x;
        int topHeight;

        Pipe() {
            x = WIDTH;
            topHeight = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - PIPE_GAP));
        }

        boolean collidesWith(int birdY) {
            return (x <= (WIDTH - BIRD_SIZE) / 2 && x + PIPE_WIDTH >= (WIDTH - BIRD_SIZE) / 2)
                    && (birdY <= topHeight || birdY + BIRD_SIZE >= topHeight + PIPE_GAP);
        }
    }
}