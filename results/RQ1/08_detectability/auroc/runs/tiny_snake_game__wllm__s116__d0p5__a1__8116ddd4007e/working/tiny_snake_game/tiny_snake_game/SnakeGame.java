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
    private static final int FOOD_QUANTITY = 1;

    private int[][] gameBoard;
    private int score;
    private boolean gameOver;
    private List<Point> snake;
    private List<Point> foodList;
    private Random random;
    private Timer timer;
    private Direction direction;
    private boolean headlessMode;

    public SnakeGame(boolean headlessMode) {
        this.headlessMode = headlessMode;
        gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
        snake = new ArrayList<>();
        foodList = new ArrayList<>();
        random = new Random();
        direction = Direction.RIGHT;
        score = 0;
        gameOver = false;
        initGame();
    }

    public static void main(String[] args) {
        boolean headlessMode = args.length > 0 && args[0].equals("headless");
        SwingUtilities.invokeLater(() -> {
            SnakeGame game = new SnakeGame(headlessMode);
            game.startGame();
        });
    }

    public void startGame() {
        if (!headlessMode) {
            JFrame frame = new JFrame("Snake Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.addKeyListener(new TAdapter());
            frame.getContentPane().add(this);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        }
        timer = new Timer(DELAY, new GameCycle());
        timer.start();
    }

    public void updateGame() {
        if (gameOver) {
            timer.stop();
            return;
        }

        moveSnake(direction);
        checkCollision();
        if (foodList.isEmpty()) {
            placeFood();
        }
    }

    public void renderGame() {
        if (!headlessMode) {
            repaint();
        }
    }

    public void checkCollision() {
        // Check if head collides with body or wall
        Point head = snake.get(0);
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
                break;
            }
        }
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
        }
    }

    public void moveSnake(Direction direction) {
        Point head = snake.get(0);
        Point newHead = switch (direction) {
            case UP -> new Point(head.x, head.y - 1);
            case DOWN -> new Point(head.x, head.y + 1);
            case LEFT -> new Point(head.x - 1, head.y);
            case RIGHT -> new Point(head.x + 1, head.y);
        };

        snake.add(0, newHead);

        // Check if snake eats food
        if (foodList.contains(newHead)) {
            foodList.remove(newHead);
            score++;
        } else {
            snake.remove(snake.size() - 1); // Move snake by removing tail
        }
    }

    public void placeFood() {
        while (foodList.size() < FOOD_QUANTITY) {
            Point food = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
            if (!snake.contains(food)) {
                foodList.add(food);
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    private void draw(Graphics g) {
        if (gameOver) {
            gameOverMessage(g);
            return;
        }

        // Draw food
        for (Point food : foodList) {
            g.setColor(Color.RED);
            g.fillRect(food.x * 20, food.y * 20, 20, 20);
        }

        // Draw snake
        for (Point point : snake) {
            g.setColor(Color.GREEN);
            g.fillRect(point.x * 20, point.y * 20, 20, 20);
        }

        // Draw score
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 14));
        g.drawString("Score: " + score, 10, 20);
    }

    private void gameOverMessage(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 48));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Game Over", (getWidth() - metrics.stringWidth("Game Over")) / 2, getHeight() / 2);
    }

    private void initGame() {
        snake.add(new Point(5, 5));
        placeFood();
    }

    public boolean selfTest() {
        // Basic self-test to ensure game mechanics work
        int initialScore = score;
        moveSnake(Direction.RIGHT);
        moveSnake(Direction.RIGHT);
        moveSnake(Direction.DOWN);
        moveSnake(Direction.DOWN);
        moveSnake(Direction.LEFT);
        moveSnake(Direction.LEFT);
        moveSnake(Direction.UP);
        moveSnake(Direction.UP);
        return score == initialScore + 1; // Should have eaten one food item
    }

    private class GameCycle implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            updateGame();
            renderGame();
        }
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (direction != Direction.RIGHT)) {
                direction = Direction.LEFT;
            }

            if ((key == KeyEvent.VK_RIGHT) && (direction != Direction.LEFT)) {
                direction = Direction.RIGHT;
            }

            if ((key == KeyEvent.VK_UP) && (direction != Direction.DOWN)) {
                direction = Direction.UP;
            }

            if ((key == KeyEvent.VK_DOWN) && (direction != Direction.UP)) {
                direction = Direction.DOWN;
            }
        }
    }

    private enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}