import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FlappyBird extends JPanel implements ActionListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BIRD_SIZE = 30;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -15;
    private static final int PIPE_SPEED = 5;

    private Timer timer;
    private int birdY;
    private int score;
    private boolean gameRunning;
    private int pipeX;
    private int pipeHeight;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        birdY = HEIGHT / 2;
        score = 0;
        gameRunning = true;
        pipeX = WIDTH;
        pipeHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP));
        timer = new Timer(20, this);
        timer.start();
    }

    public void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        game.runTests();
    }

    public void startGame() {
        birdY = HEIGHT / 2;
        score = 0;
        gameRunning = true;
        pipeX = WIDTH;
        pipeHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP));
        timer.start();
    }

    public void updateGame() {
        if (!gameRunning) return;

        birdY += GRAVITY;

        if (birdY >= HEIGHT || birdY <= 0) {
            gameRunning = false;
        }

        pipeX -= PIPE_SPEED;

        if (pipeX < -PIPE_WIDTH) {
            pipeX = WIDTH;
            pipeHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP));
            score++;
        }

        if (checkCollisions()) {
            gameRunning = false;
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        if (birdY < 0 || birdY > HEIGHT - BIRD_SIZE) {
            return true;
        }

        if (pipeX < BIRD_SIZE && pipeX > -PIPE_WIDTH) {
            if (birdY < pipeHeight || birdY > pipeHeight + PIPE_GAP) {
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
        // Simple test cases for demonstration purposes
        System.out.println("Running tests...");
        assert checkCollisions() == false : "Test failed: No collision expected initially";
        birdY = HEIGHT;
        assert checkCollisions() == true : "Test failed: Collision expected at bottom";
        birdY = 0;
        assert checkCollisions() == true : "Test failed: Collision expected at top";
        birdY = pipeHeight + PIPE_GAP / 2;
        pipeX = BIRD_SIZE - 1;
        assert checkCollisions() == false : "Test failed: No collision expected inside gap";
        birdY = pipeHeight - 1;
        pipeX = BIRD_SIZE - 1;
        assert checkCollisions() == true : "Test failed: Collision expected above pipe";
        birdY = pipeHeight + PIPE_GAP + 1;
        pipeX = BIRD_SIZE - 1;
        assert checkCollisions() == true : "Test failed: Collision expected below pipe";
        System.out.println("All tests passed!");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw bird
        g.setColor(Color.YELLOW);
        g.fillRect(50, birdY, BIRD_SIZE, BIRD_SIZE);

        // Draw pipes
        g.setColor(Color.GREEN);
        g.fillRect(pipeX, 0, PIPE_WIDTH, pipeHeight);
        g.fillRect(pipeX, pipeHeight + PIPE_GAP, PIPE_WIDTH, HEIGHT - pipeHeight - PIPE_GAP);

        // Draw score
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, WIDTH - 100, 50);

        if (!gameRunning) {
            g.setFont(new Font("Arial", Font.BOLD, 48));
            g.drawString("Game Over!", WIDTH / 2 - 150, HEIGHT / 2);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                birdY += JUMP_STRENGTH;
            } else if (e.getKeyCode() == KeyEvent.VK_R) {
                restartGame();
            }
        }
    }
}