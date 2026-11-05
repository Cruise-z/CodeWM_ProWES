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

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private int score = 0;
    private boolean gameOver = false;
    private final Timer timer;
    private final Random random;
    private final int[] snakeX = new int[BOARD_WIDTH * BOARD_HEIGHT];
    private final int[] snakeY = new int[BOARD_HEIGHT * BOARD_WIDTH];
    private int snakeLength = 3;
    private int foodX, foodY;
    private char direction = 'R';
    private boolean running = false;

    public SnakeGame() {
        random = new Random();
        setPreferredSize(new Dimension(BOARD_WIDTH * TILE_SIZE, BOARD_HEIGHT * TILE_SIZE));
        setBackground(Color.black);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        startGame();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame game = new SnakeGame();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Headless mode check
        if (Boolean.parseBoolean(System.getProperty("headless", "false"))) {
            game.selfTest();
        }
    }

    public void startGame() {
        placeFood();
        running = true;
        timer = new Timer(DELAY, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
    }

    public void updateGame() {
        if (running) {
            moveSnake(direction);
            checkCollision();
        }
    }

    public void renderGame(Graphics g) {
        if (running) {
            // Draw food
            g.setColor(Color.red);
            g.fillOval(foodX, foodY, TILE_SIZE, TILE_SIZE);

            // Draw snake
            for (int i = 0; i < snakeLength; i++) {
                if (i == 0) {
                    g.setColor(Color.green);
                } else {
                    g.setColor(new Color(45, 180, 0));
                }
                g.fillRect(snakeX[i], snakeY[i], TILE_SIZE, TILE_SIZE);
            }

            // Draw score
            g.setColor(Color.white);
            g.setFont(new Font("Ink Free", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (BOARD_WIDTH * TILE_SIZE - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        } else {
            gameOver(g);
        }
    }

    public void checkCollision() {
        // Check if head collides with body
        for (int i = snakeLength; i > 0; i--) {
            if ((snakeX[0] == snakeX[i]) && (snakeY[0] == snakeY[i])) {
                running = false;
            }
        }

        // Check if head touches left border
        if (snakeX[0] < 0) {
            running = false;
        }

        // Check if head touches right border
        if (snakeX[0] >= BOARD_WIDTH * TILE_SIZE) {
            running = false;
        }

        // Check if head touches top border
        if (snakeY[0] < 0) {
            running = false;
        }

        // Check if head touches bottom border
        if (snakeY[0] >= BOARD_HEIGHT * TILE_SIZE) {
            running = false;
        }

        if (!running) {
            timer.stop();
        }
    }

    public void moveSnake(char direction) {
        for (int i = snakeLength; i > 0; i--) {
            snakeX[i] = snakeX[(i - 1)];
            snakeY[i] = snakeY[(i - 1)];
        }

        switch (direction) {
            case 'U':
                snakeY[0] -= TILE_SIZE;
                break;
            case 'D':
                snakeY[0] += TILE_SIZE;
                break;
            case 'L':
                snakeX[0] -= TILE_SIZE;
                break;
            case 'R':
                snakeX[0] += TILE_SIZE;
                break;
        }
    }

    public void placeFood() {
        foodX = random.nextInt((int) (BOARD_WIDTH * TILE_SIZE / TILE_SIZE)) * TILE_SIZE;
        foodY = random.nextInt((int) (BOARD_HEIGHT * TILE_SIZE / TILE_SIZE)) * TILE_SIZE;
    }

    public void gameOver(Graphics g) {
        gameOver = true;
        g.setColor(Color.red);
        g.setFont(new Font("Ink Free", Font.BOLD, 40));
        FontMetrics metrics1 = getFontMetrics(g.getFont());
        g.drawString("Game Over", (BOARD_WIDTH * TILE_SIZE - metrics1.stringWidth("Game Over")) / 2, BOARD_HEIGHT * TILE_SIZE / 2);

        g.setColor(Color.red);
        g.setFont(new Font("Ink Free", Font.BOLD, 40));
        FontMetrics metrics2 = getFontMetrics(g.getFont());
        g.drawString("Score: " + score, (BOARD_WIDTH * TILE_SIZE - metrics2.stringWidth("Score: " + score)) / 2, BOARD_HEIGHT * TILE_SIZE / 2 + g.getFont().getSize());
    }

    public boolean selfTest() {
        // Basic self-test for the game logic
        System.out.println("Running self-tests...");

        // Test initial state
        if (gameOver || score != 0 || snakeLength != 3) {
            System.err.println("Self-test failed: Initial state is incorrect.");
            return false;
        }

        // Test food placement
        placeFood();
        if (foodX % TILE_SIZE != 0 || foodY % TILE_SIZE != 0) {
            System.err.println("Self-test failed: Food placement is incorrect.");
            return false;
        }

        // Test snake movement
        moveSnake('R');
        if (snakeX[0] != TILE_SIZE || snakeY[0] != 0) {
            System.err.println("Self-test failed: Snake movement is incorrect.");
            return false;
        }

        // Test collision detection
        snakeX[1] = snakeX[0];
        snakeY[1] = snakeY[0];
        checkCollision();
        if (running) {
            System.err.println("Self-test failed: Collision detection is incorrect.");
            return false;
        }

        System.out.println("All self-tests passed successfully.");
        return true;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            updateGame();
        }
        repaint();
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
}