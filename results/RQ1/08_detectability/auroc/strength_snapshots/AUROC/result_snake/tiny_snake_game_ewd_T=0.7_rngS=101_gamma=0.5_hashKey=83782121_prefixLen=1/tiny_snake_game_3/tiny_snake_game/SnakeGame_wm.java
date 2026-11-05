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
    private static final int INITIAL_SNAKE_LENGTH = 3;
    private static final int DELAY = 150;

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private final Random random = new Random();
    private final Timer timer = new Timer(DELAY, this);

    private int snakeX[] = new int[BOARD_WIDTH * BOARD_HEIGHT];
    private int snakeY[] = new int[BOARD_HEIGHT * BOARD_WIDTH];
    private int snakeLength = INITIAL_SNAKE_LENGTH;
    private int foodX, foodY;
    private char direction = 'R';
    private boolean running = false;
    private boolean gameOver = false;
    private int score = 0;

    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame();
        snakeGame.startGame();
    }

    public SnakeGame() {
        setPreferredSize(new Dimension(BOARD_WIDTH * TILE_SIZE, BOARD_HEIGHT * TILE_SIZE));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        initializeGame();
    }

    public void startGame() {
        running = true;
        placeFood();
        timer.start();
    }

    public void updateGame() {
        if (running) {
            moveSnake(direction);
            checkCollision();
            if (snakeX[0] == foodX && snakeY[0] == foodY) {
                snakeLength++;
                score += 10;
                placeFood();
            }
        }
    }

    public void renderGame() {
        if (running) {
            Graphics g = getGraphics();
            draw(g);
            g.dispose();
        } else {
            if (!gameOver) {
                gameOver = true;
                timer.stop();
                displayGameOver(g);
            }
        }
    }

    private void draw(Graphics g) {
        if (running) {
            // Draw food
            g.setColor(Color.RED);
            g.fillOval(foodX, foodY, TILE_SIZE, TILE_SIZE);

            // Draw snake
            for (int i = 0; i < snakeLength; i++) {
                if (i == 0) {
                    g.setColor(Color.GREEN);
                } else {
                    g.setColor(new Color(45, 180, 0));
                }
                g.fillRect(snakeX[i], snakeY[i], TILE_SIZE, TILE_SIZE);
            }

            // Draw score
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (BOARD_WIDTH * TILE_SIZE - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        }
    }

    private void displayGameOver(Graphics g) {
        String msg = "Game Over";
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 75));
        FontMetrics metrics1 = getFontMetrics(g.getFont());
        g.drawString(msg, (BOARD_WIDTH * TILE_SIZE - metrics1.stringWidth(msg)) / 2, BOARD_HEIGHT * TILE_SIZE / 2);

        String msg2 = "Press Enter to restart";
        g.setColor(Color.YELLOW);
        g.setFont(new Font("Arial", Font.BOLD, 30));
        FontMetrics metrics2 = getFontMetrics(g.getFont());
        g.drawString(msg2, (BOARD_WIDTH * TILE_SIZE - metrics2.stringWidth(msg2)) / 2, BOARD_HEIGHT * TILE_SIZE / 2 + g.getFont().getSize());
    }

    public void checkCollision() {
        // Check if snake collides with itself
        for (int i = snakeLength; i > 0; i--) {
            if ((i > 4) && (snakeX[0] == snakeX[i]) && (snakeY[0] == snakeY[i])) {
                running = false;
            }
        }

        // Check if snake collides with the left border
        if (snakeX[0] < 0) {
            running = false;
        }

        // Check if snake collides with the right border
        if (snakeX[0] >= BOARD_WIDTH * TILE_SIZE) {
            running = false;
        }

        // Check if snake collides with the top border
        if (snakeY[0] < 0) {
            running = false;
        }

        // Check if snake collides with the bottom border
        if (snakeY[0] >= BOARD_HEIGHT * TILE_SIZE) {
            running = false;
        }
    }

    public void moveSnake(char direction) {
        for (int i = snakeLength; i > 0; i--) {
            snakeX[i] = snakeX[i - 1];
            snakeY[i] = snakeY[i - 1];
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

    public void selfTest() {
        // Basic self-test to ensure the game starts and ends correctly
        startGame();
        assert running : "Game should start running.";

        // Simulate a move
        moveSnake('R');
        assert snakeX[0] == TILE_SIZE : "Snake should have moved right by one tile.";

        // Place food at a known location
        foodX = TILE_SIZE;
        foodY = 0;
        updateGame();
        assert snakeLength == INITIAL_SNAKE_LENGTH + 1 : "Snake length should increase after eating food.";
        assert score == 10 : "Score should increase by 10 after eating food.";

        // Simulate a collision
        snakeX[0] = -TILE_SIZE;
        checkCollision();
        assert !running : "Game should end after collision with wall.";
        System.out.println("Self-test passed.");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            updateGame();
        }
        renderGame();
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
                case KeyEvent.VK_ENTER:
                    if (!running && gameOver) {
                        initializeGame();
                        startGame();
                    }
                    break;
            }
        }
    }

    private void initializeGame() {
        snakeLength = INITIAL_SNAKE_LENGTH;
        for (int i = 0; i < snakeLength; i++) {
            snakeX[i] = 100 - i * TILE_SIZE;
            snakeY[i] = 100;
        }
        running = true;
        gameOver = false;
        score = 0;
    }
}