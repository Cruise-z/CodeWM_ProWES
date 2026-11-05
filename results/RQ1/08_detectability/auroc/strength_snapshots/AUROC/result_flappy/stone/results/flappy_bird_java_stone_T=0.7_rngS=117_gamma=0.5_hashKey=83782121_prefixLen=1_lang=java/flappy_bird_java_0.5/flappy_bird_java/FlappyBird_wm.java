import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FlappyBird extends JPanel implements ActionListener {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int GROUND_HEIGHT = 50;
    private static final int BIRD_SIZE = 30;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = 15;
    private static final int PIPE_SPEED = 5;

    private Timer timer;
    private int birdX, birdY, birdVelocity;
    private int[] pipeX = new int[3];
    private int[] pipeY = new int[3];
    private int score;
    private boolean gameRunning;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        initializeGame();
        timer = new Timer(20, this);
        timer.start();
    }

    private void initializeGame() {
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        score = 0;
        gameRunning = true;
        for (int i = 0; i < 3; i++) {
            pipeX[i] = WIDTH + i * 200;
            pipeY[i] = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - PIPE_GAP)) + PIPE_GAP / 2;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBird(g);
        drawPipes(g);
        drawGround(g);
        drawScore(g);
        if (!gameRunning) {
            drawGameOver(g);
        }
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(birdX, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        for (int i = 0; i < 3; i++) {
            g.fillRect(pipeX[i], 0, PIPE_WIDTH, pipeY[i] - PIPE_GAP / 2);
            g.fillRect(pipeX[i], pipeY[i] + PIPE_GAP / 2, PIPE_WIDTH, HEIGHT - pipeY[i] - PIPE_GAP / 2 - GROUND_HEIGHT);
        }
    }

    private void drawGround(Graphics g) {
        g.setColor(Color.ORANGE);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);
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
        g.drawString("Press Space to Restart", WIDTH / 2 - 150, HEIGHT / 2 + 50);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            checkCollisions();
        }
        repaint();
    }

    private void updateGame() {
        birdVelocity += GRAVITY;
        birdY += birdVelocity;
        for (int i = 0; i < 3; i++) {
            pipeX[i] -= PIPE_SPEED;
            if (pipeX[i] < -PIPE_WIDTH) {
                pipeX[i] = WIDTH;
                pipeY[i] = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - PIPE_GAP)) + PIPE_GAP / 2;
                score++;
            }
        }
    }

    private void checkCollisions() {
        for (int i = 0; i < 3; i++) {
            if (birdX < pipeX[i] + PIPE_WIDTH && birdX + BIRD_SIZE > pipeX[i]) {
                if (birdY < pipeY[i] - PIPE_GAP / 2 || birdY + BIRD_SIZE > pipeY[i] + PIPE_GAP / 2) {
                    gameRunning = false;
                }
            }
        }
        if (birdY + BIRD_SIZE >= HEIGHT - GROUND_HEIGHT) {
            gameRunning = false;
        }
    }

    private void restartGame() {
        initializeGame();
    }

    private void runTests() {
        // Placeholder for self-test suite
        System.out.println("Running tests...");
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                if (gameRunning) {
                    birdVelocity = -FLAP_STRENGTH;
                } else {
                    restartGame();
                }
            }
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.runTests();
    }
}