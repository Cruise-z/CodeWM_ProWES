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
    private static final int FOOD_CHAR = 0;
    private static final int SNAKE_CHAR = 1;
    private static final int EMPTY_CHAR = 2;
    private static final int DELAY = 150;
    private static final Random RANDOM = new Random();

    private int[][] gameBoard;
    private int score;
    private boolean gameOver;
    private List<Point> snake;
    private Point foodPosition;
    private Direction direction;
    private Timer timer;
    private boolean headlessMode;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SnakeGame game = new SnakeGame();
            game.mainMenu();
        });
    }

    public void startGame() {
        gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
        snake = new ArrayList<>();
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        score = 0;
        gameOver = false;
        direction = Direction.RIGHT;
        headlessMode = false;
        placeFood();
        initializeGraphics();
        timer.start();
    }

    public void updateGame() {
        if (gameOver) {
            return;
        }
        moveSnake();
        checkCollision();
    }

    public void renderGame() {
        if (headlessMode) {
            return;
        }
        repaint();
    }

    public void checkCollision() {
        Point head = snake.get(0);
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
        }
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
            }
        }
    }

    public void moveSnake(String newDirection) {
        switch (newDirection) {
            case "UP":
                if (direction != Direction.DOWN) direction = Direction.UP;
                break;
            case "DOWN":
                if (direction != Direction.UP) direction = Direction.DOWN;
                break;
            case "LEFT":
                if (direction != Direction.RIGHT) direction = Direction.LEFT;
                break;
            case "RIGHT":
                if (direction != Direction.LEFT) direction = Direction.RIGHT;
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
        if (head.equals(foodPosition)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    public void placeFood() {
        do {
            foodPosition = new Point(RANDOM.nextInt(BOARD_WIDTH), RANDOM.nextInt(BOARD_HEIGHT));
        } while (snake.contains(foodPosition));
    }

    public boolean selfTest() {
        // Simple test to ensure the game can start and update
        startGame();
        moveSnake("RIGHT");
        updateGame();
        return !gameOver && score == 0 && snake.size() == 2;
    }

    private void initializeGraphics() {
        JFrame frame = new JFrame("Snake Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().add(this);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                moveSnake(keyToDirection(e.getKeyCode()));
            }
        });
        timer = new Timer(DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                renderGame();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBoard(g);
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(BOARD_WIDTH * 20, BOARD_HEIGHT * 20);
    }

    private void drawBoard(Graphics g) {
        for (int y = 0; y < BOARD_HEIGHT; y++) {
            for (int x = 0; x < BOARD_WIDTH; x++) {
                if (new Point(x, y).equals(foodPosition)) {
                    drawCell(g, x, y, Color.RED);
                } else if (isSnakePart(x, y)) {
                    drawCell(g, x, y, Color.GREEN);
                } else {
                    drawCell(g, x, y, Color.BLACK);
                }
            }
        }
    }

    private boolean isSnakePart(int x, int y) {
        for (Point point : snake) {
            if (point.x == x && point.y == y) {
                return true;
            }
        }
        return false;
    }

    private void drawCell(Graphics g, int x, int y, Color color) {
        g.setColor(color);
        g.fillRect(x * 20, y * 20, 20, 20);
        g.setColor(Color.DARK_GRAY);
        g.drawRect(x * 20, y * 20, 20, 20);
    }

    private String keyToDirection(int keyCode) {
        switch (keyCode) {
            case KeyEvent.VK_UP:
                return "UP";
            case KeyEvent.VK_DOWN:
                return "DOWN";
            case KeyEvent.VK_LEFT:
                return "LEFT";
            case KeyEvent.VK_RIGHT:
                return "RIGHT";
            default:
                return "";
        }
    }

    private enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    private void mainMenu() {
        String[] options = {"Play", "Headless Test"};
        int choice = JOptionPane.showOptionDialog(null,
                "Choose an option",
                "Snake Game",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                options,
                options[0]);
        if (choice == 0) {
            startGame();
        } else if (choice == 1) {
            headlessMode = true;
            if (selfTest()) {
                JOptionPane.showMessageDialog(null, "Self-test passed!");
            } else {
                JOptionPane.showMessageDialog(null, "Self-test failed!");
            }
        }
    }
}