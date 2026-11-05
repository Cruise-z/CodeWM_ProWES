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
    private final int[] snakeX = new int[BOARD_WIDTH * BOARD_HEIGHT];
    private final int[] snakeY = new int[BOARD_HEIGHT * BOARD_WIDTH];
    private int snakeLength = INITIAL_SNAKE_LENGTH;
    private int foodX;
    private int foodY;
    private int score = 0;
    private boolean gameOver = false;
    private char direction = 'R';
    private Timer timer;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame game = new SnakeGame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(game);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Headless mode check
        if (args.length > 0 && args[0].equals("headless")) {
            System.out.println("Running in headless mode.");
            game.selfTest();
        } else {
            game.startGame();
        }
    }

    public void startGame() {
        placeFood();
        timer = new Timer(DELAY, this);
        timer.start();
        addKeyListener(new TAdapter());
        setFocusable(true);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
    }

    public void updateGame() {
        if (!gameOver) {
            checkCollision();
            moveSnake(direction);
            checkFood();
        }
    }

    public void renderGame(Graphics g) {
        if (!gameOver) {
            drawFood(g);
            drawSnake(g);
            drawScore(g);
        } else {
            drawGameOver(g);
            timer.stop();
        }
    }

    private void drawSnake(Graphics g) {
        for (int i = 0; i < snakeLength; i++) {
            if (i == 0) {
                g.setColor(Color.GREEN);
            } else {
                g.setColor(new Color(45, 180, 0));
            }
            g.fillRect(snakeX[i], snakeY[i], TILE_SIZE, TILE_SIZE);
        }
    }

    private void drawFood(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(foodX, foodY, TILE_SIZE, TILE_SIZE);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLUE);
        g.setFont(new Font("Arial", Font.BOLD, 14));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Score: " + score, (BOARD_WIDTH * TILE_SIZE - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
    }

    private void drawGameOver(Graphics g) {
        String msg = "Game Over";
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 14));
        FontMetrics metr = getFontMetrics(g.getFont());
        g.drawString(msg, (BOARD_WIDTH * TILE_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * TILE_SIZE / 2);
    }

    private void checkCollision() {
        for (int z = snakeLength; z > 0; z--) {
            if ((z > 4) && (snakeX[0] == snakeX[z]) && (snakeY[0] == snakeY[z])) {
                gameOver = true;
            }
        }
        if (snakeY[0] >= BOARD_HEIGHT * TILE_SIZE) {
            gameOver = true;
        }
        if (snakeY[0] < 0) {
            gameOver = true;
        }
        if (snakeX[0] >= BOARD_WIDTH * TILE_SIZE) {
            gameOver = true;
        }
        if (snakeX[0] < 0) {
            gameOver = true;
        }
    }

    private void moveSnake(char direction) {
        for (int z = snakeLength; z > 0; z--) {
            snakeX[z] = snakeX[(z - 1)];
            snakeY[z] = snakeY[(z - 1)];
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

    private void checkFood() {
        if ((snakeX[0] == foodX) && (snakeY[0] == foodY)) {
            snakeLength++;
            score++;
            placeFood();
        }
    }

    public void placeFood() {
        Random rand = new Random();
        foodX = rand.nextInt((int) (BOARD_WIDTH * TILE_SIZE / TILE_SIZE)) * TILE_SIZE;
        foodY = rand.nextInt((int) (BOARD_HEIGHT * TILE_SIZE / TILE_SIZE)) * TILE_SIZE;
    }

    public boolean selfTest() {
        // Basic self-test: Check if the snake can eat food and grow
        snakeX[0] = 15 * TILE_SIZE;
        snakeY[0] = 15 * TILE_SIZE;
        foodX = 15 * TILE_SIZE;
        foodY = 15 * TILE_SIZE;
        updateGame();
        if (snakeLength != INITIAL_SNAKE_LENGTH + 1 || score != 1) {
            return false;
        }

        // Basic self-test: Check if the snake collides with itself
        snakeX[1] = snakeX[0];
        snakeY[1] = snakeY[0];
        updateGame();
        if (!gameOver) {
            return false;
        }

        return true;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
        }
        repaint();
    }

    private class TAdapter extends KeyAdapter {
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
        }
    }
}