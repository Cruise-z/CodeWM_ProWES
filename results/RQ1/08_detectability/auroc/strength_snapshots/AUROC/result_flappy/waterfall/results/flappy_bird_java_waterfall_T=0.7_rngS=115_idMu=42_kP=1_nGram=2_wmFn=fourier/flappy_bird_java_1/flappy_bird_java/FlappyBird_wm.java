import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FlappyBird extends JPanel implements ActionListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BIRD_WIDTH = 34;
    private static final int BIRD_HEIGHT = 24;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -15;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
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

        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        score = 0;
        gameRunning = true;

        initPipes();
        timer = new Timer(20, this);
        timer.start();
    }

    private void initPipes() {
        for (int i = 0; i < pipeX.length; i++) {
            pipeX[i] = WIDTH + i * (WIDTH / 2);
            pipeY[i] = (int) (Math.random() * (HEIGHT - PIPE_GAP)) + PIPE_GAP / 2;
        }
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
        g.fillRect(birdX, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        for (int i = 0; i < pipeX.length; i++) {
            g.fillRect(pipeX[i], 0, PIPE_WIDTH, pipeY[i] - PIPE_GAP / 2);
            g.fillRect(pipeX[i], pipeY[i] + PIPE_GAP / 2, PIPE_WIDTH, HEIGHT);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 20);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            repaint();
        }
    }

    private void updateGame() {
        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        for (int i = 0; i < pipeX.length; i++) {
            pipeX[i] -= PIPE_SPEED;
            if (pipeX[i] < -PIPE_WIDTH) {
                pipeX[i] = WIDTH;
                pipeY[i] = (int) (Math.random() * (HEIGHT - PIPE_GAP)) + PIPE_GAP / 2;
                score++;
            }
        }

        if (checkCollisions()) {
            gameRunning = false;
        }
    }

    private boolean checkCollisions() {
        if (birdY < 0 || birdY > HEIGHT - BIRD_HEIGHT) {
            return true;
        }
        for (int i = 0; i < pipeX.length; i++) {
            if (birdX < pipeX[i] + PIPE_WIDTH && birdX + BIRD_WIDTH > pipeX[i]) {
                if (birdY < pipeY[i] - PIPE_GAP / 2 || birdY + BIRD_HEIGHT > pipeY[i] + PIPE_GAP / 2) {
                    return true;
                }
            }
        }
        return false;
    }

    private void restartGame() {
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        score = 0;
        initPipes();
        gameRunning = true;
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                if (gameRunning) {
                    birdVelocity = JUMP_STRENGTH;
                } else {
                    restartGame();
                }
            }
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird flappyBird = new FlappyBird();
        frame.add(flappyBird);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    public void runTests() {
        // Placeholder for future tests
    }
}