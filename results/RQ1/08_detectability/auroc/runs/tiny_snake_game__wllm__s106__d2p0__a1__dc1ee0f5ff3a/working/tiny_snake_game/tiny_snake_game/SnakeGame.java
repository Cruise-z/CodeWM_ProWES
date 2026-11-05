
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
    private static final int FOOD_AMOUNT = 1;
    private static final int DELAY = 150; // Delay in milliseconds

    private int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private int score = 0;
    private boolean gameOver = false;
    private List<Point> snake = new ArrayList<>();
    private List<Point> foodList = new ArrayList<>();
    private Random random = new Random();
    private Direction currentDirection = Direction.RIGHT;
    private enum Direction { UP, DOWN, LEFT, RIGHT }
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
        initializeGame();
        createUI();
        startGameLoop();
    }

    private void initializeGame() {
        snake.clear();
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        score = 0;
        gameOver = false;
        placeFood();
    }

    private void createUI() {
        frame = new JFrame("Snake Game");
        panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                renderGame(g);
            }
        };
        panel.setPreferredSize(new Dimension(BOARD_WIDTH * 20, BOARD_HEIGHT * 20));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().add(panel);
        frame.pack();
        frame.setVisible(true);

        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                changeDirection(e.getKeyCode());
            }
        });
    }

    private void changeDirection(int keyCode) {
        switch (keyCode) {
            case KeyEvent.VK_UP:
                if (currentDirection != Direction.DOWN) currentDirection = Direction.UP;
                break;
            case KeyEvent.VK_DOWN:
                if (currentDirection != Direction.UP) currentDirection = Direction.DOWN;
                break;
            case KeyEvent.VK_LEFT:
                if (currentDirection != Direction.RIGHT) currentDirection = Direction.LEFT;
                break;
            case KeyEvent.VK_RIGHT:
                if (currentDirection != Direction.LEFT) currentDirection = Direction.RIGHT;
                break;
        }
    }

    private void startGameLoop() {
        timer = new Timer(DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                if (gameOver) {
                    timer.stop();
                    JOptionPane.showMessageDialog(frame, "Game Over! Score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
                    System.exit(0);
                } else {
                    panel.repaint();
                }
            }
        });
        timer.start();
    }

    public void updateGame() {
        moveSnake();
        checkCollision();
        consumeFood();
    }

    private void moveSnake() {
        Point head = new Point(snake.get(0));
        switch (currentDirection) {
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

    private void checkCollision() {
        Point head = snake.get(0);
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
            return;
        }
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
                return;
            }
        }
    }

    private void consumeFood() {
        for (Point food : foodList) {
            if (snake.get(0).equals(food)) {
                score += 10;
                snake.add(new Point(snake.get(snake.size() - 1))); // Grow snake
                foodList.remove(food);
                placeFood();
                break;
            }
        }
    }

    public void renderGame(Graphics g) {
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, BOARD_WIDTH * 20, BOARD_HEIGHT * 20);
        g.setColor(Color.GREEN);
        for (Point point : snake) {
            g.fillRect(point.x * 20, point.y * 20, 20, 20);
        }
        g.setColor(Color.RED);
        for (Point point : foodList) {
            g.fillRect(point.x * 20, point.y * 20, 20, 20);
        }
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 14));
        g.drawString("Score: " + score, 10, 20);
    }

    public void checkCollision() {
        // Collision detection logic is already handled in `updateGame`
    }

    public void moveSnake(String direction) {
        switch (direction) {
            case "UP":
                currentDirection = Direction.UP;
                break;
            case "DOWN":
                currentDirection = Direction.DOWN;
                break;
            case "LEFT":
                currentDirection = Direction.LEFT;
                break;
            case "RIGHT":
                currentDirection = Direction.RIGHT;
                break;
        }
    }

    public void placeFood() {
        for (int i = 0; i < FOOD_AMOUNT; i++) {
            Point food;
            do {
                food = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
            } while (snake.contains(food) || foodList.contains(food));
            foodList.add(food);
        }
    }

    public boolean selfTest() {
        // Implement self-test logic here if required
        return true;
    }
}