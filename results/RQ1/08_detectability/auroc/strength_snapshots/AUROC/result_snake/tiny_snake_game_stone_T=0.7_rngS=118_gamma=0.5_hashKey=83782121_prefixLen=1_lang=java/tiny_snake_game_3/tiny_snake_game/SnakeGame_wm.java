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
    private static final int DELAY = 140;

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private int score;
    private boolean gameOver;
    private final Timer timer;
    private final Random random;
    private int snakeX[], snakeY[];
    private int snakeLength;
    private int foodX, foodY;
    private char direction;
    private boolean running;

    public SnakeGame() {
        setPreferredSize(new Dimension(BOARD_WIDTH * TILE_SIZE, BOARD_HEIGHT * TILE_SIZE));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        snakeX = new int[BOARD_WIDTH * BOARD_HEIGHT];
        snakeY = new int[BOARD_HEIGHT * BOARD_WIDTH];
        timer = new Timer(DELAY, this);
        random = new Random();
        initGame();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame game = new SnakeGame();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        game.startGame();
    }

    public void startGame() {
        snakeLength = INITIAL_SNAKE_LENGTH;
        gameOver = false;
        running = true;
        direction = 'R';
        placeFood();
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            updateGame();
            checkCollision();
        }
        repaint();
    }

    public void updateGame() {
        if (!gameOver) {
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

            if ((snakeX[0] == foodX) && (snakeY[0] == foodY)) {
                snakeLength++;
                score++;
                placeFood();
            }
        }
    }

    public void renderGame(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.RED);
            g.fillOval(foodX, foodY, TILE_SIZE, TILE_SIZE);

            for (int i = 0; i < snakeLength; i++) {
                if (i == 0) {
                    g.setColor(Color.GREEN);
                } else {
                    g.setColor(new Color(45, 180, 0));
                }
                g.fillRect(snakeX[i], snakeY[i], TILE_SIZE, TILE_SIZE);
            }

            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (BOARD_WIDTH * TILE_SIZE - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        } else {
            gameOverMessage(g);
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
        this.direction = direction.charAt(0);
    }

    public void placeFood() {
        foodX = random.nextInt((int) (BOARD_WIDTH * TILE_SIZE / TILE_SIZE)) * TILE_SIZE;
        foodY = random.nextInt((int) (BOARD_HEIGHT * TILE_SIZE / TILE_SIZE)) * TILE_SIZE;
    }

    public boolean selfTest() {
        // Basic self-test: Start the game, move the snake, and check for food placement
        startGame();
        moveSnake("R");
        updateGame();
        return (snakeX[0] == TILE_SIZE) && (snakeY[0] == 0) && (foodX >= 0) && (foodX < BOARD_WIDTH * TILE_SIZE)
                && (foodY >= 0) && (foodY < BOARD_HEIGHT * TILE_SIZE);
    }

    private void gameOverMessage(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 75));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Game Over", (BOARD_WIDTH * TILE_SIZE - metrics.stringWidth("Game Over")) / 2, BOARD_HEIGHT * TILE_SIZE / 2);

        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        metrics = getFontMetrics(g.getFont());
        g.drawString("Score: " + score, (BOARD_WIDTH * TILE_SIZE - metrics.stringWidth("Score: " + score)) / 2, BOARD_HEIGHT * TILE_SIZE / 2 + g.getFont().getSize());
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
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
        snakeX[0] = 150;
        snakeY[0] = 150;
        for (int i = 1; i < INITIAL_SNAKE_LENGTH; i++) {
            snakeX[i] = snakeX[0] - i * TILE_SIZE;
            snakeY[i] = snakeY[0];
        }
    }
}