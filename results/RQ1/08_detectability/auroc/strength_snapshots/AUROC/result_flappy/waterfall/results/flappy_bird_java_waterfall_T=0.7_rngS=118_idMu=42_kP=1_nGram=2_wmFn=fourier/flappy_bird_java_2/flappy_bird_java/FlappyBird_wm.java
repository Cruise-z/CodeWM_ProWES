import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class FlappyBird extends JPanel {
    private int score;
    private boolean gameRunning;
    private int birdY;
    private int birdVelocity;
    private int pipeX;
    private int pipeY;
    private final int GRAVITY = 1;
    private final int JUMP_STRENGTH = -15;
    private final int PIPE_WIDTH = 50;
    private final int PIPE_HEIGHT = 200;
    private final int GAME_WIDTH = 800;
    private final int GAME_HEIGHT = 600;

    public static void main(String[] args) {
        FlappyBird flappyBird = new FlappyBird();
        flappyBird.startGame();
    }

    public FlappyBird() {
        this.score = 0;
        this.gameRunning = false;
        this.birdY = GAME_HEIGHT / 2;
        this.birdVelocity = 0;
        this.pipeX = GAME_WIDTH;
        this.pipeY = GAME_HEIGHT / 2;

        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                    birdVelocity = JUMP_STRENGTH;
                }
            }
        });

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                birdVelocity = JUMP_STRENGTH;
            }
        });
    }

    public void startGame() {
        Thread gameThread = new Thread(() -> {
            gameRunning = true;
            while (gameRunning) {
                updateGame();
                renderGame();
                try {
                    Thread.sleep(20);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });
        gameThread.start();
    }

    public void updateGame() {
        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        if (birdY < 0 || birdY > GAME_HEIGHT) {
            gameRunning = false;
            restartGame();
        }

        if (pipeX < -PIPE_WIDTH) {
            pipeX = GAME_WIDTH;
            pipeY = (int) (Math.random() * (GAME_HEIGHT - PIPE_HEIGHT));
            score++;
        }

        if (checkCollisions()) {
            gameRunning = false;
            restartGame();
        }

        pipeX -= 5;
    }

    public void renderGame() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // Draw background
        g.fillRect(0, 0, GAME_WIDTH, GAME_HEIGHT);

        // Draw bird
        g.fillOval(50, birdY, 20, 20);

        // Draw pipe
        g.fillRect(pipeX, 0, PIPE_WIDTH, pipeY);
        g.fillRect(pipeX, pipeY + PIPE_HEIGHT, PIPE_WIDTH, GAME_HEIGHT - pipeY - PIPE_HEIGHT);

        // Draw score
        g.drawString("Score: " + score, 10, 20);
    }

    public boolean checkCollisions() {
        if (birdY < 0 || birdY > GAME_HEIGHT - 20) {
            return true;
        }
        if (pipeX < 70 && pipeX > 30) {
            if (birdY < pipeY || birdY > pipeY + PIPE_HEIGHT) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        this.score = 0;
        this.birdY = GAME_HEIGHT / 2;
        this.birdVelocity = 0;
        this.pipeX = GAME_WIDTH;
        this.pipeY = GAME_HEIGHT / 2;
        this.gameRunning = true;
    }

    public void runTests() {
        // Simple self-test suite
        System.out.println("Running tests...");

        // Test initial conditions
        assert score == 0 : "Initial score should be 0";
        assert birdY == GAME_HEIGHT / 2 : "Initial bird Y position should be half the game height";

        // Test gravity effect
        birdVelocity = 0;
        updateGame();
        assert birdY == GAME_HEIGHT / 2 + GRAVITY : "Bird should fall by gravity after one update";

        // Test jump
        birdVelocity = JUMP_STRENGTH;
        updateGame();
        assert birdY == GAME_HEIGHT / 2 + GRAVITY + JUMP_STRENGTH : "Bird should move up by jump strength after one update";

        // Test pipe movement
        pipeX = GAME_WIDTH;
        updateGame();
        assert pipeX == GAME_WIDTH - 5 : "Pipe should move left by 5 pixels after one update";

        // Test collision detection
        birdY = pipeY - 10;
        pipeX = 60;
        assert checkCollisions() : "Collision detection should return true when bird hits upper pipe";

        birdY = pipeY + PIPE_HEIGHT + 10;
        pipeX = 60;
        assert checkCollisions() : "Collision detection should return true when bird hits lower pipe";

        System.out.println("All tests passed!");
    }
}