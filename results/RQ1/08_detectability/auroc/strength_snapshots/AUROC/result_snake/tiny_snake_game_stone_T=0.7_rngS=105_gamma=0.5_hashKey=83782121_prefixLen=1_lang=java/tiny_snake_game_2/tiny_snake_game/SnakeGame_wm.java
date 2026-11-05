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
    private static final int DELAY = 140;

    // Game state variables
    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private int score = 0;
    private boolean gameOver = false;
    private final int[] snakeX = new int[BOARD_WIDTH * BOARD_HEIGHT];
    private final int[] snakeY = new int[BOARD_HEIGHT * BOARD_WIDTH];
    private int snakeLength = INITIAL_SNAKE_LENGTH;
    private char direction = 'R';
    private int foodX;
    private int foodY;
    private Timer timer;
    private boolean running = false;
    private boolean headless = false;

    public SnakeGame(boolean headless) {
        this.headless = headless;
        setPreferredSize(new Dimension(BOARD_WIDTH * TILE_SIZE, BOARD_HEIGHT * TILE_SIZE));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        initGame();
    }

    public static void main(String[] args) {
        boolean headlessMode = args.length > 0 && args[0].equals("headless");
        JFrame frame = new JFrame("Snake Game");
        SnakeGame snakeGame = new SnakeGame(headlessMode);

        if (!headlessMode) {
            frame.add(snakeGame);
            frame.pack();
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        }

        snakeGame.startGame();
    }

    public void startGame() {
        placeFood();
        running = true;
        timer = new Timer(DELAY, this);
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            updateGame();
            checkCollision();
            if (!gameOver) {
                renderGame();
            } else {
                timer.stop();
            }
        }
    }

    private void updateGame() {
        if (direction == 'R') {
            snakeX[0] += TILE_SIZE;
        } else if (direction == 'L') {
            snakeX[0] -= TILE_SIZE;
        } else if (direction == 'U') {
            snakeY[0] -= TILE_SIZE;
        } else if (direction == 'D') {
            snakeY[0] += TILE_SIZE;
        }

        for (int i = snakeLength; i > 0; i--) {
            snakeX[i] = snakeX[i - 1];
            snakeY[i] = snakeY[i - 1];
        }

        if (snakeX[0] == foodX && snakeY[0] == foodY) {
            snakeLength++;
            score++;
            placeFood();
        }
    }

    private void renderGame() {
        if (!headless) {
            Graphics g = this.getGraphics();
            draw(g);
            g.dispose();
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

            // Score
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (BOARD_WIDTH * TILE_SIZE - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        } else {
            gameOver(g);
        }
    }

    private void checkCollision() {
        // Check if head collides with body
        for (int i = snakeLength; i > 0; i--) {
            if ((i > 4) && (snakeX[0] == snakeX[i]) && (snakeY[0] == snakeY[i])) {
                gameOver = true;
            }
        }

        // Check if head touches left border
        if (snakeX[0] < 0) {
            snakeX[0] = BOARD_WIDTH * TILE_SIZE;
        }

        // Check if head touches right border
        if (snakeX[0] >= BOARD_WIDTH * TILE_SIZE) {
            snakeX[0] = 0;
        }

        // Check if head touches top border
        if (snakeY[0] < 0) {
            snakeY[0] = BOARD_HEIGHT * TILE_SIZE;
        }

        // Check if head touches bottom border
        if (snakeY[0] >= BOARD_HEIGHT * TILE_SIZE) {
            snakeY[0] = 0;
        }
    }

    private void gameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 75));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Game Over", (BOARD_WIDTH * TILE_SIZE - metrics.stringWidth("Game Over")) / 2, BOARD_HEIGHT * TILE_SIZE / 2);
    }

    private void placeFood() {
        Random random = new Random();
        foodX = random.nextInt((int) (BOARD_WIDTH * TILE_SIZE / TILE_SIZE)) * TILE_SIZE;
        foodY = random.nextInt((int) (BOARD_HEIGHT * TILE_SIZE / TILE_SIZE)) * TILE_SIZE;
    }

    private void moveSnake(String direction) {
        this.direction = direction.charAt(0);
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

    private void initGame() {
        snakeX[0] = BOARD_WIDTH * TILE_SIZE / 2;
        snakeY[0] = BOARD_HEIGHT * TILE_SIZE / 2;

        for (int i = 1; i < INITIAL_SNAKE_LENGTH; i++) {
            snakeX[i] = snakeX[0] - i * TILE_SIZE;
            snakeY[i] = snakeY[0];
        }

        placeFood();
    }

    public boolean selfTest() {
        // Basic self-test to ensure the game can start and handle basic game mechanics
        try {
            initGame();
            placeFood();
            moveSnake("R");
            updateGame();
            checkCollision();
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}