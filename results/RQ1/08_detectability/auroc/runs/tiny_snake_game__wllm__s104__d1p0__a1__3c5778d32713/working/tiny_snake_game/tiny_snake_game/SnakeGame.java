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
    private static final int FOOD_INITIAL_X = 15;
    private static final int FOOD_INITIAL_Y = 15;
    private static final int SNAKE_INITIAL_SIZE = 3;

    private int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private int score = 0;
    private boolean gameOver = false;
    private List<Point> snake = new ArrayList<>();
    private Point food;
    private char currentDirection = 'R';

    private final Random random = new Random();
    private final Timer timer;
    private final JFrame frame = new JFrame("Snake Game");
    private final JPanel panel = new JPanel();

    public SnakeGame() {
        initGame();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SnakeGame game = new SnakeGame();
            game.startGame();
        });
    }

    public void startGame() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(BOARD_WIDTH * 20, BOARD_HEIGHT * 20);
        frame.addKeyListener(new TAdapter());
        frame.setFocusable(true);

        panel.setPreferredSize(new Dimension(BOARD_WIDTH * 20, BOARD_HEIGHT * 20));
        panel.setBackground(Color.BLACK);
        frame.add(panel);

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(!gameOver);

        timer = new Timer(DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                if (checkCollision()) {
                    gameOver = true;
                    timer.stop();
                }
                renderGame();
            }
        });
        timer.start();

        // Run self-test in headless mode
        if (GraphicsEnvironment.isHeadless()) {
            selfTest();
        }
    }

    public void updateGame() {
        moveSnake(String.valueOf(currentDirection));
        checkFoodCollision();
    }

    public void renderGame() {
        Graphics g = panel.getGraphics();
        draw(g);
        Toolkit.getDefaultToolkit().sync();
        g.dispose();
    }

    public boolean checkCollision() {
        Point head = snake.get(0);
        // Check boundaries
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            return true;
        }
        // Check snake collision with itself
        for (int i = 1; i < snake.size(); i++) {
            if (snake.get(i).equals(head)) {
                return true;
            }
        }
        return false;
    }

    public void moveSnake(String direction) {
        Point head = snake.get(0);
        Point newHead = new Point(head);

        switch (direction.toUpperCase()) {
            case "U":
                newHead.y--;
                break;
            case "D":
                newHead.y++;
                break;
            case "L":
                newHead.x--;
                break;
            case "R":
                newHead.x++;
                break;
        }

        snake.add(0, newHead);
        if (!snake.get(snake.size() - 1).equals(food)) {
            snake.remove(snake.size() - 1);
        } else {
            score++;
        }
    }

    public void placeFood() {
        food = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        while (snake.contains(food)) {
            food = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        }
    }

    public boolean selfTest() {
        // Simple self-test for moveSnake and checkCollision
        snake.clear();
        snake.add(new Point(5, 5));
        snake.add(new Point(6, 5));
        snake.add(new Point(7, 5));

        moveSnake("R"); // Move right
        if (snake.get(0).x != 8 || snake.size() != SNAKE_INITIAL_SIZE) {
            return false;
        }

        moveSnake("U"); // Move up
        if (snake.get(0).y != 4 || snake.size() != SNAKE_INITIAL_SIZE) {
            return false;
        }

        moveSnake("L"); // Move left
        if (snake.get(0).x != 7 || snake.size() != SNAKE_INITIAL_SIZE) {
            return false;
        }

        moveSnake("D"); // Move down
        if (snake.get(0).y != 5 || snake.size() != SNAKE_INITIAL_SIZE) {
            return false;
        }

        // Test collision with wall
        snake.clear();
        snake.add(new Point(-1, 5)); // Out of bounds
        if (!checkCollision()) {
            return false;
        }

        // Test collision with self
        snake.clear();
        snake.add(new Point(5, 5));
        snake.add(new Point(6, 5));
        snake.add(new Point(5, 5)); // Collides with itself
        if (!checkCollision()) {
            return false;
        }

        return true;
    }

    private void initGame() {
        snake.clear();
        for (int i = 0; i < SNAKE_INITIAL_SIZE; i++) {
            snake.add(new Point(SNAKE_INITIAL_SIZE - i - 1, 0));
        }
        placeFood();
        score = 0;
        gameOver = false;
    }

    private void checkFoodCollision() {
        if (snake.get(0).equals(food)) {
            placeFood();
            score++;
        }
    }

    private void draw(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.RED);
            g.fillOval(food.x * 20, food.y * 20, 20, 20);

            for (Point s : snake) {
                g.setColor(Color.GREEN);
                g.fillRect(s.x * 20, s.y * 20, 20, 20);
            }

            g.setColor(Color.WHITE);
            g.drawString("Score: " + score, 10, 10);
        } else {
            g.setColor(Color.RED);
            g.setFont(new Font("Helvetica", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Game Over", (BOARD_WIDTH * 20 - metrics.stringWidth("Game Over")) / 2, (BOARD_HEIGHT * 20) / 2);
        }
    }

    private class TAdapter extends KeyAdapter {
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
    }
}