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
    private static final int DELAY = 140;
    private static final int FOOD_SYMBOL = 1;
    private static final int SNAKE_SYMBOL = 2;

    private final int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private final List<Point> snake = new ArrayList<>();
    private Point foodPosition;
    private int score;
    private boolean gameOver;
    private char currentDirection = 'R'; // R, L, U, D for right, left, up, down

    private final Random random = new Random();
    private Timer timer;
    private JFrame frame;
    private JPanel panel;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            SnakeGame game = new SnakeGame();
            game.startGame();
        });
    }

    public void startGame() {
        initializeBoard();
        placeFood();
        createUI();
        addKeyListener();
        startTimer();
        selfTest(); // Ensure the game logic is correct
    }

    private void initializeBoard() {
        snake.clear();
        score = 0;
        gameOver = false;
        currentDirection = 'R';

        // Place the snake at the center of the board
        int startX = BOARD_WIDTH / 2;
        int startY = BOARD_HEIGHT / 2;
        for (int i = 0; i < 3; i++) {
            snake.add(new Point(startX - i, startY));
        }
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
        frame.add(panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void addKeyListener() {
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_LEFT:
                        if (currentDirection != 'R') currentDirection = 'L';
                        break;
                    case KeyEvent.VK_RIGHT:
                        if (currentDirection != 'L') currentDirection = 'R';
                        break;
                    case KeyEvent.VK_UP:
                        if (currentDirection != 'D') currentDirection = 'U';
                        break;
                    case KeyEvent.VK_DOWN:
                        if (currentDirection != 'U') currentDirection = 'D';
                        break;
                }
            }
        });
    }

    private void startTimer() {
        timer = new Timer(DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                panel.repaint();
            }
        });
        timer.start();
    }

    public void updateGame() {
        if (!gameOver) {
            moveSnake(currentDirection);
            checkCollision();
        } else {
            timer.stop();
        }
    }

    private void moveSnake(char direction) {
        Point head = new Point(snake.get(0));
        switch (direction) {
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

        snake.add(0, head);

        if (head.equals(foodPosition)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    private void checkCollision() {
        Point head = snake.get(0);

        // Check for collision with walls
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
            return;
        }

        // Check for collision with itself
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
                return;
            }
        }
    }

    private void placeFood() {
        do {
            foodPosition = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        } while (snake.contains(foodPosition));

        gameBoard[foodPosition.y][foodPosition.x] = FOOD_SYMBOL;
    }

    public void renderGame(Graphics g) {
        if (!gameOver) {
            // Draw food
            g.setColor(Color.RED);
            g.fillRect(foodPosition.x * 20, foodPosition.y * 20, 20, 20);

            // Draw snake
            g.setColor(Color.GREEN);
            for (Point point : snake) {
                g.fillRect(point.x * 20, point.y * 20, 20, 20);
            }

            // Draw score
            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 14));
            g.drawString("Score: " + score, 10, 20);
        } else {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("Game Over", (BOARD_WIDTH * 20 - 200) / 2, (BOARD_HEIGHT * 20) / 2);
        }
    }

    public boolean selfTest() {
        // Basic self-test to ensure the game logic is correct
        initializeBoard();
        moveSnake('R');
        if (snake.get(0).x != 1 || snake.get(0).y != BOARD_HEIGHT / 2) return false;

        moveSnake('D');
        if (snake.get(0).x != 1 || snake.get(0).y != BOARD_HEIGHT / 2 + 1) return false;

        moveSnake('L');
        if (snake.get(0).x != 0 || snake.get(0).y != BOARD_HEIGHT / 2 + 1) return false;

        moveSnake('U');
        if (snake.get(0).x != 0 || snake.get(0).y != BOARD_HEIGHT / 2) return false;

        // Test collision with wall
        for (int i = 0; i < BOARD_WIDTH; i++) {
            moveSnake('R');
        }
        if (!gameOver) return false;

        initializeBoard();
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2 - 1));
        moveSnake('U');
        if (!gameOver) return false;

        System.out.println("Self-test passed.");
        return true;
    }
}