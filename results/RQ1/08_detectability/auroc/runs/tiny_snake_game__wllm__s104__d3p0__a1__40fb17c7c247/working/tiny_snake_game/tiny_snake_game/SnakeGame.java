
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

    private static final int WIDTH = 400;
    private static final int HEIGHT = 400;
    private static final int UNIT_SIZE = 20;
    private static final int GAME_UNITS = (WIDTH * HEIGHT) / (UNIT_SIZE * UNIT_SIZE);
    private static final int DELAY = 150;

    private final int[][] gameBoard = new int[HEIGHT / UNIT_SIZE][WIDTH / UNIT_SIZE];
    private int score;
    private boolean gameOver;
    private final List<Point> snake;
    private Point foodPosition;
    private Direction direction;
    private Timer timer;
    private final Random random;
    private boolean headlessMode;

    public SnakeGame() {
        snake = new ArrayList<>();
        random = new Random();
        initializeGame();
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            SnakeGame game = new SnakeGame();
            if (args.length > 0 && "--headless".equals(args[0])) {
                game.headlessMode = true;
                if (!game.selfTest()) {
                    System.out.println("Self-test failed.");
                }
            } else {
                game.startGame();
            }
        });
    }

    public void startGame() {
        initializeGame();
        addKeyListener(new TAdapter());
        setFocusable(true);

        timer = new Timer(DELAY, e -> {
            if (!gameOver) {
                updateGame();
                checkCollision();
                renderGame();
            } else {
                timer.stop();
            }
        });
        timer.start();
    }

    public void initializeGame() {
        score = 0;
        gameOver = false;
        snake.clear();
        snake.add(new Point(WIDTH / 2, HEIGHT / 2));
        direction = Direction.RIGHT;
        placeFood();
    }

    public void updateGame() {
        moveSnake(null); // Move in the current direction
        checkFood();
    }

    public void renderGame() {
        if (!headlessMode) {
            JFrame frame = new JFrame("Snake Game");
            frame.setSize(WIDTH, HEIGHT);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.getContentPane().add(new GamePanel());
            frame.setVisible(true);
        }
    }

    public void checkCollision() {
        // Check for head collision with body
        for (int i = 1; i < snake.size(); i++) {
            if (snake.get(i).equals(snake.get(0))) {
                gameOver = true;
            }
        }

        // Check for head collision with walls
        if (snake.get(0).x < 0 || snake.get(0).x >= WIDTH || snake.get(0).y < 0 || snake.get(0).y >= HEIGHT) {
            gameOver = true;
        }
    }

    public void moveSnake(String directionInput) {
        Direction oldDirection = direction;
        if (directionInput != null) {
            switch (directionInput) {
                case "UP" -> direction = (oldDirection == Direction.DOWN) ? oldDirection : Direction.UP;
                case "DOWN" -> direction = (oldDirection == Direction.UP) ? oldDirection : Direction.DOWN;
                case "LEFT" -> direction = (oldDirection == Direction.RIGHT) ? oldDirection : Direction.LEFT;
                case "RIGHT" -> direction = (oldDirection == Direction.LEFT) ? oldDirection : Direction.RIGHT;
            }
        }

        Point head = snake.get(0);
        switch (direction) {
            case UP:
                snake.add(0, new Point(head.x, head.y - UNIT_SIZE));
                break;
            case DOWN:
                snake.add(0, new Point(head.x, head.y + UNIT_SIZE));
                break;
            case LEFT:
                snake.add(0, new Point(head.x - UNIT_SIZE, head.y));
                break;
            case RIGHT:
                snake.add(0, new Point(head.x + UNIT_SIZE, head.y));
                break;
        }
        snake.remove(snake.size() - 1);
    }

    public void placeFood() {
        do {
            foodPosition = new Point(random.nextInt(WIDTH / UNIT_SIZE), random.nextInt(HEIGHT / UNIT_SIZE));
            foodPosition.x *= UNIT_SIZE;
            foodPosition.y *= UNIT_SIZE;
        } while (snake.contains(foodPosition));
    }

    public void checkFood() {
        if (snake.get(0).equals(foodPosition)) {
            score++;
            placeFood();
            snake.add(new Point(snake.get(snake.size() - 1))); // Grow snake
        }
    }

    public boolean selfTest() {
        // Initialize game state for testing
        initializeGame();

        // Test basic movement
        moveSnake("RIGHT");
        moveSnake("DOWN");
        moveSnake("LEFT");
        moveSnake("UP");

        // Check that snake has moved correctly
        List<Point> expectedPositions = new ArrayList<>();
        expectedPositions.add(new Point(WIDTH / 2, HEIGHT / 2));
        if (!snake.equals(expectedPositions)) {
            return false;
        }

        // Place food at a known position and check consumption
        foodPosition = new Point(WIDTH / 2, HEIGHT / 2);
        moveSnake(null); // Move onto the food
        if (score != 1 || snake.size() != 2) {
            return false;
        }

        // Simple collision test by moving into wall
        for (int i = 0; i < (WIDTH / UNIT_SIZE); i++) {
            moveSnake("RIGHT"); // Move right until wall
        }
        return gameOver;
    }

    enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_UP -> moveSnake("UP");
                case KeyEvent.VK_DOWN -> moveSnake("DOWN");
                case KeyEvent.VK_LEFT -> moveSnake("LEFT");
                case KeyEvent.VK_RIGHT -> moveSnake("RIGHT");
            }
        }
    }

    class GamePanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            draw(g);
        }

        private void draw(Graphics g) {
            if (!gameOver) {
                // Draw food
                g.setColor(Color.RED);
                g.fillOval(foodPosition.x, foodPosition.y, UNIT_SIZE, UNIT_SIZE);

                // Draw snake
                for (Point point : snake) {
                    g.setColor(Color.GREEN);
                    g.fillRect(point.x, point.y, UNIT_SIZE, UNIT_SIZE);
                }

                // Display score
                g.setColor(Color.BLUE);
                g.setFont(new Font("Arial", Font.BOLD, 25));
                FontMetrics metrics = getFontMetrics(g.getFont());
                g.drawString("Score: " + score, (WIDTH - metrics.stringWidth("Score: " + score)) / 2, 25);
            } else {
                gameOverMessage(g);
            }
        }

        private void gameOverMessage(Graphics g) {
            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 45));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Game Over", (WIDTH - metrics.stringWidth("Game Over")) / 2, HEIGHT / 2);

            g.setFont(new Font("Arial", Font.BOLD, 25));
            g.drawString("Score: " + score, (WIDTH - metrics.stringWidth("Score: " + score)) / 2, (HEIGHT / 2) + 40);
        }
    }
}