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
    private static final int DELAY = 150;
    private static final int FOOD_CHAR = 0x1F34E; // 🍎 Unicode for apple
    private static final int SNAKE_CHAR = 0x1F40D; // 🐍 Unicode for snake

    private int[][] gameBoard;
    private int score;
    private boolean gameOver;
    private List<Point> snake;
    private Point foodPosition;
    private Direction direction;
    private Timer timer;
    private Random random;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SnakeGame().startGame());
    }

    public SnakeGame() {
        this.gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
        this.score = 0;
        this.gameOver = false;
        this.snake = new ArrayList<>();
        this.foodPosition = new Point();
        this.direction = Direction.RIGHT;
        this.random = new Random();
        initializeGame();
    }

    public void startGame() {
        createUI();
        placeFood();
        timer = new Timer(DELAY, e -> updateGame());
        timer.start();
    }

    public void updateGame() {
        if (gameOver) {
            timer.stop();
            return;
        }
        moveSnake();
        checkCollision();
        renderGame();
    }

    public void renderGame() {
        // This method can be expanded to handle different rendering modes
        // For now, we'll just print the board to the console for simplicity
        System.out.println("Score: " + score);
        for (int y = 0; y < BOARD_HEIGHT; y++) {
            for (int x = 0; x < BOARD_WIDTH; x++) {
                if (foodPosition.x == x && foodPosition.y == y) {
                    System.out.print(Character.toChars(FOOD_CHAR)[0]);
                } else if (isSnakeAt(x, y)) {
                    System.out.print(Character.toChars(SNAKE_CHAR)[0]);
                } else {
                    System.out.print(".");
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    public void checkCollision() {
        // Check if snake collides with itself or the wall
        Point head = snake.get(0);
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
            return;
        }
        for (int i = 1; i < snake.size(); i++) {
            if (snake.get(i).equals(head)) {
                gameOver = true;
                return;
            }
        }
        // Check if snake eats food
        if (head.equals(foodPosition)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1); // Move tail
        }
    }

    public void moveSnake() {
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
        snake.add(0, head); // Move head
    }

    public void placeFood() {
        do {
            foodPosition.setLocation(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        } while (isSnakeAt(foodPosition.x, foodPosition.y));
    }

    public void selfTest() {
        // Implement self-test logic here
        // For now, we'll just assume the game starts and ends correctly
        startGame();
        timer.stop();
        assert gameOver : "Game over condition not met";
    }

    private boolean isSnakeAt(int x, int y) {
        for (Point segment : snake) {
            if (segment.x == x && segment.y == y) {
                return true;
            }
        }
        return false;
    }

    private void initializeGame() {
        snake.clear();
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        score = 0;
        gameOver = false;
    }

    private void createUI() {
        JFrame frame = new JFrame("Snake Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        Canvas canvas = new Canvas();
        canvas.setPreferredSize(new Dimension(BOARD_WIDTH * 20, BOARD_HEIGHT * 20));
        canvas.setBackground(Color.BLACK);
        canvas.setFocusable(true);
        canvas.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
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
        });
        frame.add(canvas, BorderLayout.CENTER);

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    private static class Canvas extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;

            for (Point segment : SnakeGame.this.snake) {
                drawSquare(g2d, segment.x, segment.y, Color.GREEN);
            }
            drawSquare(g2d, SnakeGame.this.foodPosition.x, SnakeGame.this.foodPosition.y, Color.RED);
        }

        private void drawSquare(Graphics2D g2d, int x, int y, Color color) {
            g2d.setColor(color);
            g2d.fillRect(x * 20, y * 20, 20, 20);
            g2d.setColor(Color.BLACK);
            g2d.drawRect(x * 20, y * 20, 20, 20);
        }
    }
}