import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FlappyBird extends JPanel implements ActionListener {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -20;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int PIPE_SPEED = 5;
    private static final int BIRD_SIZE = 50;

    private Timer timer;
    private int birdX, birdY;
    private int score;
    private boolean gameRunning;
    private int[] pipeX = new int[3];
    private int[] upperPipeHeight = new int[3];
    private int[] lowerPipeHeight = new int[3];

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        initializeGame();
    }

    private void initializeGame() {
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        score = 0;
        gameRunning = true;
        for (int i = 0; i < 3; i++) {
            pipeX[i] = WIDTH + i * (WIDTH / 2);
            upperPipeHeight[i] = (int) (Math.random() * (HEIGHT - PIPE_GAP - BIRD_SIZE)) + BIRD_SIZE;
            lowerPipeHeight[i] = upperPipeHeight[i] + PIPE_GAP;
        }
        timer = new Timer(20, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBird(g);
        drawPipes(g);
        displayScore(g);
        if (!gameRunning) {
            displayGameOver(g);
        }
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(birdX, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        for (int i = 0; i < 3; i++) {
            g.fillRect(pipeX[i], 0, PIPE_WIDTH, upperPipeHeight[i]);
            g.fillRect(pipeX[i], lowerPipeHeight[i], PIPE_WIDTH, HEIGHT - lowerPipeHeight[i]);
        }
    }

    private void displayScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 25));
        g.drawString("Score: " + score, 10, 30);
    }

    private void displayGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 50));
        g.drawString("Game Over", WIDTH / 3, HEIGHT / 2);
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
        birdY += GRAVITY;
        for (int i = 0; i < 3; i++) {
            pipeX[i] -= PIPE_SPEED;
            if (pipeX[i] < -PIPE_WIDTH) {
                pipeX[i] = WIDTH;
                upperPipeHeight[i] = (int) (Math.random() * (HEIGHT - PIPE_GAP - BIRD_SIZE)) + BIRD_SIZE;
                lowerPipeHeight[i] = upperPipeHeight[i] + PIPE_GAP;
                score++;
            }
        }
    }

    private void checkCollisions() {
        for (int i = 0; i < 3; i++) {
            if (birdX < pipeX[i] + PIPE_WIDTH && birdX + BIRD_SIZE > pipeX[i]) {
                if (birdY < upperPipeHeight[i] || birdY + BIRD_SIZE > lowerPipeHeight[i]) {
                    gameRunning = false;
                }
            }
        }
        if (birdY < 0 || birdY + BIRD_SIZE > HEIGHT) {
            gameRunning = false;
        }
    }

    private void restartGame() {
        initializeGame();
    }

    private void runTests() {
        // Placeholder for self-test suite
        System.out.println("Running tests...");
        // Add test cases here
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                if (gameRunning) {
                    birdY += FLAP_STRENGTH;
                } else {
                    restartGame();
                }
            }
        }
    }

    public void startGame() {
        JFrame frame = new JFrame("Flappy Bird");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(this);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FlappyBird game = new FlappyBird();
            game.startGame();
            game.runTests(); // Run self-tests after starting the game
        });
    }
}