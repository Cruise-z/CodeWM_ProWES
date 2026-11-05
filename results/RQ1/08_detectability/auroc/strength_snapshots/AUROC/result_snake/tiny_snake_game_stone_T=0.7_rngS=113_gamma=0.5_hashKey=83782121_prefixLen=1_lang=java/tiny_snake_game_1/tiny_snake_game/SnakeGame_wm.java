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
    private static final int DELAY = 150;

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private final int[] snakeX = new int[BOARD_WIDTH * BOARD_HEIGHT];
    private final int[] snakeY = new int[BOARD_HEIGHT * BOARD_HEIGHT];
    private int snakeLength = INITIAL_SNAKE_LENGTH;
    private int foodX;
    private int foodY;
    private int score;
    private boolean gameOver;
    private char direction = 'R';
    private Timer timer;
    private boolean running;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame game = new SnakeGame();
        frame.add(game);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Headless mode check
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("Running in headless mode.");
            game.selfTest();
        } else {
            game.startGame();
        }
    }

    public SnakeGame() {
        setPreferredSize(new Dimension(BOARD_WIDTH * TILE_SIZE, BOARD_HEIGHT * TILE_SIZE));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new TAdapter());
        initializeGame();
    }

    private void startGame() {
        running = true;
        placeFood();
        timer = new Timer(DELAY, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
    }

    private void updateGame() {
        if (!running) {
            return;
        }

        checkCollision();
        moveSnake(direction);
        if (snakeX[0] == foodX && snakeY[0] == foodY) {
            snakeLength++;
            score++;
            placeFood();
        }
    }

    private void renderGame(Graphics g) {
        if (running) {
            drawFood(g);
            drawSnake(g);
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 14));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (BOARD_WIDTH * TILE_SIZE - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        } else {
            gameOver(g);
        }
    }

    private void checkCollision() {
        for (int i = snakeLength; i > 0; i--) {
            if ((i > 4) && (snakeX[0] == snakeX[i]) && (snakeY[0] == snakeY[i])) {
                running = false;
            }
        }

        if (snakeX[0] < 0 || snakeX[0] >= BOARD_WIDTH * TILE_SIZE || snakeY[0] < 0 || snakeY[0] >= BOARD_HEIGHT * TILE_SIZE) {
            running = false;
        }

        if (!running) {
            timer.stop();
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

    private void placeFood() {
        Random random = new Random();
        foodX = random.nextInt((int) (BOARD_WIDTH));
        foodY = random.nextInt((int) (BOARD_HEIGHT));
    }

    private void drawFood(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(foodX * TILE_SIZE, foodY * TILE_SIZE, TILE_SIZE, TILE_SIZE);
    }

    private void drawSnake(Graphics g) {
        for (int z = 0; z < snakeLength; z++) {
            if (z == 0) {
                g.setColor(Color.GREEN);
            } else {
                g.setColor(new Color(45, 180, 0));
            }
            g.fillRect(snakeX[z], snakeY[z], TILE_SIZE, TILE_SIZE);
        }
    }

    private void gameOver(Graphics g) {
        gameOver = true;
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Game Over", (BOARD_WIDTH * TILE_SIZE - metrics.stringWidth("Game Over")) / 2, BOARD_HEIGHT * TILE_SIZE / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            updateGame();
        }
        repaint();
    }

    private void initializeGame() {
        snakeX[0] = 50;
        snakeY[0] = 50;

        for (int z = 1; z < INITIAL_SNAKE_LENGTH; z++) {
            snakeX[z] = 50 - z * 10;
            snakeY[z] = 50;
        }

        placeFood();
        running = true;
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

    public boolean selfTest() {
        if (!running) {
            return false;
        }

        // Simple test to check if the snake moves correctly
        int initialX = snakeX[0];
        int initialY = snakeY[0];

        moveSnake('R');
        if (snakeX[0] != initialX + TILE_SIZE || snakeY[0] != initialY) {
            return false;
        }

        moveSnake('U');
        if (snakeX[0] != initialX + TILE_SIZE || snakeY[0] != initialY - TILE_SIZE) {
            return false;
        }

        moveSnake('L');
        if (snakeX[0] != initialX || snakeY[0] != initialY - TILE_SIZE) {
            return false;
        }

        moveSnake('D');
        if (snakeX[0] != initialX || snakeY[0] != initialY) {
            return false;
        }

        // Check collision detection
        snakeX[1] = snakeX[0];
        snakeY[1] = snakeY[0];
        checkCollision();
        if (running) {
            return false;
        }

        // Reset game state for further tests
        initializeGame();
        return true;
    }
}