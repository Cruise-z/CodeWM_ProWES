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
    private int score;
    private boolean gameRunning;
    private int[] pipeX;
    private int[] pipeYTop;
    private int[] pipeYBottom;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        initializeGame();
    }

    private void initializeGame() {
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        score = 0;
        gameRunning = true;
        pipeX = new int[3];
        pipeYTop = new int[3];
        pipeYBottom = new int[3];
        for (int i = 0; i < 3; i++) {
            pipeX[i] = WIDTH + i * 200;
            pipeYTop[i] = (int) (Math.random() * (HEIGHT - PIPE_GAP - 50)) + 50;
            pipeYBottom[i] = pipeYTop[i] + PIPE_GAP;
        }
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
        g.fillOval(WIDTH / 4, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        for (int i = 0; i < 3; i++) {
            g.fillRect(pipeX[i], 0, PIPE_WIDTH, pipeYTop[i]);
            g.fillRect(pipeX[i], pipeYBottom[i], PIPE_WIDTH, HEIGHT - pipeYBottom[i]);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 50, 50);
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
        if (gameRunning) {
            birdVelocity += GRAVITY;
            birdY += birdVelocity;

            for (int i = 0; i < 3; i++) {
                pipeX[i] -= PIPE_SPEED;
                if (pipeX[i] < -PIPE_WIDTH) {
                    pipeX[i] = WIDTH;
                    pipeYTop[i] = (int) (Math.random() * (HEIGHT - PIPE_GAP - 50)) + 50;
                    pipeYBottom[i] = pipeYTop[i] + PIPE_GAP;
                }
                if (checkCollision(i)) {
                    gameRunning = false;
                }
                if (pipeX[i] == WIDTH / 4 && gameRunning) {
                    score++;
                }
            }
            if (birdY > HEIGHT - BIRD_HEIGHT || birdY < 0) {
                gameRunning = false;
            }
        }
    }

    private boolean checkCollision(int pipeIndex) {
        return (birdX() < pipeX[pipeIndex] + PIPE_WIDTH &&
                birdX() + BIRD_WIDTH > pipeX[pipeIndex] &&
                (birdY() < pipeYTop[pipeIndex] || birdY() + BIRD_HEIGHT > pipeYBottom[pipeIndex]));
    }

    private int birdX() {
        return WIDTH / 4;
    }

    private int birdY() {
        return birdY;
    }

    private void restartGame() {
        timer.stop();
        initializeGame();
        timer.start();
    }

    private void runTests() {
        // Simple self-test suite
        assert checkCollision(0) == false : "Test failed: No collision expected initially";
        System.out.println("All tests passed.");
    }

    public void startGame() {
        JFrame frame = new JFrame("Flappy Bird");
        frame.add(this);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FlappyBird game = new FlappyBird();
            game.startGame();
            game.runTests();
        });
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                birdVelocity = FLAP_STRENGTH;
            } else if (e.getKeyCode() == KeyEvent.VK_R && !gameRunning) {
                restartGame();
            }
        }
    }
}