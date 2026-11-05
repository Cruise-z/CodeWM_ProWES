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
    private char direction = 'R';
    private boolean gameOver = false;
    private boolean running = false;
    private Timer timer;
    private Random random;

    public SnakeGame() {
        setPreferredSize(new Dimension(BOARD_WIDTH * TILE_SIZE, BOARD_HEIGHT * TILE_SIZE));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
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

        // Run self-test
        if (!game.selfTest()) {
            System.err.println("Self-test failed.");
        }
    }

    public void startGame() {
        running = true;
        placeFood();
        timer = new Timer(DELAY, this);
        timer.start();
    }

    public void updateGame() {
        if (running) {
            moveSnake();
            checkCollision();
        }
    }

    public void renderGame() {
        if (running) {
            Graphics g = getGraphics();
            draw(g);
            g.dispose();
        } else {
            gameOver();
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
        if (snakeX[0] >= BOARD_WIDTH) {
            running = false;
        }
        // Check if head touches top border
        if (snakeY[0] < 0) {
            running = false;
        }
        // Check if head touches bottom border
        if (snakeY[0] >= BOARD_HEIGHT) {
            running = false;
        }
        if (!running) {
            timer.stop();
        }
    }

    public void moveSnake() {
        for (int z = snakeLength; z > 0; z--) {
            snakeX[z] = snakeX[(z - 1)];
            snakeY[z] = snakeY[(z - 1)];
        }
        switch (direction) {
            case 'U':
                snakeY[0] -= 1;
                break;
            case 'D':
                snakeY[0] += 1;
                break;
            case 'L':
                snakeX[0] -= 1;
                break;
            case 'R':
                snakeX[0] += 1;
                break;
        }
    }

    public void placeFood() {
        random = new Random();
        foodX = random.nextInt((int) (BOARD_WIDTH));
        foodY = random.nextInt((int) (BOARD_HEIGHT));
    }

    public void gameOver() {
        gameOver = true;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    private void draw(Graphics g) {
        if (running) {
            g.setColor(Color.RED);
            g.fillOval(foodX * TILE_SIZE, foodY * TILE_SIZE, TILE_SIZE, TILE_SIZE);

            for (int z = 0; z < snakeLength; z++) {
                if (z == 0) {
                    g.setColor(Color.GREEN);
                } else {
                    g.setColor(new Color(45, 180, 0));
                }
                g.fillRect(snakeX[z] * TILE_SIZE, snakeY[z] * TILE_SIZE, TILE_SIZE, TILE_SIZE);
            }
            Toolkit.getDefaultToolkit().sync();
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
        }
    }

    private void initGame() {
        snakeX[0] = 5;
        snakeY[0] = 5;
        for (int z = 1; z < INITIAL_SNAKE_LENGTH; z++) {
            snakeX[z] = snakeX[0] - z * TILE_SIZE;
            snakeY[z] = snakeY[0];
        }
        placeFood();
        running = true;
    }

    public boolean selfTest() {
        // Basic self-test to ensure the game can start and move
        startGame();
        if (!running) return false;

        // Simulate a move
        direction = 'R';
        updateGame();
        if (snakeX[0] != 6) return false;

        // Place food at a known location
        foodX = 7;
        foodY = 5;
        updateGame();
        if (snakeLength != INITIAL_SNAKE_LENGTH + 1) return false;

        // Check collision detection
        snakeX[snakeLength] = snakeX[snakeLength - 1] + 1;
        snakeY[snakeLength] = snakeY[snakeLength - 1];
        checkCollision();
        if (running) return false;

        return true;
    }
}