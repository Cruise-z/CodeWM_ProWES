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
    private static final int FOOD_COLOR = Color.RED.getRGB();
    private static final int SNAKE_COLOR = Color.GREEN.getRGB();

    private int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private int score = 0;
    private boolean gameOver = false;
    private int snakeLength = INITIAL_SNAKE_LENGTH;
    private int[] snakeX = new int[BOARD_WIDTH * BOARD_HEIGHT];
    private int[] snakeY = new int[BOARD_HEIGHT * BOARD_WIDTH];
    private int foodX, foodY;
    private char direction = 'R';
    private Timer timer;
    private boolean inHeadlessMode = false;

    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame();
        snakeGame.inHeadlessMode = "headless".equals(System.getProperty("mode"));
        snakeGame.startGame();
        if (!snakeGame.inHeadlessMode) {
            snakeGame.selfTest();
        }
    }

    public void startGame() {
        initializeSnakePosition();
        placeFood();
        setFocusable(true);
        addKeyListener(new TAdapter());
        if (!inHeadlessMode) {
            timer = new Timer(DELAY, this);
            timer.start();
        }
    }

    private void initializeSnakePosition() {
        snakeX[0] = BOARD_WIDTH / 2;
        snakeY[0] = BOARD_HEIGHT / 2;
        for (int i = 1; i < INITIAL_SNAKE_LENGTH; i++) {
            snakeX[i] = snakeX[0] - i;
            snakeY[i] = snakeY[0];
        }
    }

    public void updateGame() {
        if (!gameOver) {
            checkCollision();
            moveSnake(String.valueOf(direction));
            checkFoodCollision();
        }
    }

    private void checkCollision() {
        // Check if snake collides with itself
        for (int i = snakeLength; i > 0; i--) {
            if ((i > 4) && (snakeX[0] == snakeX[i]) && (snakeY[0] == snakeY[i])) {
                gameOver = true;
            }
        }

        // Check if snake collides with wall
        if (snakeX[0] >= BOARD_WIDTH || snakeX[0] < 0 || snakeY[0] >= BOARD_HEIGHT || snakeY[0] < 0) {
            gameOver = true;
        }

        if (gameOver) {
            timer.stop();
        }
    }

    private void moveSnake(String direction) {
        for (int i = snakeLength; i > 0; i--) {
            snakeX[i] = snakeX[(i - 1)];
            snakeY[i] = snakeY[(i - 1)];
        }

        switch (direction) {
            case "U":
                snakeY[0]--;
                break;
            case "D":
                snakeY[0]++;
                break;
            case "L":
                snakeX[0]--;
                break;
            case "R":
                snakeX[0]++;
                break;
        }
    }

    private void checkFoodCollision() {
        if ((snakeX[0] == foodX) && (snakeY[0] == foodY)) {
            snakeLength++;
            score += 10;
            placeFood();
        }
    }

    public void renderGame() {
        if (!inHeadlessMode) {
            repaint();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    private void draw(Graphics g) {
        if (!gameOver) {
            // Draw food
            g.setColor(Color.RED);
            g.fillOval(foodX * TILE_SIZE, foodY * TILE_SIZE, TILE_SIZE, TILE_SIZE);

            // Draw snake
            for (int i = 0; i < snakeLength; i++) {
                if (i == 0) {
                    g.setColor(Color.GREEN);
                } else {
                    g.setColor(new Color(45, 180, 0));
                }
                g.fillRect(snakeX[i] * TILE_SIZE, snakeY[i] * TILE_SIZE, TILE_SIZE, TILE_SIZE);
            }

            // Draw score
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 14));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (BOARD_WIDTH * TILE_SIZE - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());

        } else {
            gameOverMessage(g);
        }
    }

    private void gameOverMessage(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * TILE_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * TILE_SIZE / 2);
    }

    public void placeFood() {
        Random random = new Random();
        foodX = random.nextInt((int) (BOARD_WIDTH));
        foodY = random.nextInt((int) (BOARD_HEIGHT));

        for (int i = snakeLength; i > 0; i--) {
            if (foodX == snakeX[i] && foodY == snakeY[i]) {
                placeFood();
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
        }
        renderGame();
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (!direction.equals("R"))) {
                direction = 'L';
            }

            if ((key == KeyEvent.VK_RIGHT) && (!direction.equals("L"))) {
                direction = 'R';
            }

            if ((key == KeyEvent.VK_UP) && (!direction.equals("D"))) {
                direction = 'U';
            }

            if ((key == KeyEvent.VK_DOWN) && (!direction.equals("U"))) {
                direction = 'D';
            }
        }
    }

    public boolean selfTest() {
        // Basic self-test to ensure the game can start and handle basic game mechanics
        System.out.println("Running self-test...");

        // Initialize game state
        initializeSnakePosition();
        placeFood();
        gameOver = false;

        // Test basic movements
        moveSnake("R");
        if (snakeX[0] != INITIAL_SNAKE_LENGTH) {
            System.err.println("Self-test failed: Right movement incorrect.");
            return false;
        }

        moveSnake("U");
        if (snakeY[0] != 0) {
            System.err.println("Self-test failed: Up movement incorrect.");
            return false;
        }

        // Test collision with wall
        gameOver = false;
        for (int i = 0; i <= BOARD_WIDTH; i++) {
            moveSnake("R");
        }
        if (!gameOver) {
            System.err.println("Self-test failed: Wall collision detection incorrect.");
            return false;
        }

        // Test collision with self
        gameOver = false;
        initializeSnakePosition();
        snakeX[2] = snakeX[0];
        snakeY[2] = snakeY[0];
        checkCollision();
        if (!gameOver) {
            System.err.println("Self-test failed: Self-collision detection incorrect.");
            return false;
        }

        System.out.println("Self-test passed successfully!");
        return true;
    }
}