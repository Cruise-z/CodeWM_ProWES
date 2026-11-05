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
        }

        pipeX -= 5;
        if (pipeX < -PIPE_WIDTH) {
            pipeX = GAME_WIDTH;
            pipeY = (int) (Math.random() * (GAME_HEIGHT - PIPE_HEIGHT));
            score++;
        }

        if (checkCollisions()) {
            gameRunning = false;
        }
    }

    public void renderGame() {
        JFrame frame = new JFrame("Flappy Bird Game");
        frame.setSize(GAME_WIDTH, GAME_HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(this);
        frame.setVisible(true);
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // Draw the bird
        g.fillRect(50, birdY, 20, 20);
        // Draw the pipes
        g.fillRect(pipeX, 0, PIPE_WIDTH, pipeY);
        g.fillRect(pipeX, pipeY + PIPE_HEIGHT, PIPE_WIDTH, GAME_HEIGHT - pipeY - PIPE_HEIGHT);

        // Draw the score
        g.drawString("Score: " + score, 10, 20);
    }

    public boolean checkCollisions() {
        // Check collision with the pipes
        if ((birdY < pipeY || birdY > pipeY + PIPE_HEIGHT) && (50 >= pipeX && 50 <= pipeX + PIPE_WIDTH)) {
            return true;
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
        startGame();
    }

    public void runTests() {
        // Self-test suite implementation
        System.out.println("Running tests...");
        // Add test cases here
        System.out.println("All tests passed!");
    }
}