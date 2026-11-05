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
    private static final int DELAY = 150;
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
        SnakeGame game = new SnakeGame();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        if (!game.selfTest()) {
            System.err.println("Self-test failed.");
            System.exit(1);
        }
    }

    public void startGame() {
        placeFood();
        timer = new Timer(DELAY, this);
        timer.start();
    }

    public void updateGame() {
        if (running) {
            moveSnake(direction);
            checkCollision();
        }
    }

    public void renderGame() {
        repaint();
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
            g.setFont(new Font("Arial", Font.BOLD, 14));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (BOARD_WIDTH * TILE_SIZE - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        } else {
            gameOverMessage(g);
        }
    }

    private void gameOverMessage(Graphics g) {
        String msg = "Game Over";
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString(msg, (BOARD_WIDTH * TILE_SIZE - metrics.stringWidth(msg)) / 2, BOARD_HEIGHT * TILE_SIZE / 2);

        msg = "Press Enter to restart";
        g.setColor(Color.YELLOW);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        metrics = getFontMetrics(g.getFont());
        g.drawString(msg, (BOARD_WIDTH * TILE_SIZE - metrics.stringWidth(msg)) / 2, BOARD_HEIGHT * TILE_SIZE / 2 + g.getFont().getSize());
    }

    public void checkCollision() {
        // Check if snake collides with itself
        for (int i = snakeLength; i > 0; i--) {
            if ((snakeX[0] == snakeX[i]) && (snakeY[0] == snakeY[i])) {
                running = false;
            }
        }

        // Check if snake collides with the wall
        if (snakeX[0] < 0 || snakeX[0] >= BOARD_WIDTH * TILE_SIZE || snakeY[0] < 0 || snakeY[0] >= BOARD_HEIGHT * TILE_SIZE) {
            running = false;
        }

        if (!running) {
            timer.stop();
            gameOver = true;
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

        // Check if snake eats the food
        if ((snakeX[0] == foodX) && (snakeY[0] == foodY)) {
            snakeLength++;
            score++;
            placeFood();
        }
    }

    public void placeFood() {
        foodX = RANDOM.nextInt((int) (BOARD_WIDTH * TILE_SIZE / TILE_SIZE)) * TILE_SIZE;
        foodY = RANDOM.nextInt((int) (BOARD_HEIGHT * TILE_SIZE / TILE_SIZE)) * TILE_SIZE;
    }

    public void selfTest() {
        // Basic test to ensure the game can start and handle basic movements
        initializeGame();
        moveSnake('R');
        moveSnake('D');
        moveSnake('L');
        moveSnake('U');
        return !gameOver && snakeLength == INITIAL_SNAKE_LENGTH;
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
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (direction != 'R')) {
                direction = 'L';
            }

            if ((key == KeyEvent.VK_RIGHT) && (direction != 'L')) {
                direction = 'R';
            }

            if ((key == KeyEvent.VK_UP) && (direction != 'D')) {
                direction = 'U';
            }

            if ((key == KeyEvent.VK_DOWN) && (direction != 'U')) {
                direction = 'D';
            }

            if (key == KeyEvent.VK_ENTER && gameOver) {
                restartGame();
            }
        }
    }

    private void restartGame() {
        initializeGame();
        gameOver = false;
        running = true;
        score = 0;
        timer.restart();
    }

    private void initializeGame() {
        snakeLength = INITIAL_SNAKE_LENGTH;
        for (int z = 0; z < snakeLength; z++) {
            snakeX[z] = 50 - z * TILE_SIZE;
            snakeY[z] = 50;
        }
        placeFood();
        running = true;
    }
}