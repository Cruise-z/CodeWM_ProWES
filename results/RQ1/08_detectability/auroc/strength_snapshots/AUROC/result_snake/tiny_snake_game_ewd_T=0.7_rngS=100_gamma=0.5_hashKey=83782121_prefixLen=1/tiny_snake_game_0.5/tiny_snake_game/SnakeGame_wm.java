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
    private static final int FOOD_SIZE = 10;
    private static final int INITIAL_SNAKE_SIZE = 3;

    private int[][] gameBoard;
    private int score;
    private boolean gameOver;
    private List<Point> snake;
    private Point food;
    private Timer timer;
    private Direction direction;
    private boolean runningHeadless;

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame();
        game.main(args);
    }

    public void main(String[] args) {
        if (args.length > 0 && args[0].equals("headless")) {
            runningHeadless = true;
            selfTest();
        } else {
            runningHeadless = false;
            startGame();
        }
    }

    public void startGame() {
        gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
        snake = new ArrayList<>();
        score = 0;
        gameOver = false;
        direction = Direction.RIGHT;

        // Initialize snake
        for (int i = 0; i < INITIAL_SNAKE_SIZE; i++) {
            snake.add(new Point(BOARD_WIDTH / 2 - i, BOARD_HEIGHT / 2));
        }

        placeFood();

        if (!runningHeadless) {
            JFrame frame = new JFrame("Snake Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());
            frame.addKeyListener(new TAdapter());
            frame.add(new GamePanel(), BorderLayout.CENTER);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            timer = new Timer(DELAY, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    updateGame();
                    renderGame();
                    checkCollision();
                }
            });
            timer.start();
        }
    }

    public void updateGame() {
        if (!gameOver) {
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

            if (head.equals(food)) {
                score++;
                placeFood();
            } else {
                snake.remove(snake.size() - 1);
            }
        }
    }

    public void renderGame() {
        if (!runningHeadless) {
            GamePanel panel = (GamePanel) ((JFrame) SwingUtilities.getWindowAncestor(timer)).getContentPane().getComponent(0);
            panel.repaint();
        }
    }

    public void checkCollision() {
        Point head = snake.get(0);

        // Check for wall collision
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
        }

        // Check for self-collision
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
            }
        }

        if (gameOver) {
            timer.stop();
        }
    }

    public void moveSnake(String directionStr) {
        Direction newDirection = Direction.valueOf(directionStr.toUpperCase());
        if ((newDirection == Direction.UP && direction != Direction.DOWN) ||
            (newDirection == Direction.DOWN && direction != Direction.UP) ||
            (newDirection == Direction.LEFT && direction != Direction.RIGHT) ||
            (newDirection == Direction.RIGHT && direction != Direction.LEFT)) {
            direction = newDirection;
        }
    }

    public void placeFood() {
        Random random = new Random();
        do {
            food = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        } while (snake.contains(food));
    }

    public boolean selfTest() {
        // Simple test to ensure the game logic works
        startGame();

        // Test initial state
        if (snake.size() != INITIAL_SNAKE_SIZE || score != 0 || gameOver) {
            return false;
        }

        // Test moving snake
        moveSnake("RIGHT");
        updateGame();
        if (snake.get(0).x != BOARD_WIDTH / 2 + 1 || snake.size() != INITIAL_SNAKE_SIZE) {
            return false;
        }

        // Test eating food
        food = new Point(BOARD_WIDTH / 2 + 1, BOARD_HEIGHT / 2);
        updateGame();
        if (snake.size() != INITIAL_SNAKE_SIZE + 1 || score != 1) {
            return false;
        }

        // Test collision with wall
        for (int i = 0; i < BOARD_WIDTH - snake.get(0).x; i++) {
            moveSnake("RIGHT");
            updateGame();
        }
        if (!gameOver) {
            return false;
        }

        return true;
    }

    private class GamePanel extends JPanel {
        public GamePanel() {
            setBackground(Color.BLACK);
            setPreferredSize(new Dimension(BOARD_WIDTH * FOOD_SIZE, BOARD_HEIGHT * FOOD_SIZE));
            setFocusable(true);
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
                g.fillRect(food.x * FOOD_SIZE, food.y * FOOD_SIZE, FOOD_SIZE, FOOD_SIZE);

                // Draw snake
                for (Point point : snake) {
                    g.setColor(Color.GREEN);
                    g.fillRect(point.x * FOOD_SIZE, point.y * FOOD_SIZE, FOOD_SIZE, FOOD_SIZE);
                }

                Toolkit.getDefaultToolkit().sync();
            } else {
                // Game over message
                g.setColor(Color.WHITE);
                g.setFont(new Font("Helvetica", Font.BOLD, 40));
                FontMetrics metrics = getFontMetrics(g.getFont());
                g.drawString("Game Over", (getWidth() - metrics.stringWidth("Game Over")) / 2, getHeight() / 2);
            }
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
}