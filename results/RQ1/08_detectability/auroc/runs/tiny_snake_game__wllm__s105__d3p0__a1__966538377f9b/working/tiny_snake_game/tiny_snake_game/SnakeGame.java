
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SnakeGame implements ActionListener, KeyListener {
    private static final int WIDTH = 400;
    private static final int HEIGHT = 400;
    private static final int UNIT_SIZE = 20;
    private static final int GAME_UNITS = (WIDTH * HEIGHT) / (UNIT_SIZE * UNIT_SIZE);
    private static final int DELAY = 150;
    private final int[][] gameBoard = new int[HEIGHT / UNIT_SIZE][WIDTH / UNIT_SIZE];
    private final List<Point> snake = new ArrayList<>();
    private int snakeSize;
    private int appleX;
    private int appleY;
    private char direction = 'R';
    private boolean running = false;
    private boolean gameOver = false;
    private int score = 0;
    private final Timer timer;
    private final Random random;
    private final JFrame frame;
    private final JPanel panel;

    public SnakeGame() {
        snakeSize = 6;
        random = new Random();
        frame = new JFrame("Snake Game");
        panel = new JPanel();

        initializeGame();
        frame.add(panel);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setVisible(true);

        timer = new Timer(DELAY, this);
        timer.start();

        frame.addKeyListener(this);
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(SnakeGame::new);
    }

    public void startGame() {
        running = true;
        placeFood();
    }

    public void updateGame() {
        if (running) {
            moveSnake();
            checkCollision();
            placeFood();
        }
    }

    public void renderGame() {
        Graphics g = panel.getGraphics();
        drawBackground(g);
        drawApple(g);
        drawSnake(g);
        drawScore(g);

        if (gameOver) {
            gameOver(g);
        }
    }

    public void checkCollision() {
        // Check for head collision with body
        for (int i = snakeSize; i > 0; i--) {
            if ((snake.get(0).x == snake.get(i).x) && (snake.get(0).y == snake.get(i).y)) {
                gameOver = true;
            }
        }
        // Check for head collision with left border
        if (snake.get(0).x < 0) {
            gameOver = true;
        }
        // Check for head collision with right border
        if (snake.get(0).x >= WIDTH) {
            gameOver = true;
        }
        // Check for head collision with top border
        if (snake.get(0).y < 0) {
            gameOver = true;
        }
        // Check for head collision with bottom border
        if (snake.get(0).y >= HEIGHT) {
            gameOver = true;
        }
        if (gameOver) {
            timer.stop();
        }
    }

    public void moveSnake() {
        for (int i = snakeSize; i > 0; i--) {
            snake.set(i, snake.get(i - 1));
        }
        switch (direction) {
            case 'U' -> snake.get(0).y -= UNIT_SIZE;
            case 'D' -> snake.get(0).y += UNIT_SIZE;
            case 'L' -> snake.get(0).x -= UNIT_SIZE;
            case 'R' -> snake.get(0).x += UNIT_SIZE;
            default -> throw new IllegalArgumentException("Invalid direction");
        }
    }

    public void placeFood() {
        appleX = (random.nextInt((int) (WIDTH / UNIT_SIZE))) * UNIT_SIZE;
        appleY = (random.nextInt((int) (HEIGHT / UNIT_SIZE))) * UNIT_SIZE;

        for (Point segment : snake) {
            if (segment.x == appleX && segment.y == appleY) {
                placeFood(); // Retry placing food if it lands on the snake
                return;
            }
        }
    }

    public boolean selfTest() {
        // Simple test to ensure the game starts, updates, renders, and handles collisions correctly
        startGame();
        moveSnake();
        checkCollision();
        return !gameOver && score > 0;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            updateGame();
        }
        renderGame();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP -> {
                if (direction != 'D') {
                    direction = 'U';
                }
            }
            case KeyEvent.VK_DOWN -> {
                if (direction != 'U') {
                    direction = 'D';
                }
            }
            case KeyEvent.VK_LEFT -> {
                if (direction != 'R') {
                    direction = 'L';
                }
            }
            case KeyEvent.VK_RIGHT -> {
                if (direction != 'L') {
                    direction = 'R';
                }
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Not used but necessary for KeyListener implementation
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used but necessary for KeyListener implementation
    }

    private void initializeGame() {
        snake.clear();
        score = 0;
        for (int i = 0; i < snakeSize; i++) {
            snake.add(new Point(WIDTH / 2 - i * UNIT_SIZE, HEIGHT / 2));
        }
    }

    private void drawBackground(Graphics g) {
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, WIDTH, HEIGHT);
    }

    private void drawApple(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(appleX, appleY, UNIT_SIZE, UNIT_SIZE);
    }

    private void drawSnake(Graphics g) {
        for (int i = 0; i < snake.size(); i++) {
            if (i == 0) {
                g.setColor(Color.BLUE);
                g.fillRect(snake.get(i).x, snake.get(i).y, UNIT_SIZE, UNIT_SIZE);
            } else {
                g.setColor(new Color(45, 180, 0));
                g.fillRect(snake.get(i).x, snake.get(i).y, UNIT_SIZE, UNIT_SIZE);
            }
        }
    }

    private void drawScore(Graphics g) {
        String msg = "Score: " + score;
        Font small = new Font("Arial", Font.BOLD, 24);
        FontMetrics metrics = getFontMetrics(small);
        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (WIDTH - metrics.stringWidth(msg)) / 2, 25);
    }

    private void gameOver(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Arial", Font.BOLD, 40);
        FontMetrics metrics = getFontMetrics(small);
        g.setColor(Color.RED);
        g.setFont(small);
        g.drawString(msg, (WIDTH - metrics.stringWidth(msg)) / 2, HEIGHT / 2);

        msg = "Score: " + score;
        small = new Font("Arial", Font.BOLD, 24);
        metrics = getFontMetrics(small);
        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (WIDTH - metrics.stringWidth(msg)) / 2, (HEIGHT / 2) + 40);
    }
}