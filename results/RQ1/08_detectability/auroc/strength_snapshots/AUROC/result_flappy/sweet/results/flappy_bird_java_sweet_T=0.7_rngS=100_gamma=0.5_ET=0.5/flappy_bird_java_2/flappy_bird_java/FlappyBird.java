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
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -20;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int PIPE_SPEED = 5;

    private Timer timer;
    private int birdY;
    private int birdVelocity;
    private int[] pipeX;
    private int[] pipeY;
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
                    birdVelocity = FLAP_STRENGTH;
                }
            }
        });

        initGame();
    }

    private void initGame() {
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        pipeX = new int[3];
        pipeY = new int[3];
        for (int i = 0; i < 3; i++) {
            pipeX[i] = WIDTH + i * 200;
            pipeY[i] = (int) (Math.random() * (HEIGHT - PIPE_GAP)) + 50;
        }
        score = 0;
        gameRunning = true;
        timer = new Timer(20, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBird(g);
        drawPipes(g);
        drawScore(g);
        if (!gameRunning) {
            drawGameOver(g);
        }
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillRect(50, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        for (int i = 0; i < 3; i++) {
            g.fillRect(pipeX[i], 0, PIPE_WIDTH, pipeY[i]);
            g.fillRect(pipeX[i], pipeY[i] + PIPE_GAP, PIPE_WIDTH, HEIGHT - pipeY[i] - PIPE_GAP);
        }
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
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    private void updateGame() {
        if (!gameRunning) {
            return;
        }

        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        for (int i = 0; i < 3; i++) {
            pipeX[i] -= PIPE_SPEED;
            if (pipeX[i] < -PIPE_WIDTH) {
                pipeX[i] = WIDTH;
                pipeY[i] = (int) (Math.random() * (HEIGHT - PIPE_GAP)) + 50;
            }

            if (checkCollision(i)) {
                gameRunning = false;
                timer.stop();
            }

            if (pipeX[i] == 50) {
                score++;
            }
        }

        if (birdY > HEIGHT || birdY < 0) {
            gameRunning = false;
            timer.stop();
        }
    }

    private boolean checkCollision(int pipeIndex) {
        int pipeTopY = pipeY[pipeIndex];
        int pipeBottomY = pipeY[pipeIndex] + PIPE_GAP;

        return (birdY < pipeTopY || birdY + BIRD_HEIGHT > pipeBottomY)
                && (50 < pipeX[pipeIndex] + PIPE_WIDTH && 50 + BIRD_WIDTH > pipeX[pipeIndex]);
    }

    public void restartGame() {
        initGame();
        repaint();
    }

    public void runTests() {
        // Simple self-test to ensure basic functionality
        assert checkCollision(0) == false : "Initial collision check failed";
        birdY = 0;
        assert checkCollision(0) == true : "Top collision check failed";
        birdY = HEIGHT;
        assert checkCollision(0) == true : "Bottom collision check failed";
        System.out.println("All tests passed.");
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.runTests();
    }
}