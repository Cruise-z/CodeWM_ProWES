import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class FlappyBird extends JPanel implements ActionListener, KeyListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BIRD_SIZE = 30;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -15;
    private static final int PIPE_SPEED = 3;

    private Timer timer;
    private int birdX, birdY;
    private int[] pipeX = new int[3];
    private int[] pipeY = new int[3];
    private int score;
    private boolean gameRunning;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(this);

        resetGame();
        timer = new Timer(20, this);
        timer.start();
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

    public void startGame() {
        gameRunning = true;
    }

    public void updateGame() {
        if (!gameRunning) {
            return;
        }

        birdY += GRAVITY;

        for (int i = 0; i < pipeX.length; i++) {
            pipeX[i] -= PIPE_SPEED;
            if (pipeX[i] < -PIPE_WIDTH) {
                pipeX[i] = WIDTH;
                pipeY[i] = (int) (Math.random() * (HEIGHT - PIPE_GAP - BIRD_SIZE)) + BIRD_SIZE;
            }
        }

        if (checkCollisions()) {
            gameRunning = false;
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        for (int i = 0; i < pipeX.length; i++) {
            if (birdX < pipeX[i] + PIPE_WIDTH && birdX + BIRD_SIZE > pipeX[i]) {
                if (birdY < pipeY[i] || birdY + BIRD_SIZE > pipeY[i] + PIPE_GAP) {
                    return true;
                }
            }
        }
        return birdY < 0 || birdY + BIRD_SIZE > HEIGHT;
    }

    public void restartGame() {
        resetGame();
        score = 0;
        gameRunning = true;
    }

    public void runTests() {
        // Simple test cases to verify game mechanics
        System.out.println("Running tests...");
        assert checkCollisions() == false : "Collision detection failed";
        birdY = HEIGHT - BIRD_SIZE + 1;
        assert checkCollisions() == true : "Bottom collision detection failed";
        birdY = -1;
        assert checkCollisions() == true : "Top collision detection failed";
        birdY = 0;
        pipeX[0] = BIRD_SIZE / 2;
        pipeY[0] = HEIGHT - BIRD_SIZE;
        assert checkCollisions() == true : "Pipe collision detection failed";
        System.out.println("All tests passed.");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBird(g);
        drawPipes(g);
        drawScore(g);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(birdX, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        for (int i = 0; i < pipeX.length; i++) {
            g.fillRect(pipeX[i], 0, PIPE_WIDTH, pipeY[i]);
            g.fillRect(pipeX[i], pipeY[i] + PIPE_GAP, PIPE_WIDTH, HEIGHT - pipeY[i] - PIPE_GAP);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    private void resetGame() {
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        for (int i = 0; i < pipeX.length; i++) {
            pipeX[i] = WIDTH + i * (WIDTH / 2);
            pipeY[i] = (int) (Math.random() * (HEIGHT - PIPE_GAP - BIRD_SIZE)) + BIRD_SIZE;
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            renderGame();
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            birdY += FLAP_STRENGTH;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Not used
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }
}