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
    private static final int BOARD_HEIGHT = 30;
    private static final int INITIAL_SNAKE_LENGTH = 3;
    private static final int DELAY = 150;
    private static final int FOOD_COLOR = Color.RED.getRGB();
    private static final int SNAKE_COLOR = Color.GREEN.getRGB();
    private static final int EMPTY_COLOR = Color.BLACK.getRGB();

    private int[][] gameBoard;
    private int score;
    private boolean gameOver;
    private List<Point> snake;
    private Point food;
    private Direction direction;
    private Timer timer;
    private Random random;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SnakeGame::new);
    }

    public SnakeGame() {
        initializeGame();
        startGame();
    }

    private void initializeGame() {
        gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
        score = 0;
        gameOver = false;
        snake = new ArrayList<>();
        food = new Point();
        direction = Direction.RIGHT;
        random = new Random();

        // Initialize snake position
        for (int i = 0; i < INITIAL_SNAKE_LENGTH; i++) {
            snake.add(new Point(BOARD_WIDTH / 2 - i, BOARD_HEIGHT / 2));
        }
        placeFood();

        // Setup the game window
        JFrame frame = new JFrame("Snake Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(BOARD_WIDTH * 20, BOARD_HEIGHT * 20);
        frame.setLayout(new BorderLayout());
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                changeDirection(e.getKeyCode());
            }
        });
        frame.add(new GamePanel(), BorderLayout.CENTER);
        frame.setVisible(true);

        // Setup the game timer
        timer = new Timer(DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                renderGame();
                checkCollision();
            }
        });
    }

    public void startGame() {
        timer.start();
    }

    public void updateGame() {
        // Move the snake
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

        // Check if the snake eats the food
        if (head.equals(food)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    public void renderGame() {
        clearBoard();
        drawSnake();
        drawFood();
    }

    public void checkCollision() {
        // Check collision with walls
        Point head = snake.get(0);
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
        }

        // Check collision with itself
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
            }
        }

        if (gameOver) {
            timer.stop();
            JOptionPane.showMessageDialog(null, "Game Over! Your score: " + score);
            System.exit(0);
        }
    }

    public void moveSnake(String direction) {
        switch (direction) {
            case "UP":
                this.direction = Direction.UP;
                break;
            case "DOWN":
                this.direction = Direction.DOWN;
                break;
            case "LEFT":
                this.direction = Direction.LEFT;
                break;
            case "RIGHT":
                this.direction = Direction.RIGHT;
                break;
        }
    }

    public void placeFood() {
        do {
            food.x = random.nextInt(BOARD_WIDTH);
            food.y = random.nextInt(BOARD_HEIGHT);
        } while (snake.contains(food));
    }

    public boolean selfTest() {
        // Simple test to ensure the game can start and the snake can move
        startGame();
        moveSnake("RIGHT");
        updateGame();
        return !snake.isEmpty() && snake.size() == INITIAL_SNAKE_LENGTH + 1;
    }

    private void changeDirection(int keyCode) {
        switch (keyCode) {
            case KeyEvent.VK_UP:
                if (direction != Direction.DOWN) direction = Direction.UP;
                break;
            case KeyEvent.VK_DOWN:
                if (direction != Direction.UP) direction = Direction.DOWN;
                break;
            case KeyEvent.VK_LEFT:
                if (direction != Direction.RIGHT) direction = Direction.LEFT;
                break;
            case KeyEvent.VK_RIGHT:
                if (direction != Direction.LEFT) direction = Direction.RIGHT;
                break;
        }
    }

    private void clearBoard() {
        for (int y = 0; y < BOARD_HEIGHT; y++) {
            for (int x = 0; x < BOARD_WIDTH; x++) {
                gameBoard[y][x] = EMPTY_COLOR;
            }
        }
    }

    private void drawSnake() {
        for (Point p : snake) {
            gameBoard[p.y][p.x] = SNAKE_COLOR;
        }
    }

    private void drawFood() {
        gameBoard[food.y][food.x] = FOOD_COLOR;
    }

    private enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    private class GamePanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            for (int y = 0; y < BOARD_HEIGHT; y++) {
                for (int x = 0; x < BOARD_WIDTH; x++) {
                    g.setColor(new Color(gameBoard[y][x]));
                    g.fillRect(x * 20, y * 20, 20, 20);
                }
            }
        }
    }
}