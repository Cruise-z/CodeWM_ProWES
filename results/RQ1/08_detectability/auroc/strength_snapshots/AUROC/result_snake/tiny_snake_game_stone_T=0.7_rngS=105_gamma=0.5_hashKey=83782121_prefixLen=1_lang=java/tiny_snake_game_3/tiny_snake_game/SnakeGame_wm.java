import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Random;

public class SnakeGame extends JPanel implements ActionListener {

    // Constants for the game
    private static final int BOARD_WIDTH = 30;
    private static final int BOARD_HEIGHT = 30;
    private static final int TILE_SIZE = 15;
    private static final int INITIAL_SNAKE_LENGTH = 3;
    private static final int GAME_SPEED = 100; // milliseconds

    // Game variables
    private int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private int score = 0;
    private boolean gameOver = false;
    private int snakeLength = INITIAL_SNAKE_LENGTH;
    private int[] snakeX = new int[BOARD_WIDTH * BOARD_HEIGHT];
    private int[] snakeY = new int[BOARD_HEIGHT * BOARD_WIDTH];
    private int foodX;
    private int foodY;
    private char direction = 'R'; // 'U' for up, 'D' for down, 'L' for left, 'R' for right
    private Timer timer;
    private Random random;

    public SnakeGame() {
        setPreferredSize(new Dimension(BOARD_WIDTH * TILE_SIZE, BOARD_HEIGHT * TILE_SIZE));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        initializeGame();
        timer = new Timer(GAME_SPEED, this);
        timer.start();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame snakeGame = new SnakeGame();
        frame.add(snakeGame);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void startGame() {
        initializeGame();
        gameOver = false;
        timer.start();
    }

    private void updateGame() {
        if (!gameOver) {
            moveSnake(direction);
            checkCollision();
            if (snakeX[0] == foodX && snakeY[0] == foodY) {
                snakeLength++;
                score += 10;
                placeFood();
            }
            repaint();
        }
    }

    private void renderGame(Graphics g) {
        if (!gameOver) {
            // Draw food
            g.setColor(Color.RED);
            g.fillOval(foodX * TILE_SIZE, foodY * TILE_SIZE, TILE_SIZE, TILE_SIZE);

            // Draw snake
            for (int i = 0; i < snakeLength; i++) {
                if (i == 0) {
                    g.setColor(Color.GREEN); // Head color
                } else {
                    g.setColor(Color.BLUE); // Body color
                }
                g.fillRect(snakeX[i] * TILE_SIZE, snakeY[i] * TILE_SIZE, TILE_SIZE, TILE_SIZE);
            }

            // Draw score
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 14));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (BOARD_WIDTH * TILE_SIZE - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        } else {
            // Game Over screen
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Game Over", (BOARD_WIDTH * TILE_SIZE - metrics.stringWidth("Game Over")) / 2, BOARD_HEIGHT * TILE_SIZE / 2);
            g.setFont(new Font("Arial", Font.PLAIN, 20));
            g.drawString("Press Enter to restart", (BOARD_WIDTH * TILE_SIZE - metrics.stringWidth("Press Enter to restart")) / 2, BOARD_HEIGHT * TILE_SIZE / 2 + 50);
        }
    }

    private void checkCollision() {
        // Check if snake collides with itself
        for (int i = snakeLength; i > 0; i--) {
            if ((snakeX[0] == snakeX[i]) && (snakeY[0] == snakeY[i])) {
                gameOver = true;
            }
        }

        // Check if snake collides with wall
        if (snakeX[0] < 0 || snakeX[0] >= BOARD_WIDTH || snakeY[0] < 0 || snakeY[0] >= BOARD_HEIGHT) {
            gameOver = true;
        }
    }

    private void moveSnake(char direction) {
        for (int i = snakeLength; i > 0; i--) {
            snakeX[i] = snakeX[(i - 1)];
            snakeY[i] = snakeY[(i - 1)];
        }

        switch (direction) {
            case 'U':
                snakeY[0]--;
                break;
            case 'D':
                snakeY[0]++;
                break;
            case 'L':
                snakeX[0]--;
                break;
            case 'R':
                snakeX[0]++;
                break;
        }
    }

    private void placeFood() {
        foodX = random.nextInt(BOARD_WIDTH);
        foodY = random.nextInt(BOARD_HEIGHT);
    }

    private void initializeGame() {
        snakeLength = INITIAL_SNAKE_LENGTH;
        score = 0;
        gameOver = false;
        direction = 'R';
        random = new Random();

        // Initialize snake position
        for (int i = 0; i < snakeLength; i++) {
            snakeX[i] = 5 - i;
            snakeY[i] = 5;
        }

        placeFood();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
        } else {
            if (e.getSource() instanceof Timer) {
                timer.stop();
            }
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
                case KeyEvent.VK_ENTER:
                    if (gameOver) {
                        startGame();
                    }
                    break;
            }
        }
    }

    public boolean selfTest() {
        // Basic self-test for game initialization
        initializeGame();
        if (snakeLength != INITIAL_SNAKE_LENGTH || score != 0 || gameOver) {
            return false;
        }
        if (snakeX[0] != 5 || snakeY[0] != 5) {
            return false;
        }
        if (snakeX[1] != 4 || snakeY[1] != 5) {
            return false;
        }
        if (snakeX[2] != 3 || snakeY[2] != 5) {
            return false;
        }
        if (foodX < 0 || foodX >= BOARD_WIDTH || foodY < 0 || foodY >= BOARD_HEIGHT) {
            return false;
        }
        return true;
    }
}