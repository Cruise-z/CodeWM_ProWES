import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SnakeGame extends JPanel implements ActionListener {
    private static final int WIDTH = 300;
    private static final int HEIGHT = 300;
    private static final int UNIT_SIZE = 10;
    private static final int GAME_UNITS = (WIDTH * HEIGHT) / (UNIT_SIZE * UNIT_SIZE);
    private static final int DELAY = 150;

    private final int[][] gameBoard = new int[HEIGHT / UNIT_SIZE][WIDTH / UNIT_SIZE];
    private int score;
    private boolean gameOver;
    private final Timer timer;
    private final Random random;
    private final List<Point> snake;
    private Point food;
    private char direction;

    public SnakeGame() {
        this.score = 0;
        this.gameOver = false;
        this.random = new Random();
        this.snake = new ArrayList<>();
        this.initGame();
        this.timer = new Timer(DELAY, this);
        this.timer.start();

        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new TAdapter());
    }

    private void initGame() {
        snake.clear();
        snake.add(new Point(WIDTH / 2 / UNIT_SIZE, HEIGHT / 2 / UNIT_SIZE));
        placeFood();
        direction = 'R';
        gameOver = false;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    private void draw(Graphics g) {
        if (!gameOver) {
            // Draw food
            g.setColor(Color.RED);
            g.fillRect(food.x * UNIT_SIZE, food.y * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);

            // Draw snake
            for (Point point : snake) {
                g.setColor(Color.GREEN);
                g.fillRect(point.x * UNIT_SIZE, point.y * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);
            }

            // Draw score
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (WIDTH - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        } else {
            gameOver(g);
        }
    }

    private void placeFood() {
        int x = random.nextInt((WIDTH / UNIT_SIZE));
        int y = random.nextInt((HEIGHT / UNIT_SIZE));
        food = new Point(x, y);
        // Ensure food does not spawn on the snake
        while (snake.contains(food)) {
            x = random.nextInt((WIDTH / UNIT_SIZE));
            y = random.nextInt((HEIGHT / UNIT_SIZE));
            food = new Point(x, y);
        }
    }

    private void moveSnake(String direction) {
        Point head = snake.get(0);
        Point newHead = switch (direction) {
            case "U" -> new Point(head.x, head.y - 1);
            case "D" -> new Point(head.x, head.y + 1);
            case "L" -> new Point(head.x - 1, head.y);
            case "R" -> new Point(head.x + 1, head.y);
            default -> throw new IllegalArgumentException("Invalid direction");
        };

        // Check boundaries
        if (newHead.x < 0 || newHead.y < 0 || newHead.x >= WIDTH / UNIT_SIZE || newHead.y >= HEIGHT / UNIT_SIZE) {
            gameOver = true;
            return;
        }

        // Check collision with self
        if (snake.contains(newHead)) {
            gameOver = true;
            return;
        }

        snake.add(0, newHead);

        // Check if snake eats food
        if (newHead.equals(food)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    private void checkCollision() {
        Point head = snake.get(0);
        // Check boundaries
        if (head.x < 0 || head.y < 0 || head.x >= WIDTH / UNIT_SIZE || head.y >= HEIGHT / UNIT_SIZE) {
            gameOver = true;
        }

        // Check collision with self
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
            }
        }
    }

    private void gameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Game Over", (WIDTH - metrics.stringWidth("Game Over")) / 2, HEIGHT / 2);
    }

    private void startGame() {
        initGame();
        timer.start();
    }

    private void updateGame() {
        moveSnake(String.valueOf(direction));
        checkCollision();
    }

    private void renderGame() {
        repaint();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
            renderGame();
        }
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
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame game = new SnakeGame();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        game.startGame();

        // Run self-test
        if (!game.selfTest()) {
            System.err.println("Self-test failed.");
        } else {
            System.out.println("Self-test passed.");
        }
    }

    public boolean selfTest() {
        // Simple self-test: Check if snake can eat food and grow
        initGame();
        snake.clear();
        snake.add(new Point(5, 5));
        food = new Point(6, 5);
        moveSnake("R");
        if (snake.size() != 2 || !snake.contains(food)) {
            return false;
        }

        // Check if snake can move and change direction
        moveSnake("U");
        if (snake.get(0).y != 4) {
            return false;
        }

        // Check collision with self
        snake.add(new Point(5, 4));
        moveSnake("R");
        if (!gameOver) {
            return false;
        }

        // Check collision with wall
        initGame();
        snake.clear();
        snake.add(new Point(-1, 5));
        moveSnake("L");
        if (!gameOver) {
            return false;
        }

        return true;
    }
}