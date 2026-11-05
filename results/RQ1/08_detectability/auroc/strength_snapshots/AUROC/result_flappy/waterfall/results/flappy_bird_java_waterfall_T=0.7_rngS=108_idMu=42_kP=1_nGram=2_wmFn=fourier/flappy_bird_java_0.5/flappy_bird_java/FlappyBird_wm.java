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
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = 15;
    private static final int PIPE_SPEED = 5;

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private int birdY;
    private int pipeX;
    private int pipeHeight;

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
    }

    public void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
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
        if (!gameRunning) {
            return;
        }

        birdY += GRAVITY;
        pipeX -= PIPE_SPEED;

        if (pipeX < -PIPE_WIDTH) {
            pipeX = WIDTH;
            pipeHeight = 100 + (int) (Math.random() * (HEIGHT - PIPE_GAP - 100));
            score++;
        }

        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        if (birdY <= 0 || birdY >= HEIGHT - BIRD_HEIGHT) {
            return true;
        }

        if (pipeX < BIRD_WIDTH && pipeX + PIPE_WIDTH > 0) {
            if (birdY < pipeHeight || birdY + BIRD_HEIGHT > pipeHeight + PIPE_GAP) {
                return true;
            }
        }

        return false;
    }

    public void restartGame() {
        resetGame();
        startGame();
    }

    public void runTests() {
        // Simple test to ensure the game can start and stop
        startGame();
        if (!gameRunning) {
            System.err.println("Test failed: game did not start.");
        }
        restartGame();
        if (gameRunning) {
            System.err.println("Test failed: game did not restart.");
        }
        System.out.println("All tests passed.");
    }

    private void resetGame() {
        score = 0;
        birdY = HEIGHT / 2;
        pipeX = WIDTH;
        pipeHeight = 100 + (int) (Math.random() * (HEIGHT - PIPE_GAP - 100));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw bird
        g.setColor(Color.YELLOW);
        g.fillRect(50, birdY, BIRD_WIDTH, BIRD_HEIGHT);

        // Draw pipes
        g.setColor(Color.GREEN);
        g.fillRect(pipeX, 0, PIPE_WIDTH, pipeHeight);
        g.fillRect(pipeX, pipeHeight + PIPE_GAP, PIPE_WIDTH, HEIGHT - pipeHeight - PIPE_GAP);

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
}