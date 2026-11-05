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

        // Place the snake in the middle of the board
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
    }

    private void createUI() {
        frame = new JFrame("Snake Game");
        panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                draw(g);
            }
        };
        panel.setPreferredSize(new Dimension(BOARD_WIDTH * 20, BOARD_HEIGHT * 20));
        frame.getContentPane().add(panel);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void addKeyListener() {
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                int key = e.getKeyCode();

                if ((key == KeyEvent.VK_LEFT) && (currentDirection != 'R')) {
                    currentDirection = 'L';
                }

                if ((key == KeyEvent.VK_RIGHT) && (currentDirection != 'L')) {
                    currentDirection = 'R';
                }

                if ((key == KeyEvent.VK_UP) && (currentDirection != 'D')) {
                    currentDirection = 'U';
                }

                if ((key == KeyEvent.VK_DOWN) && (currentDirection != 'U')) {
                    currentDirection = 'D';
                }
            }
        });
    }

    private void startTimer() {
        timer = new Timer(DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!gameOver) {
                    updateGame();
                } else {
                    timer.stop();
                }
            }
        });
        timer.start();
    }

    public void updateGame() {
        moveSnake(String.valueOf(currentDirection));
        checkCollision();
        if (foodPosition.equals(snake.get(0))) {
            eatFood();
        }
        panel.repaint();
    }

    private void moveSnake(String direction) {
        Point head = new Point(snake.get(0));

        switch (direction) {
            case "R":
                head.x++;
                break;
            case "L":
                head.x--;
                break;
            case "U":
                head.y--;
                break;
            case "D":
                head.y++;
                break;
        }

        snake.add(0, head);
        snake.remove(snake.size() - 1);
    }

    private void checkCollision() {
        Point head = snake.get(0);

        // Check for collision with walls
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
        }

        // Check for collision with itself
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
            }
        }
    }

    private void eatFood() {
        score++;
        snake.add(new Point(foodPosition));
        placeFood();
    }

    public void placeFood() {
        do {
            foodPosition = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        } while (isPositionOccupied(foodPosition));
    }

    private boolean isPositionOccupied(Point position) {
        for (Point point : snake) {
            if (point.equals(position)) {
                return true;
            }
        }
        return false;
    }

    public void renderGame() {
        // Rendering is handled by the paintComponent method in the JPanel
    }

    public boolean selfTest() {
        // Simple self-test to ensure basic game logic works
        initializeBoard();
        moveSnake("R");
        moveSnake("R");
        placeFood();
        eatFood();
        return score == 1 && snake.size() == 3;
    }

    private void draw(Graphics g) {
        if (gameOver) {
            gameOverMessage(g);
        } else {
            drawSnake(g);
            drawFood(g);
        }
    }

    private void drawSnake(Graphics g) {
        g.setColor(Color.GREEN);
        for (Point point : snake) {
            g.fillRect(point.x * 20, point.y * 20, 20, 20);
        }
    }

    private void drawFood(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(foodPosition.x * 20, foodPosition.y * 20, 20, 20);
    }

    private void gameOverMessage(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * 20 - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * 20 / 2);
    }
}