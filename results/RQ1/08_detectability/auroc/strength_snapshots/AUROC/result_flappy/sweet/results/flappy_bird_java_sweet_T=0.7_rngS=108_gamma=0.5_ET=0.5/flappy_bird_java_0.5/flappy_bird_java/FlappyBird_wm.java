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
    private static final int PIPE_WIDTH = 80;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = 20;
    private static final int PIPE_SPEED = 5;

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private int birdX, birdY;
    private int pipeX, pipeY;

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
        initializeGame();
    }

    public void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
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
        score = 0;
        gameRunning = true;
        initializeGame();
        timer = new Timer(20, this);
        timer.start();
    }

    private void initializeGame() {
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        pipeX = WIDTH;
        pipeY = (int) (Math.random() * (HEIGHT - PIPE_GAP - 50)) + 25;
    }

    public void updateGame() {
        if (!gameRunning) return;

        birdY += GRAVITY;
        pipeX -= PIPE_SPEED;

        if (pipeX < -PIPE_WIDTH) {
            pipeX = WIDTH;
            pipeY = (int) (Math.random() * (HEIGHT - PIPE_GAP - 50)) + 25;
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

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBird(g);
        drawPipe(g);
        drawScore(g);
        if (!gameRunning) {
            drawGameOver(g);
        }
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillRect(birdX, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawPipe(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(pipeX, 0, PIPE_WIDTH, pipeY);
        g.fillRect(pipeX, pipeY + PIPE_GAP, PIPE_WIDTH, HEIGHT - pipeY - PIPE_GAP);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 48));
        g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Press SPACE to Restart", WIDTH / 2 - 150, HEIGHT / 2 + 50);
    }

    public boolean checkCollisions() {
        if (birdY >= HEIGHT || birdY <= 0) {
            return true;
        }
        if (birdX + BIRD_WIDTH > pipeX && birdX < pipeX + PIPE_WIDTH) {
            if (birdY < pipeY || birdY + BIRD_HEIGHT > pipeY + PIPE_GAP) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        if (!gameRunning && timer != null) {
            timer.restart();
            startGame();
        }
    }

    public void runTests() {
        // Simple test to ensure the game starts and ends correctly
        startGame();
        if (!gameRunning) {
            System.out.println("Test failed: Game did not start.");
            return;
        }
        birdY = HEIGHT; // Force collision with ground
        updateGame();
        if (gameRunning) {
            System.out.println("Test failed: Game did not end after collision.");
            return;
        }
        System.out.println("All tests passed.");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
    }
}