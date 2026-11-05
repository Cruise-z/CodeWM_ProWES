
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SnakeGame implements ActionListener {
    private static final int BOARD_WIDTH = 20;
    private static final int BOARD_HEIGHT = 20;
    private static final int INITIAL_SNAKE_LENGTH = 3;
    private static final int FOOD_VALUE = 10;
    private static final int DELAY = 150; // Delay in milliseconds

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private final List<Point> snake = new ArrayList<>();
    private Point foodPosition;
    private int score;
    private boolean gameOver;
    private Direction direction;
    private Random random;
    private Timer timer;
    private JFrame frame;
    private JPanel panel;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SnakeGame game = new SnakeGame();
            game.startGame();
        });
    }

    public void startGame() {
        initGame();
        createAndShowGUI();
        timer.start();
    }

    public void updateGame() {
        if (gameOver) {
            return;
        }
        moveSnake();
        checkCollision();
        if (snake.get(0).equals(foodPosition)) {
            eatFood();
        }
    }

    public void renderGame() {
        Graphics g = panel.getGraphics();
        drawGame(g);
        g.dispose();
    }

    public void checkCollision() {
        Point head = snake.get(0);
        // Check for wall collision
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
        snake.add(0, head);
        snake.remove(snake.size() - 1);
    }

    public void placeFood() {
        foodPosition = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        while (snake.contains(foodPosition)) {
            foodPosition = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        }
    }

    public void eatFood() {
        snake.add(new Point(snake.get(snake.size() - 1)));
        score += FOOD_VALUE;
        placeFood();
    }

    public boolean selfTest() {
        // Simple self-test to verify game mechanics
        initGame();
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        moveSnake("DOWN");
        moveSnake("DOWN");
        moveSnake("DOWN");
        checkCollision();
        return !gameOver && score == 0;
    }

    private void initGame() {
        snake.clear();
        score = 0;
        gameOver = false;
        direction = Direction.RIGHT;
        random = new Random();
        timer = new Timer(DELAY, this);
        for (int i = 0; i < INITIAL_SNAKE_LENGTH; i++) {
            snake.add(new Point(i, 0));
        }
        placeFood();
    }

    private void createAndShowGUI() {
        frame = new JFrame("Snake Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(BOARD_WIDTH * 20, BOARD_HEIGHT * 20);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setLayout(new BorderLayout());
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_UP:
                        if (direction != Direction.DOWN) {
                            moveSnake("UP");
                        }
                        break;
                    case KeyEvent.VK_DOWN:
                        if (direction != Direction.UP) {
                            moveSnake("DOWN");
                        }
                        break;
                    case KeyEvent.VK_LEFT:
                        if (direction != Direction.RIGHT) {
                            moveSnake("LEFT");
                        }
                        break;
                    case KeyEvent.VK_RIGHT:
                        if (direction != Direction.LEFT) {
                            moveSnake("RIGHT");
                        }
                        break;
                }
            }
        });
        panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawGame(g);
            }
        };
        frame.add(panel);
        frame.setVisible(true);
    }

    private void drawGame(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.RED);
            g.fillOval(foodPosition.x * 20, foodPosition.y * 20, 20, 20);
            g.setColor(Color.GREEN);
            for (Point point : snake) {
                g.fillRect(point.x * 20, point.y * 20, 20, 20);
            }
            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("Score: " + score, 10, 20);
        } else {
            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("Game Over", (BOARD_WIDTH * 20) / 4, (BOARD_HEIGHT * 20) / 2);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
    }

    enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}