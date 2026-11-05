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
        this.direction = 'R';
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.black);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        initGame();
        timer = new Timer(DELAY, this);
        timer.start();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame game = new SnakeGame();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Run self-test
        if (!game.selfTest()) {
            System.err.println("Self-test failed!");
        }
    }

    private void startGame() {
        snake.clear();
        snake.add(new Point(WIDTH / 2, HEIGHT / 2));
        placeFood();
        gameOver = false;
        score = 0;
        direction = 'R';
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
    }

    private void renderGame(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.red);
            g.fillOval(food.x, food.y, UNIT_SIZE, UNIT_SIZE);

            for (Point point : snake) {
                if (point == snake.get(0)) {
                    g.setColor(Color.green);
                } else {
                    g.setColor(new Color(45, 180, 0));
                }
                g.fillRect(point.x, point.y, UNIT_SIZE, UNIT_SIZE);
            }

            g.setColor(Color.white);
            g.setFont(new Font("Ink Free", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (WIDTH - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        } else {
            gameOver(g);
        }
    }

    private void updateGame() {
        moveSnake(direction);
        checkCollision();
    }

    private void checkCollision() {
        // Check for head collision with body
        for (int i = 1; i < snake.size(); i++) {
            if ((snake.get(i).x == snake.get(0).x) && (snake.get(i).y == snake.get(0).y)) {
                gameOver = true;
            }
        }

        // Check for head collision with left border
        if (snake.get(0).x < 0) {
            gameOver = true;
        }

        // Check for head collision with right border
        if (snake.get(0).x >= WIDTH) {
            gameOver = true;
        }

        // Check for head collision with top border
        if (snake.get(0).y < 0) {
            gameOver = true;
        }

        // Check for head collision with bottom border
        if (snake.get(0).y >= HEIGHT) {
            gameOver = true;
        }

        if (gameOver) {
            timer.stop();
        }
    }

    private void moveSnake(char direction) {
        Point head = snake.get(0);
        Point newHead = switch (direction) {
            case 'U' -> new Point(head.x, head.y - UNIT_SIZE);
            case 'D' -> new Point(head.x, head.y + UNIT_SIZE);
            case 'L' -> new Point(head.x - UNIT_SIZE, head.y);
            case 'R' -> new Point(head.x + UNIT_SIZE, head.y);
            default -> throw new IllegalArgumentException("Unknown direction");
        };

        snake.add(0, newHead);

        // Check if snake eats the food
        if (newHead.equals(food)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1); // Remove the tail
        }
    }

    private void placeFood() {
        int x = random.nextInt((int) (WIDTH / UNIT_SIZE)) * UNIT_SIZE;
        int y = random.nextInt((int) (HEIGHT / UNIT_SIZE)) * UNIT_SIZE;
        food = new Point(x, y);
    }

    private void gameOver(Graphics g) {
        g.setColor(Color.red);
        g.setFont(new Font("Ink Free", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Game Over", (WIDTH - metrics.stringWidth("Game Over")) / 2, HEIGHT / 2);

        g.setColor(Color.red);
        g.setFont(new Font("Ink Free", Font.BOLD, 40));
        metrics = getFontMetrics(g.getFont());
        g.drawString("Score: " + score, (WIDTH - metrics.stringWidth("Score: " + score)) / 2, HEIGHT / 2 + g.getFont().getSize());
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
        }
        repaint();
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_LEFT:
                    if (direction != 'R') {
                        direction = 'L';
                    }
                    break;
                case KeyEvent.VK_RIGHT:
                    if (direction != 'L') {
                        direction = 'R';
                    }
                    break;
                case KeyEvent.VK_UP:
                    if (direction != 'D') {
                        direction = 'U';
                    }
                    break;
                case KeyEvent.VK_DOWN:
                    if (direction != 'U') {
                        direction = 'D';
                    }
                    break;
            }
        }
    }

    private boolean selfTest() {
        // Initialize game state for testing
        startGame();

        // Move snake in a straight line
        for (int i = 0; i < 10; i++) {
            moveSnake(direction);
        }

        // Check if snake moved correctly
        Point expectedHead = new Point(WIDTH / 2 + 10 * UNIT_SIZE, HEIGHT / 2);
        if (!snake.get(0).equals(expectedHead)) {
            return false;
        }

        // Place food at a known location
        food = new Point(WIDTH / 2 + 11 * UNIT_SIZE, HEIGHT / 2);

        // Move snake to eat food
        moveSnake(direction);

        // Check if score increased and snake grew
        if (score != 1 || snake.size() != 2) {
            return false;
        }

        // Check collision detection
        snake.add(food);
        checkCollision();
        if (!gameOver) {
            return false;
        }

        return true;
    }
}