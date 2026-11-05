import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Random;

public class SnakeGame extends JPanel implements ActionListener {
    private static final int BOARD_WIDTH = 30;
    private static final int BOARD_HEIGHT = 30;
    private static final int TILE_SIZE = 15;
    private static final int DELAY = 140;
    private static final int INITIAL_SNAKE_LENGTH = 3;
    private static final Random RANDOM = new Random();

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private final int[] snakeX = new int[BOARD_WIDTH * BOARD_HEIGHT];
    private final int[] snakeY = new int[BOARD_HEIGHT * BOARD_WIDTH];
    private int snakeLength = INITIAL_SNAKE_LENGTH;
    private int foodX;
    private int foodY;
    private int score = 0;
    private boolean gameOver = false;
    private char direction = 'R'; // R (Right), L (Left), U (Up), D (Down)
    private Timer timer;
    private boolean running = true;

    public SnakeGame() {
        setPreferredSize(new Dimension(BOARD_WIDTH * TILE_SIZE, BOARD_HEIGHT * TILE_SIZE));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        initializeGame();
        startGame();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame snakeGame = new SnakeGame();
        frame.add(snakeGame);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        snakeGame.selfTest(); // Run self-test to ensure game functionality
    }

    public void startGame() {
        placeFood();
        timer = new Timer(DELAY, this);
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            updateGame();
            checkCollision();
            repaint();
        }
    }

    public void updateGame() {
        if (!gameOver) {
            moveSnake(String.valueOf(direction));
            if ((snakeX[0] == foodX) && (snakeY[0] == foodY)) {
                snakeLength++;
                score++;
                placeFood();
            }
        }
    }

    public void renderGame(Graphics g) {
        if (!gameOver) {
            // Draw food
            g.setColor(Color.RED);
            g.fillOval(foodX, foodY, TILE_SIZE, TILE_SIZE);

            // Draw snake
            for (int i = 0; i < snakeLength; i++) {
                if (i == 0) {
                    g.setColor(Color.GREEN); // Head color
                } else {
                    g.setColor(new Color(45, 180, 0)); // Body color
                }
                g.fillRect(snakeX[i], snakeY[i], TILE_SIZE, TILE_SIZE);
            }

            // Draw score
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (BOARD_WIDTH * TILE_SIZE - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        } else {
            gameOver(g);
        }
    }

    public void checkCollision() {
        // Check if head collides with body
        for (int i = snakeLength; i > 0; i--) {
            if ((i > 4) && (snakeX[0] == snakeX[i]) && (snakeY[0] == snakeY[i])) {
                gameOver = true;
            }
        }

        // Check if head touches left border
        if (snakeX[0] < 0) {
            gameOver = true;
        }

        // Check if head touches right border
        if (snakeX[0] >= BOARD_WIDTH * TILE_SIZE) {
            gameOver = true;
        }

        // Check if head touches top border
        if (snakeY[0] < 0) {
            gameOver = true;
        }

        // Check if head touches bottom border
        if (snakeY[0] >= BOARD_HEIGHT * TILE_SIZE) {
            gameOver = true;
        }

        if (gameOver) {
            timer.stop();
        }
    }

    public void moveSnake(String direction) {
        for (int i = snakeLength; i > 0; i--) {
            snakeX[i] = snakeX[(i - 1)];
            snakeY[i] = snakeY[(i - 1)];
        }

        switch (direction) {
            case "R":
                snakeX[0] += TILE_SIZE;
                break;
            case "L":
                snakeX[0] -= TILE_SIZE;
                break;
            case "U":
                snakeY[0] -= TILE_SIZE;
                break;
            case "D":
                snakeY[0] += TILE_SIZE;
                break;
        }
    }

    public void placeFood() {
        foodX = RANDOM.nextInt((int) (BOARD_WIDTH * TILE_SIZE / TILE_SIZE)) * TILE_SIZE;
        foodY = RANDOM.nextInt((int) (BOARD_HEIGHT * TILE_SIZE / TILE_SIZE)) * TILE_SIZE;
    }

    public boolean selfTest() {
        // Basic self-test to ensure game components are initialized correctly
        if (snakeLength != INITIAL_SNAKE_LENGTH) {
            System.err.println("Self-test failed: Initial snake length incorrect.");
            return false;
        }
        if (score != 0) {
            System.err.println("Self-test failed: Initial score incorrect.");
            return false;
        }
        if (timer == null) {
            System.err.println("Self-test failed: Timer not initialized.");
            return false;
        }
        if (!running) {
            System.err.println("Self-test failed: Game not running.");
            return false;
        }
        System.out.println("Self-test passed successfully.");
        return true;
    }

    private void gameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 75));
        FontMetrics metrics1 = getFontMetrics(g.getFont());
        g.drawString("Game Over", (BOARD_WIDTH * TILE_SIZE - metrics1.stringWidth("Game Over")) / 2, BOARD_HEIGHT * TILE_SIZE / 2);

        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        FontMetrics metrics2 = getFontMetrics(g.getFont());
        g.drawString("Score: " + score, (BOARD_WIDTH * TILE_SIZE - metrics2.stringWidth("Score: " + score)) / 2, BOARD_HEIGHT * TILE_SIZE / 2 + g.getFont().getSize());
    }

    private void initializeGame() {
        snakeX[0] = BOARD_WIDTH / 2 * TILE_SIZE;
        snakeY[0] = BOARD_HEIGHT / 2 * TILE_SIZE;
        for (int i = 1; i < INITIAL_SNAKE_LENGTH; i++) {
            snakeX[i] = snakeX[0] - i * TILE_SIZE;
            snakeY[i] = snakeY[0];
        }
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_LEFT:
                    if (direction != 'R') {
                        direction = 'L';
                    }
                    break;
                case KeyEvent.VK_RIGHT:
                    if (direction != 'L') {
                        direction = 'R';
                    }
                    break;
                case KeyEvent.VK_UP:
                    if (direction != 'D') {
                        direction = 'U';
                    }
                    break;
                case KeyEvent.VK_DOWN:
                    if (direction != 'U') {
                        direction = 'D';
                    }
                    break;
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
    }
}