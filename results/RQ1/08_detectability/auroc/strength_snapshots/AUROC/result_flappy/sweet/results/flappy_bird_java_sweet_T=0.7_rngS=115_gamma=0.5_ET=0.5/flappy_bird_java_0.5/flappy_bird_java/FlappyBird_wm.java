import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FlappyBird extends JPanel implements ActionListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BIRD_WIDTH = 40;
    private static final int BIRD_HEIGHT = 40;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -15;

    private Timer timer;
    private int birdX, birdY;
    private int pipeX;
    private int pipeHeight;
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
                    birdY += FLAP_STRENGTH;
                } else if (e.getKeyCode() == KeyEvent.VK_R && !gameRunning) {
                    restartGame();
                }
            }
        });
        timer = new Timer(20, this);
        restartGame();
    }

    public void startGame() {
        gameRunning = true;
        timer.start();
    }

    public void updateGame() {
        if (!gameRunning) return;

        birdY += GRAVITY;
        pipeX -= 5;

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
        if (birdY < 0 || birdY > HEIGHT - BIRD_HEIGHT) {
            return true;
        }

        if (birdX < pipeX + PIPE_WIDTH &&
            birdX + BIRD_WIDTH > pipeX &&
            (birdY < pipeHeight || birdY + BIRD_HEIGHT > pipeHeight + PIPE_GAP)) {
            return true;
        }

        return false;
    }

    public void restartGame() {
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        pipeX = WIDTH;
        pipeHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP));
        score = 0;
        gameRunning = false;
    }

    public void runTests() {
        // Simple test to ensure the game can start and stop
        startGame();
        updateGame();
        renderGame();
        restartGame();
        System.out.println("Test completed.");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw bird
        g.setColor(Color.YELLOW);
        g.fillRect(birdX, birdY, BIRD_WIDTH, BIRD_HEIGHT);

        // Draw pipes
        g.setColor(Color.GREEN);
        g.fillRect(pipeX, 0, PIPE_WIDTH, pipeHeight);
        g.fillRect(pipeX, pipeHeight + PIPE_GAP, PIPE_WIDTH, HEIGHT - pipeHeight - PIPE_GAP);

        // Draw score
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.drawString("Score: " + score, 10, 30);

        if (!gameRunning) {
            g.setFont(new Font("Arial", Font.BOLD, 50));
            g.drawString("Press R to Restart", WIDTH / 2 - 200, HEIGHT / 2);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        game.runTests(); // Run tests after setting up the game
        game.startGame();
    }
}