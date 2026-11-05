import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SnakeGame implements ActionListener, KeyListener {
    private static final int WIDTH = 400;
    private static final int HEIGHT = 400;
    private static final int UNIT_SIZE = 20;
    private static final int GAME_UNITS = (WIDTH * HEIGHT) / (UNIT_SIZE * UNIT_SIZE);
    private static final int DELAY = 150;
    private final int[][] gameBoard = new int[HEIGHT / UNIT_SIZE][WIDTH / UNIT_SIZE];
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private int score;
    private boolean gameOver;
    private char direction = 'R';
    private final Timer timer;
    private final Random random;
    private final JFrame frame;
    private final JPanel panel;

    public SnakeGame() {
        frame = new JFrame("Snake Game");
        panel = new JPanel();
        random = new Random();
        timer = new Timer(DELAY, this);
        initializeGame();
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            SnakeGame game = new SnakeGame();
            game.frame.setVisible(true);
        });
    }

    public void startGame() {
        snake.clear();
        score = 0;
        gameOver = false;
        direction = 'R';
        snake.add(new Point(WIDTH / 2, HEIGHT / 2));
        placeFood();
        timer.start();
    }

    public void updateGame() {
        moveSnake(direction);
        checkCollision();
        if (snake.get(0).equals(food)) {
            score += 10;
            placeFood();
        }
    }

    public void renderGame() {
        Graphics g = panel.getGraphics();
        drawBackground(g);
        drawFood(g);
        drawSnake(g);
        if (gameOver) {
            drawGameOverMessage(g);
        }
    }

    public void checkCollision() {
        // Check collision with wall
        Point head = snake.get(0);
        if (head.x < 0 || head.x >= WIDTH || head.y < 0 || head.y >= HEIGHT) {
            gameOver = true;
        }
        // Check collision with self
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
            }
        }
        // Stop the game if collision occurs
        if (gameOver) {
            timer.stop();
        }
    }

    public void moveSnake(String direction) {
        switch (direction) {
            case "U":
                moveUp();
                break;
            case "D":
                moveDown();
                break;
            case "L":
                moveLeft();
                break;
            case "R":
                moveRight();
                break;
            default:
                throw new IllegalArgumentException("Invalid direction");
        }
    }

    public void placeFood() {
        int x = random.nextInt((int) (WIDTH / UNIT_SIZE)) * UNIT_SIZE;
        int y = random.nextInt((int) (HEIGHT / UNIT_SIZE)) * UNIT_SIZE;
        food = new Point(x, y);
    }

    public boolean selfTest() {
        // Simple self-test to ensure basic functionalities
        startGame();
        moveSnake("R");
        checkCollision();
        return !gameOver && score == 0;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
        }
        renderGame();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        switch (key) {
            case KeyEvent.VK_LEFT:
                if (direction != 'R') direction = 'L';
                break;
            case KeyEvent.VK_RIGHT:
                if (direction != 'L') direction = 'R';
                break;
            case KeyEvent.VK_UP:
                if (direction != 'D') direction = 'U';
                break;
            case KeyEvent.VK_DOWN:
                if (direction != 'U') direction = 'D';
                break;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Not used but necessary to implement KeyListener
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used but necessary to implement KeyListener
    }

    private void initializeGame() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(WIDTH, HEIGHT);
        frame.setLayout(new BorderLayout());
        frame.addKeyListener(this);
        frame.setFocusable(true);

        panel.setPreferredSize(new Dimension(WIDTH, HEIGHT));
        panel.setBackground(Color.BLACK);
        frame.add(panel, BorderLayout.CENTER);
    }

    private void drawBackground(Graphics g) {
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, WIDTH, HEIGHT);
    }

    private void drawFood(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(food.x, food.y, UNIT_SIZE, UNIT_SIZE);
    }

    private void drawSnake(Graphics g) {
        for (Point point : snake) {
            g.setColor(Color.GREEN);
            g.fillRect(point.x, point.y, UNIT_SIZE, UNIT_SIZE);
        }
    }

    private void drawGameOverMessage(Graphics g) {
        String msg = "Game Over";
        Font smallFont = new Font("Helvetica", Font.BOLD, 24);
        FontMetrics metrics = getFontMetrics(smallFont);
        g.setColor(Color.WHITE);
        g.setFont(smallFont);
        g.drawString(msg, (WIDTH - metrics.stringWidth(msg)) / 2, HEIGHT / 2);
    }

    private void moveUp() {
        Point head = new Point(snake.get(0).x, snake.get(0).y - UNIT_SIZE);
        snake.add(0, head);
        snake.remove(snake.size() - 1);
    }

    private void moveDown() {
        Point head = new Point(snake.get(0).x, snake.get(0).y + UNIT_SIZE);
        snake.add(0, head);
        snake.remove(snake.size() - 1);
    }

    private void moveLeft() {
        Point head = new Point(snake.get(0).x - UNIT_SIZE, snake.get(0).y);
        snake.add(0, head);
        snake.remove(snake.size() - 1);
    }

    private void moveRight() {
        Point head = new Point(snake.get(0).x + UNIT_SIZE, snake.get(0).y);
        snake.add(0, head);
        snake.remove(snake.size() - 1);
    }
}