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
    private static final int CELL_SIZE = 20;
    private static final int INITIAL_SNAKE_LENGTH = 3;
    private static final int DELAY = 150;

    private int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private int score;
    private boolean gameOver;
    private List<Point> snake = new ArrayList<>();
    private Point food;
    private Direction direction;
    private Timer timer;
    private Random random;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SnakeGame game = new SnakeGame();
            game.startGame();
        });
    }

    public void startGame() {
        initializeGame();
        createAndShowGUI();
        selfTest();
    }

    private void initializeGame() {
        score = 0;
        gameOver = false;
        snake.clear();
        direction = Direction.RIGHT;
        random = new Random();

        // Initialize snake position
        for (int i = 0; i < INITIAL_SNAKE_LENGTH; i++) {
            snake.add(new Point(BOARD_WIDTH / 2 - i, BOARD_HEIGHT / 2));
        }
        placeFood();
    }

    private void createAndShowGUI() {
        JFrame frame = new JFrame("Snake Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.addKeyListener(new TAdapter());
        frame.getContentPane().add(new BoardPanel());
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        timer = new Timer(DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                if (gameOver) {
                    timer.stop();
                }
            }
        });
        timer.start();
    }

    public void updateGame() {
        if (!gameOver) {
            moveSnake();
            checkCollision();
            if (snake.get(0).equals(food)) {
                eatFood();
            }
        }
    }

    private void moveSnake() {
        Point head = snake.get(0);
        Point nextHead = new Point(head.x, head.y);

        switch (direction) {
            case UP:
                nextHead.y--;
                break;
            case DOWN:
                nextHead.y++;
                break;
            case LEFT:
                nextHead.x--;
                break;
            case RIGHT:
                nextHead.x++;
                break;
        }

        snake.add(0, nextHead);
        snake.remove(snake.size() - 1);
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

    private void eatFood() {
        score++;
        placeFood();
        snake.add(new Point(snake.get(snake.size() - 1))); // Increase snake length
    }

    private void placeFood() {
        do {
            food = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        } while (snake.contains(food));
    }

    public void renderGame(Graphics g) {
        if (!gameOver) {
            drawFood(g);
            drawSnake(g);
        } else {
            drawGameOver(g);
        }
    }

    private void drawFood(Graphics g) {
        g.setColor(Color.RED);
        g.fillRect(food.x * CELL_SIZE, food.y * CELL_SIZE, CELL_SIZE, CELL_SIZE);
    }

    private void drawSnake(Graphics g) {
        g.setColor(Color.GREEN);
        for (Point segment : snake) {
            g.fillRect(segment.x * CELL_SIZE, segment.y * CELL_SIZE, CELL_SIZE, CELL_SIZE);
        }
    }

    private void drawGameOver(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * CELL_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * CELL_SIZE / 2);
    }

    public void moveSnake(String directionStr) {
        switch (directionStr.toLowerCase()) {
            case "up":
                if (direction != Direction.DOWN) direction = Direction.UP;
                break;
            case "down":
                if (direction != Direction.UP) direction = Direction.DOWN;
                break;
            case "left":
                if (direction != Direction.RIGHT) direction = Direction.LEFT;
                break;
            case "right":
                if (direction != Direction.LEFT) direction = Direction.RIGHT;
                break;
        }
    }

    public boolean selfTest() {
        // Simple test to ensure basic game mechanics work
        initializeGame();
        moveSnake(Direction.RIGHT.toString());
        moveSnake(Direction.RIGHT.toString());
        moveSnake(Direction.DOWN.toString());
        moveSnake(Direction.DOWN.toString());

        // Place food at a known location
        food = new Point(2, 2);
        updateGame(); // Snake should eat the food
        if (score != 1) {
            System.out.println("Self-test failed: Score did not increase after eating food.");
            return false;
        }

        // Move snake into itself
        moveSnake(Direction.LEFT.toString());
        moveSnake(Direction.LEFT.toString());
        moveSnake(Direction.UP.toString());
        moveSnake(Direction.UP.toString());
        updateGame(); // Snake should collide with itself
        if (!gameOver) {
            System.out.println("Self-test failed: Snake did not collide with itself.");
            return false;
        }

        System.out.println("Self-test passed.");
        return true;
    }

    private enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    private class BoardPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            renderGame(g);
        }

        @Override
        public Dimension getPreferredSize() {
            return new Dimension(BOARD_WIDTH * CELL_SIZE, BOARD_HEIGHT * CELL_SIZE);
        }
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (direction != Direction.RIGHT)) {
                direction = Direction.LEFT;
            }

            if ((key == KeyEvent.VK_RIGHT) && (direction != Direction.LEFT)) {
                direction = Direction.RIGHT;
            }

            if ((key == KeyEvent.VK_UP) && (direction != Direction.DOWN)) {
                direction = Direction.UP;
            }

            if ((key == KeyEvent.VK_DOWN) && (direction != Direction.UP)) {
                direction = Direction.DOWN;
            }
        }
    }
}