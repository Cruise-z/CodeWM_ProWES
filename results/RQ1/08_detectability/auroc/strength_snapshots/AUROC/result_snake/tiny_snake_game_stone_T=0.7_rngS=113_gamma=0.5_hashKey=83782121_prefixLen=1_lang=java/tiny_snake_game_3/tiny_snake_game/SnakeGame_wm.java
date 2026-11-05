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
    private static final int TILE_SIZE = 10;
    private static final int INITIAL_SNAKE_LENGTH = 3;
    private static final int GAME_SPEED = 150; // milliseconds

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private final int[] snakeX = new int[BOARD_WIDTH * BOARD_HEIGHT];
    private final int[] snakeY = new int[BOARD_HEIGHT * BOARD_WIDTH];
    private int snakeLength = INITIAL_SNAKE_LENGTH;
    private int foodX;
    private int foodY;
    private int score;
    private boolean gameOver;
    private char direction = 'R'; // 'U', 'D', 'L', 'R'
    private Timer timer;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame game = new SnakeGame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(game);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.setResizable(false);

        game.startGame();
    }

    public void startGame() {
        initializeSnake();
        placeFood();
        gameOver = false;
        score = 0;
        timer = new Timer(GAME_SPEED, this);
        timer.start();
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
    }

    public void updateGame() {
        if (!gameOver) {
            moveSnake(direction);
            checkCollision();
        }
    }

    public void renderGame() {
        repaint();
    }

    public void checkCollision() {
        // Check for collision with the wall
        if (snakeX[0] < 0 || snakeX[0] >= BOARD_WIDTH * TILE_SIZE ||
            snakeY[0] < 0 || snakeY[0] >= BOARD_HEIGHT * TILE_SIZE) {
            gameOver = true;
        }

        // Check for collision with the snake itself
        for (int i = snakeLength; i > 0; i--) {
            if ((snakeX[0] == snakeX[i]) && (snakeY[0] == snakeY[i])) {
                gameOver = true;
            }
        }

        // Check for eating the food
        if ((snakeX[0] == foodX) && (snakeY[0] == foodY)) {
            snakeLength++;
            score += 10;
            placeFood();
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
        Random random = new Random();
        foodX = random.nextInt(BOARD_WIDTH) * TILE_SIZE;
        foodY = random.nextInt(BOARD_HEIGHT) * TILE_SIZE;
    }

    public boolean selfTest() {
        // Basic self-test to ensure game components are initialized correctly
        return (snakeLength == INITIAL_SNAKE_LENGTH) && (score == 0) && !gameOver;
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
                    g.setColor(new Color(45, 180, 0));
                }
                g.fillRect(snakeX[i], snakeY[i], TILE_SIZE, TILE_SIZE);
            }

            // Display score
            g.setColor(Color.BLUE);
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
            g.drawString("Press Enter to restart", (BOARD_WIDTH * TILE_SIZE - metrics.stringWidth("Press Enter to restart")) / 2, BOARD_HEIGHT * TILE_SIZE / 2 + 30);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
        }
        renderGame();
    }

    private void initializeSnake() {
        snakeX[0] = (BOARD_WIDTH / 2) * TILE_SIZE;
        snakeY[0] = (BOARD_HEIGHT / 2) * TILE_SIZE;

        for (int i = 1; i < INITIAL_SNAKE_LENGTH; i++) {
            snakeX[i] = snakeX[0] - i * TILE_SIZE;
            snakeY[i] = snakeY[0];
        }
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
                startGame();
            }
        }
    }
}