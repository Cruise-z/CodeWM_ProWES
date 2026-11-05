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
    private static final int BOARD_WIDTH = 20;
    private static final int BOARD_HEIGHT = 20;
    private static final int INITIAL_SNAKE_LENGTH = 3;
    private static final int FOOD_COLOR = Color.RED.getRGB();
    private static final int SNAKE_COLOR = Color.GREEN.getRGB();
    private static final int BACKGROUND_COLOR = Color.BLACK.getRGB();
    private static final int DELAY = 150; // Delay in milliseconds

    private int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private int score = 0;
    private boolean gameOver = false;
    private Direction direction = Direction.RIGHT;
    private List<Point> snake = new ArrayList<>();
    private Point foodPosition;
    private Random random = new Random();

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SnakeGame game = new SnakeGame();
            if (args.length > 0 && args[0].equals("headless")) {
                game.selfTest();
            } else {
                game.startGame();
            }
        });
    }

    public void startGame() {
        initializeGame();
        JFrame frame = new JFrame("Snake Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(BOARD_WIDTH * 20, BOARD_HEIGHT * 20);
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                changeDirection(e.getKeyCode());
            }
        });
        frame.getContentPane().add(new GamePanel());
        frame.setVisible(true);

        Timer timer = new Timer(DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                renderGame();
                checkCollision();
                if (gameOver) {
                    ((Timer) e.getSource()).stop();
                    JOptionPane.showMessageDialog(frame, "Game Over! Score: " + score, "Game Over",
                            JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });
        timer.start();
    }

    public void initializeGame() {
        snake.clear();
        score = 0;
        gameOver = false;
        direction = Direction.RIGHT;
        for (int i = 0; i < INITIAL_SNAKE_LENGTH; i++) {
            snake.add(new Point(i, 0));
        }
        placeFood();
    }

    public void updateGame() {
        moveSnake(null); // Pass null to use the current direction
    }

    public void renderGame() {
        for (int y = 0; y < BOARD_HEIGHT; y++) {
            for (int x = 0; x < BOARD_WIDTH; x++) {
                gameBoard[y][x] = BACKGROUND_COLOR;
            }
        }
        for (Point point : snake) {
            gameBoard[point.y][point.x] = SNAKE_COLOR;
        }
        gameBoard[foodPosition.y][foodPosition.x] = FOOD_COLOR;
    }

    public void checkCollision() {
        Point head = snake.get(0);
        // Check for boundary collision
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
            return;
        }
        // Check for self collision
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
                return;
            }
        }
        // Check for food collision
        if (head.equals(foodPosition)) {
            score++;
            placeFood();
        }
    }

    public void moveSnake(String directionString) {
        if (directionString != null) {
            switch (directionString) {
                case "UP":
                    if (this.direction != Direction.DOWN) this.direction = Direction.UP;
                    break;
                case "DOWN":
                    if (this.direction != Direction.UP) this.direction = Direction.DOWN;
                    break;
                case "LEFT":
                    if (this.direction != Direction.RIGHT) this.direction = Direction.LEFT;
                    break;
                case "RIGHT":
                    if (this.direction != Direction.LEFT) this.direction = Direction.RIGHT;
                    break;
            }
        }
        Point head = snake.get(0);
        Point nextHead = switch (direction) {
            case UP -> new Point(head.x, head.y - 1);
            case DOWN -> new Point(head.x, head.y + 1);
            case LEFT -> new Point(head.x - 1, head.y);
            case RIGHT -> new Point(head.x + 1, head.y);
        };
        snake.add(0, nextHead);
        snake.remove(snake.size() - 1); // Move the tail
    }

    public void placeFood() {
        do {
            foodPosition = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        } while (snake.contains(foodPosition));
    }

    public void changeDirection(int keyCode) {
        switch (keyCode) {
            case KeyEvent.VK_UP:
                moveSnake("UP");
                break;
            case KeyEvent.VK_DOWN:
                moveSnake("DOWN");
                break;
            case KeyEvent.VK_LEFT:
                moveSnake("LEFT");
                break;
            case KeyEvent.VK_RIGHT:
                moveSnake("RIGHT");
                break;
        }
    }

    public boolean selfTest() {
        // Simple test cases to verify game mechanics
        initializeGame();

        // Move right into food
        moveSnake("RIGHT"); // Food should be placed automatically
        moveSnake("RIGHT"); // Eat the food
        moveSnake("RIGHT"); // Eat the food

        // Verify score increased
        if (score != 2) {
            System.out.println("Self-test failed: Expected score of 2, got " + score);
            return false;
        }

        // Move down into itself
        moveSnake("DOWN");
        moveSnake("DOWN");
        moveSnake("DOWN");
        moveSnake("DOWN");

        // Verify game over
        if (!gameOver) {
            System.out.println("Self-test failed: Expected game over, game not over");
            return false;
        }

        System.out.println("All self-tests passed.");
        return true;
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