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
    private static final int DELAY = 150;
    private static final int FOOD_SYMBOL = 1;
    private static final int SNAKE_SYMBOL = 2;

    private final int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private final List<Point> snake = new ArrayList<>();
    private Point foodPosition;
    private int score;
    private boolean gameOver;
    private char currentDirection = 'R'; // R, L, U, D for right, left, up, down

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame();
            frame.add(game.createGamePanel());
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            game.startGame();
        });
    }

    public void startGame() {
        initializeGame();
        Timer timer = new Timer(DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!gameOver) {
                    updateGame();
                    renderGame();
                    checkCollision();
                } else {
                    ((Timer) e.getSource()).stop();
                }
            }
        });
        timer.start();
    }

    private void initializeGame() {
        snake.clear();
        score = 0;
        gameOver = false;
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        placeFood();
    }

    public void updateGame() {
        Point head = new Point(snake.get(0));
        switch (currentDirection) {
            case 'R':
                head.x++;
                break;
            case 'L':
                head.x--;
                break;
            case 'U':
                head.y--;
                break;
            case 'D':
                head.y++;
                break;
        }

        if (head.equals(foodPosition)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }

        snake.add(0, head);
    }

    public void renderGame() {
        for (int y = 0; y < BOARD_HEIGHT; y++) {
            for (int x = 0; x < BOARD_WIDTH; x++) {
                gameBoard[y][x] = 0;
            }
        }

        for (Point point : snake) {
            gameBoard[point.y][point.x] = SNAKE_SYMBOL;
        }
        gameBoard[foodPosition.y][foodPosition.x] = FOOD_SYMBOL;
    }

    public void checkCollision() {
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

    public void moveSnake(String direction) {
        switch (direction) {
            case "RIGHT":
                if (currentDirection != 'L') currentDirection = 'R';
                break;
            case "LEFT":
                if (currentDirection != 'R') currentDirection = 'L';
                break;
            case "UP":
                if (currentDirection != 'D') currentDirection = 'U';
                break;
            case "DOWN":
                if (currentDirection != 'U') currentDirection = 'D';
                break;
        }
    }

    public void placeFood() {
        Random random = new Random();
        do {
            foodPosition = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        } while (snake.contains(foodPosition));
    }

    public boolean selfTest() {
        initializeGame();
        moveSnake("RIGHT");
        updateGame();
        if (snake.get(0).x != 1 || snake.size() != 1) return false;

        moveSnake("DOWN");
        updateGame();
        if (snake.get(0).y != 1 || snake.size() != 1) return false;

        placeFood();
        foodPosition = new Point(1, 1);
        updateGame();
        if (snake.size() != 2 || score != 1) return false;

        moveSnake("UP");
        updateGame();
        if (!gameOver) return false;

        return true;
    }

    private JPanel createGamePanel() {
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawBoard(g);
            }
        };
        panel.setPreferredSize(new Dimension(BOARD_WIDTH * 20, BOARD_HEIGHT * 20));
        panel.setFocusable(true);
        panel.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_RIGHT:
                        moveSnake("RIGHT");
                        break;
                    case KeyEvent.VK_LEFT:
                        moveSnake("LEFT");
                        break;
                    case KeyEvent.VK_UP:
                        moveSnake("UP");
                        break;
                    case KeyEvent.VK_DOWN:
                        moveSnake("DOWN");
                        break;
                }
            }
        });
        return panel;
    }

    private void drawBoard(Graphics g) {
        for (int y = 0; y < BOARD_HEIGHT; y++) {
            for (int x = 0; x < BOARD_WIDTH; x++) {
                switch (gameBoard[y][x]) {
                    case SNAKE_SYMBOL:
                        g.setColor(Color.GREEN);
                        break;
                    case FOOD_SYMBOL:
                        g.setColor(Color.RED);
                        break;
                    default:
                        g.setColor(Color.BLACK);
                        break;
                }
                g.fillRect(x * 20, y * 20, 20, 20);
                g.setColor(Color.DARK_GRAY);
                g.drawRect(x * 20, y * 20, 20, 20);
            }
        }
        g.setColor(Color.WHITE);
        g.drawString("Score: " + score, 10, 20);
    }
}