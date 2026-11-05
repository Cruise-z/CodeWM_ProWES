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
            pipeY[i] = (int) (Math.random() * (HEIGHT - PIPE_GAP - GROUND_HEIGHT)) + GROUND_HEIGHT;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBackground(g);
        drawBird(g);
        drawPipes(g);
        drawScore(g);
        if (!gameRunning) {
            drawGameOver(g);
        }
    }

    private void drawBackground(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(birdX, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN.darker());
        for (int i = 0; i < 3; i++) {
            g.fillRect(pipeX[i], 0, PIPE_WIDTH, pipeY[i]);
            g.fillRect(pipeX[i], pipeY[i] + PIPE_GAP, PIPE_WIDTH, HEIGHT - pipeY[i] - PIPE_GAP - GROUND_HEIGHT);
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
        g.drawString("Game Over!", WIDTH / 2 - 120, HEIGHT / 2);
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

        for (int i = 0; i < 3; i++) {
            pipeX[i] -= PIPE_SPEED;
            if (pipeX[i] < -PIPE_WIDTH) {
                pipeX[i] = WIDTH;
                pipeY[i] = (int) (Math.random() * (HEIGHT - PIPE_GAP - GROUND_HEIGHT)) + GROUND_HEIGHT;
            }
            if (checkCollisions(i)) {
                gameRunning = false;
                timer.stop();
            }
            if (birdX > pipeX[i] + PIPE_WIDTH && birdX < pipeX[i] + PIPE_WIDTH + PIPE_SPEED) {
                score++;
            }
        }

        if (birdY >= HEIGHT - GROUND_HEIGHT - BIRD_SIZE || birdY <= 0) {
            gameRunning = false;
            timer.stop();
        }
    }

    private boolean checkCollisions(int pipeIndex) {
        return (birdX < pipeX[pipeIndex] + PIPE_WIDTH &&
                birdX + BIRD_SIZE > pipeX[pipeIndex] &&
                (birdY < pipeY[pipeIndex] || birdY + BIRD_SIZE > pipeY[pipeIndex] + PIPE_GAP));
    }

    private void restartGame() {
        initializeGame();
        timer.restart();
    }

    private void runTests() {
        // Placeholder for tests
        System.out.println("Running tests...");
        // Add test cases here
    }

    public void startGame() {
        if (!gameRunning) {
            restartGame();
        }
    }

    public void updateGame() {
        // Update game state, called by actionPerformed
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        // Collision detection, called by actionPerformed
        return false;
    }

    public void restartGame() {
        if (!gameRunning) {
            initializeGame();
            timer.restart();
        }
    }

    public void runTests() {
        // Placeholder for tests
        System.out.println("Running tests...");
        // Add test cases here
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

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                birdVelocity = -FLAP_STRENGTH;
            } else if (e.getKeyCode() == KeyEvent.VK_R && !gameRunning) {
                restartGame();
            }
        }
    }
}