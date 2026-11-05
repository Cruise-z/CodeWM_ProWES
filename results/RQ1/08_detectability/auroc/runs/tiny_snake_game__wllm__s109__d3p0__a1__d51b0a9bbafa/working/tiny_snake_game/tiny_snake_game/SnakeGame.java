import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SnakeGame {
    private static final int BOARD_WIDTH = 30;
    private static final int BOARD_HEIGHT = 20;
    private static final int INITIAL_SNAKE_LENGTH = 3;
    private static final int FOOD_VALUE = 10;
    private static final int TIMER_DELAY = 150;

    private final int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private final List<Point> snake = new ArrayList<>();
    private int score;
    private boolean gameOver;
    private Direction direction;
    private Point foodPosition;
    private Random random;
    private Timer gameTimer;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SnakeGame::new);
    }

    public SnakeGame() {
        initializeGame();
        startGame();
    }

    public void startGame() {
        resetGame();
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                changeDirection(e.getKeyCode());
            }
        });
        setVisible(true);
        gameTimer.start();
    }

    public void updateGame() {
        moveSnake();
        checkCollision();
        repaint();
    }

    public void renderGame(Graphics g) {
        drawBackground(g);
        drawFood(g);
        drawSnake(g);
        drawScore(g);
        if (gameOver) {
            drawGameOverMessage(g);
        }
    }

    public void checkCollision() {
        // Check for wall collision
        Point head = snake.get(0);
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
        }
        // Check for self collision
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
            }
        }
    }

    public void moveSnake(String direction) {
        this.direction = Direction.valueOf(direction);
    }

    public void placeFood() {
        random = new Random();
        do {
            foodPosition = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        } while (isSnakeOnPosition(foodPosition));
    }

    public boolean selfTest() {
        // Simple test to ensure the game can start and the snake moves correctly
        resetGame();
        moveSnake(Direction.RIGHT.toString());
        updateGame();
        return !gameOver && snake.size() == INITIAL_SNAKE_LENGTH + 1;
    }

    private void initializeGame() {
        setTitle("Snake Game");
        setSize(BOARD_WIDTH * 20, BOARD_HEIGHT * 20);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        direction = Direction.RIGHT;
        random = new Random();
        gameTimer = new Timer(TIMER_DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!gameOver) {
                    updateGame();
                }
            }
        });
    }

    private void resetGame() {
        snake.clear();
        score = 0;
        gameOver = false;
        direction = Direction.RIGHT;
        for (int i = 0; i < INITIAL_SNAKE_LENGTH; i++) {
            snake.add(new Point(i, 0));
        }
        placeFood();
    }

    private void changeDirection(int keyCode) {
        switch (keyCode) {
            case KeyEvent.VK_UP:
                if (direction != Direction.DOWN) {
                    direction = Direction.UP;
                }
                break;
            case KeyEvent.VK_DOWN:
                if (direction != Direction.UP) {
                    direction = Direction.DOWN;
                }
                break;
            case KeyEvent.VK_LEFT:
                if (direction != Direction.RIGHT) {
                    direction = Direction.LEFT;
                }
                break;
            case KeyEvent.VK_RIGHT:
                if (direction != Direction.LEFT) {
                    direction = Direction.RIGHT;
                }
                break;
        }
    }

    private void moveSnake() {
        Point head = new Point(snake.get(0));
        switch (direction) {
            case UP:
                head.y--;
                break;
            case DOWN:
                head.y++;
                break;
            case LEFT:
                head.x--;
                break;
            case RIGHT:
                head.x++;
                break;
        }
        snake.add(0, head);
        if (head.equals(foodPosition)) {
            score += FOOD_VALUE;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    private boolean isSnakeOnPosition(Point position) {
        for (Point s : snake) {
            if (s.equals(position)) {
                return true;
            }
        }
        return false;
    }

    private void drawBackground(Graphics g) {
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, getWidth(), getHeight());

        for (int y = 0; y < BOARD_HEIGHT; y++) {
            for (int x = 0; x < BOARD_WIDTH; x++) {
                if (y % 2 == x % 2) {
                    g.setColor(Color.DARK_GRAY);
                } else {
                    g.setColor(Color.GRAY);
                }
                g.fillRect(x * 20, y * 20, 20, 20);
            }
        }
    }

    private void drawFood(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(foodPosition.x * 20, foodPosition.y * 20, 20, 20);
    }

    private void drawSnake(Graphics g) {
        g.setColor(Color.GREEN);
        for (Point s : snake) {
            g.fillRect(s.x * 20, s.y * 20, 20, 20);
        }
    }

    private void drawScore(Graphics g) {
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.setColor(Color.WHITE);
        g.drawString("Score: " + score, 20, 20);
    }

    private void drawGameOverMessage(Graphics g) {
        g.setFont(new Font("Arial", Font.BOLD, 40));
        g.setColor(Color.WHITE);
        String message = "Game Over!";
        FontMetrics metrics = getFontMetrics(g.getFont());
        int x = (getWidth() - metrics.stringWidth(message)) / 2;
        int y = (getHeight() / 2);
        g.drawString(message, x, y);
    }

    enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}