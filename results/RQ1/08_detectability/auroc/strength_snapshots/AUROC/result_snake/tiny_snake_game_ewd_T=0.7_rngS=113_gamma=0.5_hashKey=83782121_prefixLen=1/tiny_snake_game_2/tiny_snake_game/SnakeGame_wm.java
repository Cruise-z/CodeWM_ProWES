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
    private final Random random = new Random();
    private final Timer timer = new Timer(GAME_SPEED, this);

    private int snakeX[] = new int[BOARD_WIDTH * BOARD_HEIGHT];
    private int snakeY[] = new int[BOARD_HEIGHT * BOARD_WIDTH];
    private int foodX, foodY;
    private int snakeLength = INITIAL_SNAKE_LENGTH;
    private char direction = 'R'; // Right
    private boolean gameOver = false;
    private int score = 0;

    public SnakeGame() {
        setPreferredSize(new Dimension(BOARD_WIDTH * TILE_SIZE, BOARD_HEIGHT * TILE_SIZE));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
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
    }

    public void startGame() {
        placeFood();
        timer.start();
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

            // Score
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 14));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (BOARD_WIDTH * TILE_SIZE - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        } else {
            gameOver(g);
        }
    }

    private void gameOver(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * TILE_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * TILE_SIZE / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            checkCollision();
            moveSnake(direction);
            placeFood();
        }
        repaint();
    }

    private void checkCollision() {
        // Check if snake hits border
        if (snakeX[0] < 0 || snakeX[0] >= BOARD_WIDTH * TILE_SIZE || snakeY[0] < 0 || snakeY[0] >= BOARD_HEIGHT * TILE_SIZE) {
            gameOver = true;
        }

        // Check if snake hits itself
        for (int i = snakeLength; i > 0; i--) {
            if ((snakeX[0] == snakeX[i]) && (snakeY[0] == snakeY[i])) {
                gameOver = true;
            }
        }

        if (gameOver) {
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
        if (snakeX[0] == foodX && snakeY[0] == foodY) {
            snakeLength++;
            score++;
            foodX = random.nextInt((BOARD_WIDTH - 1)) * TILE_SIZE;
            foodY = random.nextInt((BOARD_HEIGHT - 1)) * TILE_SIZE;
        }
    }

    private boolean selfTest() {
        // Basic self-test to ensure the game can start and handle a simple scenario
        startGame();
        direction = 'R';
        moveSnake(direction);
        checkCollision();
        return !gameOver && snakeLength == INITIAL_SNAKE_LENGTH + 1;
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
}