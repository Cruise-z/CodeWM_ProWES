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
    private static final int BOARD_WIDTH = 30;
    private static final int BOARD_HEIGHT = 30;
    private static final int SCALE = 20;
    private static final int INITIAL_SNAKE_LENGTH = 3;
    private static final int DELAY = 150;

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private int score;
    private boolean gameOver;
    private char direction;
    private Timer timer;
    private Random random;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame();
            frame.add(game);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            game.startGame();
        });
    }

    public SnakeGame() {
        initializeGame();
        addKeyListener(new TAdapter());
        setFocusable(true);
        setPreferredSize(new Dimension(BOARD_WIDTH * SCALE, BOARD_HEIGHT * SCALE));
        setBackground(Color.BLACK);
    }

    private void initializeGame() {
        score = 0;
        gameOver = false;
        direction = 'R';
        snake.clear();
        random = new Random();

        // Initialize snake position
        for (int i = 0; i < INITIAL_SNAKE_LENGTH; i++) {
            snake.add(new Point(BOARD_WIDTH / 2 - i, BOARD_HEIGHT / 2));
        }

        // Place initial food
        placeFood();

        // Start the game timer
        timer = new Timer(DELAY, this);
        timer.start();
    }

    public void startGame() {
        initializeGame();
    }

    public void updateGame() {
        if (!gameOver) {
            moveSnake(direction);
            checkCollision();
        }
    }

    public void renderGame(Graphics g) {
        if (!gameOver) {
            // Draw food
            g.setColor(Color.RED);
            g.fillRect(food.x * SCALE, food.y * SCALE, SCALE, SCALE);

            // Draw snake
            for (Point point : snake) {
                g.setColor(Color.GREEN);
                g.fillRect(point.x * SCALE, point.y * SCALE, SCALE, SCALE);
            }

            // Draw score
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("Score: " + score, 10, 20);
        } else {
            // Game over screen
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("Game Over", (BOARD_WIDTH * SCALE) / 2 - 100, (BOARD_HEIGHT * SCALE) / 2);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("Press Space to Restart", (BOARD_WIDTH * SCALE) / 2 - 150, (BOARD_HEIGHT * SCALE) / 2 + 40);
        }
    }

    public void checkCollision() {
        // Check collision with walls
        Point head = snake.get(0);
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
        }

        // Check collision with self
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
            }
        }

        // Check collision with food
        if (head.equals(food)) {
            score++;
            placeFood();
            snake.add(new Point(-1, -1)); // Add a new segment to the snake
        }
    }

    public void moveSnake(char direction) {
        Point head = new Point(snake.get(0));

        switch (direction) {
            case 'U':
                head.y--;
                break;
            case 'D':
                head.y++;
                break;
            case 'L':
                head.x--;
                break;
            case 'R':
                head.x++;
                break;
        }

        snake.add(0, head);
        snake.remove(snake.size() - 1);
    }

    public void placeFood() {
        int x, y;
        do {
            x = random.nextInt(BOARD_WIDTH);
            y = random.nextInt(BOARD_HEIGHT);
        } while (isSnakeOnPosition(x, y));

        food = new Point(x, y);
    }

    private boolean isSnakeOnPosition(int x, int y) {
        for (Point point : snake) {
            if (point.x == x && point.y == y) {
                return true;
            }
        }
        return false;
    }

    public boolean selfTest() {
        // Simple test to ensure basic functionality
        initializeGame();
        moveSnake('R');
        moveSnake('R');
        moveSnake('R');

        // Check snake length after moves
        if (snake.size() != INITIAL_SNAKE_LENGTH + 2) {
            return false;
        }

        // Check collision detection
        moveSnake('L');
        if (!gameOver) {
            return false;
        }

        return true;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (direction != 'R')) {
                direction = 'L';
            }

            if ((key == KeyEvent.VK_RIGHT) && (direction != 'L')) {
                direction = 'R';
            }

            if ((key == KeyEvent.VK_UP) && (direction != 'D')) {
                direction = 'U';
            }

            if ((key == KeyEvent.VK_DOWN) && (direction != 'U')) {
                direction = 'D';
            }

            if (key == KeyEvent.VK_SPACE && gameOver) {
                startGame();
            }
        }
    }
}