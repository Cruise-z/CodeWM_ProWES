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
    private Direction direction;
    private Timer timer;
    private Random random;

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SnakeGame game = new SnakeGame();
            game.startGame();
        });
    }

    public SnakeGame() {
        gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
        score = 0;
        gameOver = false;
        snake = new ArrayList<>();
        direction = Direction.RIGHT;
        random = new Random();

        initializeSnake();
        placeFood();

        timer = new Timer(DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                renderGame();
                checkCollision();
                if (gameOver) {
                    timer.stop();
                }
            }
        });

        JFrame frame = new JFrame("Snake Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                changeDirection(e.getKeyCode());
            }
        });
        frame.setContentPane(new GamePanel());
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public void startGame() {
        timer.start();
    }

    public void updateGame() {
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

    public void renderGame() {
        // Rendering is handled by the GamePanel class
    }

    public void checkCollision() {
        Point head = snake.get(0);
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
        }
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
                break;
            }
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
        int x, y;
        do {
            x = random.nextInt(BOARD_WIDTH);
            y = random.nextInt(BOARD_HEIGHT);
        } while (snake.contains(new Point(x, y)));
        food = new Point(x, y);
    }

    public boolean selfTest() {
        // Basic self-test to ensure the game can run
        initializeSnake();
        placeFood();
        updateGame();
        checkCollision();
        return !gameOver;
    }

    private void initializeSnake() {
        snake.clear();
        for (int i = 0; i < INITIAL_SNAKE_SIZE; i++) {
            snake.add(new Point(INITIAL_SNAKE_SIZE - i - 1, 0));
        }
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

    private class GamePanel extends JPanel {
        public GamePanel() {
            setPreferredSize(new Dimension(BOARD_WIDTH * FOOD_SIZE, BOARD_HEIGHT * FOOD_SIZE));
            setBackground(Color.BLACK);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            draw(g);
        }

        private void draw(Graphics g) {
            if (!gameOver) {
                g.setColor(Color.RED);
                g.fillOval(food.x * FOOD_SIZE, food.y * FOOD_SIZE, FOOD_SIZE, FOOD_SIZE);

                for (Point point : snake) {
                    g.setColor(Color.GREEN);
                    g.fillRect(point.x * FOOD_SIZE, point.y * FOOD_SIZE, FOOD_SIZE, FOOD_SIZE);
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
            g.drawString(msg, (BOARD_WIDTH * FOOD_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * FOOD_SIZE / 2);
        }
    }
}