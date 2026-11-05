import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class FlappyBird extends JPanel implements ActionListener, KeyListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BIRD_SIZE = 40;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 2;
    private static final int FLAP_STRENGTH = -20;
    private static final int PIPE_SPEED = 4;

    private int birdX;
    private int birdY;
    private int birdVelocity;
    private int pipeX;
    private int pipeHeight;
    private int score;
    private boolean gameRunning;
    private Timer timer;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        addKeyListener(this);
        setFocusable(true);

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
        game.runTests(); // Run tests after the game starts
    }

    public void startGame() {
        gameRunning = true;
        timer = new Timer(20, this);
        timer.start();
    }

    public void updateGame() {
        if (!gameRunning) return;

        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        pipeX -= PIPE_SPEED;

        if (pipeX < -PIPE_WIDTH) {
            pipeX = WIDTH;
            pipeHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP));
            score++;
        }

        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
            JOptionPane.showMessageDialog(this, "Game Over! Score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
            restartGame();
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        Rectangle birdRect = new Rectangle(birdX, birdY, BIRD_SIZE, BIRD_SIZE);
        Rectangle pipeTopRect = new Rectangle(pipeX, 0, PIPE_WIDTH, pipeHeight);
        Rectangle pipeBottomRect = new Rectangle(pipeX, pipeHeight + PIPE_GAP, PIPE_WIDTH, HEIGHT);

        return birdRect.intersects(pipeTopRect) || birdRect.intersects(pipeBottomRect) ||
               birdY <= 0 || birdY >= HEIGHT - BIRD_SIZE;
    }

    public void restartGame() {
        resetGame();
        timer.start();
    }

    public void runTests() {
        // Simple test to ensure the game resets correctly
        resetGame();
        assert birdX == WIDTH / 2 - BIRD_SIZE / 2 : "Bird X position not reset";
        assert birdY == HEIGHT / 2 - BIRD_SIZE / 2 : "Bird Y position not reset";
        assert birdVelocity == 0 : "Bird velocity not reset";
        assert pipeX == WIDTH : "Pipe X position not reset";
        assert score == 0 : "Score not reset";
        System.out.println("All tests passed.");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw bird
        g.setColor(Color.YELLOW);
        g.fillRect(birdX, birdY, BIRD_SIZE, BIRD_SIZE);

        // Draw pipes
        g.setColor(Color.GREEN);
        g.fillRect(pipeX, 0, PIPE_WIDTH, pipeHeight);
        g.fillRect(pipeX, pipeHeight + PIPE_GAP, PIPE_WIDTH, HEIGHT);

        // Draw score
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
        if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
            birdVelocity = FLAP_STRENGTH;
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

    private void resetGame() {
        birdX = WIDTH / 2 - BIRD_SIZE / 2;
        birdY = HEIGHT / 2 - BIRD_SIZE / 2;
        birdVelocity = 0;
        pipeX = WIDTH;
        pipeHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP));
        score = 0;
    }
}