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
    private static final int JUMP_STRENGTH = -20;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int PIPE_SPEED = 5;

    private Timer timer;
    private int birdY;
    private int velocity;
    private int score;
    private boolean gameRunning;
    private int[] pipeX = new int[3];
    private int[] pipeY = new int[3];

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        resetPipes();
        birdY = HEIGHT / 2;
        velocity = 0;
        score = 0;
        gameRunning = true;
        timer = new Timer(20, this);
        timer.start();
    }

    public static void main(String[] args) {
        FlappyBird flappyBird = new FlappyBird();
        JFrame frame = new JFrame("Flappy Bird Game");
        frame.add(flappyBird);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        flappyBird.startGame();
    }

    public void startGame() {
        // Game initialization can be done here if needed
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            repaint();
        }
    }

    public void updateGame() {
        birdY += velocity;
        velocity += GRAVITY;

        for (int i = 0; i < pipeX.length; i++) {
            pipeX[i] -= PIPE_SPEED;
            if (pipeX[i] < -PIPE_WIDTH) {
                pipeX[i] = WIDTH;
                pipeY[i] = (int) (Math.random() * (HEIGHT - PIPE_GAP));
            }
        }

        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }
    }

    public void renderGame(Graphics g) {
        g.setColor(Color.ORANGE);
        for (int i = 0; i < pipeX.length; i++) {
            g.fillRect(pipeX[i], 0, PIPE_WIDTH, pipeY[i]);
            g.fillRect(pipeX[i], pipeY[i] + PIPE_GAP, PIPE_WIDTH, HEIGHT - pipeY[i] - PIPE_GAP);
        }

        g.setColor(Color.YELLOW);
        g.fillRect(WIDTH / 2 - BIRD_WIDTH / 2, birdY, BIRD_WIDTH, BIRD_HEIGHT);

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 20);

        if (!gameRunning) {
            g.setFont(new Font("Arial", Font.BOLD, 50));
            g.drawString("Game Over!", WIDTH / 2 - 100, HEIGHT / 2);
        }
    }

    public boolean checkCollisions() {
        for (int i = 0; i < pipeX.length; i++) {
            if (birdY < 0 || birdY + BIRD_HEIGHT > HEIGHT ||
                (birdX() >= pipeX[i] && birdX() <= pipeX[i] + PIPE_WIDTH &&
                 (birdY <= pipeY[i] || birdY + BIRD_HEIGHT >= pipeY[i] + PIPE_GAP))) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        birdY = HEIGHT / 2;
        velocity = 0;
        score = 0;
        resetPipes();
        gameRunning = true;
        timer.start();
    }

    public void runTests() {
        // Self-test suite can be implemented here
    }

    private int birdX() {
        return WIDTH / 2 - BIRD_WIDTH / 2;
    }

    private void resetPipes() {
        for (int i = 0; i < pipeX.length; i++) {
            pipeX[i] = WIDTH + i * (WIDTH / 3);
            pipeY[i] = (int) (Math.random() * (HEIGHT - PIPE_GAP));
        }
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                velocity = JUMP_STRENGTH;
            } else if (e.getKeyCode() == KeyEvent.VK_ENTER && !gameRunning) {
                restartGame();
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
    }
}