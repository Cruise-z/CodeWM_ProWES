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
    private static final int INITIAL_SNAKE_LENGTH = 3;

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private final List<Point> snake = new ArrayList<>();
    private final List<Point> foodList = new ArrayList<>();
    private final Random random = new Random();

    private int score;
    private boolean gameOver;
    private char direction;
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
        initializeSnake();
        placeFood();
        gameOver = false;
        score = 0;
        direction = 'R';

        frame = new JFrame("Snake Game");
        panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                renderGame(g);
            }
        };
        panel.setPreferredSize(new Dimension(BOARD_WIDTH * 20, BOARD_HEIGHT * 20));
        panel.setBackground(Color.BLACK);

        frame.add(panel);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                changeDirection(e.getKeyCode());
            }
        });

        timer = new Timer(DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
            }
        });
        timer.start();
    }

    private void initializeSnake() {
        snake.clear();
        for (int i = 0; i < INITIAL_SNAKE_LENGTH; i++) {
            snake.add(new Point(INITIAL_SNAKE_LENGTH - i - 1, 0));
        }
    }

    private void updateGame() {
        if (!gameOver) {
            moveSnake(String.valueOf(direction));
            checkCollision();
            if (foodList.isEmpty()) {
                placeFood();
            }
            panel.repaint();
        } else {
            timer.stop();
        }
    }

    private void renderGame(Graphics g) {
        g.setColor(Color.GREEN);
        for (Point point : snake) {
            g.fillRect(point.x * 20, point.y * 20, 20, 20);
        }

        g.setColor(Color.RED);
        for (Point food : foodList) {
            g.fillOval(food.x * 20, food.y * 20, 20, 20);
        }

        g.setColor(Color.WHITE);
        g.drawString("Score: " + score, 10, 20);

        if (gameOver) {
            g.setColor(Color.RED);
            g.setFont(new Font("Ink Free", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Game Over", (BOARD_WIDTH * 20 - metrics.stringWidth("Game Over")) / 2, BOARD_HEIGHT * 20 / 2);
        }
    }

    private void checkCollision() {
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

        // Check for food collision
        for (Point food : foodList) {
            if (head.equals(food)) {
                score++;
                snake.add(new Point(-1, -1)); // Add a segment to the snake
                foodList.remove(food);
                break;
            }
        }
    }

    private void moveSnake(String direction) {
        Point head = new Point(snake.get(0));

        switch (direction) {
            case "U":
                head.y--;
                break;
            case "D":
                head.y++;
                break;
            case "L":
                head.x--;
                break;
            case "R":
                head.x++;
                break;
        }

        snake.add(0, head);
        snake.remove(snake.size() - 1);
    }

    private void placeFood() {
        foodList.clear();
        for (int i = 0; i < FOOD_QUANTITY; i++) {
            Point food;
            do {
                food = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
            } while (snake.contains(food));
            foodList.add(food);
        }
    }

    private void changeDirection(int keyCode) {
        switch (keyCode) {
            case KeyEvent.VK_UP:
                if (direction != 'D') direction = 'U';
                break;
            case KeyEvent.VK_DOWN:
                if (direction != 'U') direction = 'D';
                break;
            case KeyEvent.VK_LEFT:
                if (direction != 'R') direction = 'L';
                break;
            case KeyEvent.VK_RIGHT:
                if (direction != 'L') direction = 'R';
                break;
        }
    }

    public boolean selfTest() {
        // Basic self-test to ensure the game logic is correct
        initializeSnake();
        placeFood();
        moveSnake("R");
        checkCollision();
        return !gameOver && score == 0 && snake.size() == INITIAL_SNAKE_LENGTH + 1;
    }
}