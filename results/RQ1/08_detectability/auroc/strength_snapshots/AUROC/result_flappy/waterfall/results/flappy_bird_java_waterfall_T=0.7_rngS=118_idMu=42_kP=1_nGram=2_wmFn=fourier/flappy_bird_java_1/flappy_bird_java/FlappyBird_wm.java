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
    private int birdX, birdY;
    private int pipeX, pipeY;
    private final int GRAVITY = 2;
    private final int JUMP_STRENGTH = -20;
    private final int PIPE_WIDTH = 50;
    private final int PIPE_HEIGHT = 300;
    private final int BIRD_SIZE = 20;
    private final int PIPE_GAP = 150;
    private final int GAME_WIDTH = 800;
    private final int GAME_HEIGHT = 600;
    private final int PIPE_SPEED = 5;

    public FlappyBird() {
        setPreferredSize(new Dimension(GAME_WIDTH, GAME_HEIGHT));
        setBackground(Color.CYAN);
        addKeyListener(this);
        setFocusable(true);
        restartGame();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        game.startGame();
    }

    public void startGame() {
        gameRunning = true;
        timer = new Timer(20, this);
        timer.start();
    }

    public void updateGame() {
        if (!gameRunning) return;

        birdY += GRAVITY;

        pipeX -= PIPE_SPEED;
        if (pipeX + PIPE_WIDTH < 0) {
            pipeX = GAME_WIDTH;
            pipeY = (int) (Math.random() * (GAME_HEIGHT - PIPE_HEIGHT - PIPE_GAP));
        }

        if (checkCollisions()) {
            gameRunning = false;
        }
    }

    public void renderGame() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw Bird
        g.setColor(Color.YELLOW);
        g.fillRect(birdX, birdY, BIRD_SIZE, BIRD_SIZE);

        // Draw Pipes
        g.setColor(Color.GREEN);
        g.fillRect(pipeX, pipeY, PIPE_WIDTH, PIPE_HEIGHT);
        g.fillRect(pipeX, pipeY + PIPE_HEIGHT + PIPE_GAP, PIPE_WIDTH, GAME_HEIGHT - PIPE_HEIGHT - PIPE_GAP);

        // Draw Score
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 30);
    }

    public boolean checkCollisions() {
        // Check if bird hits the ground or top of the screen
        if (birdY <= 0 || birdY >= GAME_HEIGHT - BIRD_SIZE) {
            return true;
        }

        // Check if bird hits the pipes
        if (birdX + BIRD_SIZE > pipeX && birdX < pipeX + PIPE_WIDTH) {
            if (birdY < pipeY + PIPE_HEIGHT || birdY + BIRD_SIZE > pipeY + PIPE_HEIGHT + PIPE_GAP) {
                return true;
            }
        }

        // Update score if bird passes through pipes
        if (birdX == pipeX + PIPE_WIDTH) {
            score++;
        }

        return false;
    }

    public void restartGame() {
        birdX = 100;
        birdY = GAME_HEIGHT / 2;
        pipeX = GAME_WIDTH;
        pipeY = (int) (Math.random() * (GAME_HEIGHT - PIPE_HEIGHT - PIPE_GAP));
        score = 0;
        gameRunning = false;
    }

    public void runTests() {
        // Simple self-test suite
        System.out.println("Running tests...");
        assert checkCollisions() == false : "Test failed: Collision detection error";
        System.out.println("All tests passed!");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            renderGame();
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE && !gameRunning) {
            startGame();
        } else if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
            birdY += JUMP_STRENGTH;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}
}