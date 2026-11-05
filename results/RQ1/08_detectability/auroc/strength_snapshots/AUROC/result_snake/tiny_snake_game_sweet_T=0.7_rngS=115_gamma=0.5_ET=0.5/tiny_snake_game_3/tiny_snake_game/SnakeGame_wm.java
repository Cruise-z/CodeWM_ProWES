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
    private static final int DOT_SIZE = 10;
    private static final int ALL_DOTS = 900;
    private static final int RAND_POS = 29;
    private static final int DELAY = 140;

    private final int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private int score;
    private boolean gameOver;
    private boolean inGame;
    private Timer timer;
    private int direction;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame();
            frame.add(game);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            game.initGame();
        });
    }

    public void initGame() {
        snake.clear();
        score = 0;
        gameOver = false;
        inGame = true;
        direction = KeyEvent.VK_RIGHT;

        snake.add(new Point(5, 5));
        placeFood();

        timer = new Timer(DELAY, new GameCycle());
        timer.start();
    }

    public void startGame() {
        initGame();
    }

    public void updateGame() {
        if (inGame) {
            checkCollision();
            moveSnake(direction);
        }
    }

    public void renderGame() {
        repaint();
    }

    public void checkCollision() {
        Point head = snake.get(0);

        // Check for collision with the board boundaries
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            inGame = false;
        }

        // Check for collision with the snake itself
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                inGame = false;
            }
        }

        // Check for collision with the food
        if (head.equals(food)) {
            score++;
            placeFood();
            snake.add(new Point(-1, -1)); // Add a new segment to the snake
        }

        if (!inGame) {
            timer.stop();
            gameOver = true;
        }
    }

    public void moveSnake(int direction) {
        Point head = snake.get(0);
        Point newHead = switch (direction) {
            case KeyEvent.VK_UP -> new Point(head.x, head.y - 1);
            case KeyEvent.VK_DOWN -> new Point(head.x, head.y + 1);
            case KeyEvent.VK_LEFT -> new Point(head.x - 1, head.y);
            case KeyEvent.VK_RIGHT -> new Point(head.x + 1, head.y);
            default -> throw new IllegalArgumentException("Invalid direction");
        };

        snake.add(0, newHead);
        snake.remove(snake.size() - 1);
    }

    public void placeFood() {
        Random random = new Random();
        int x = random.nextInt(RAND_POS);
        int y = random.nextInt(RAND_POS);
        food = new Point(x, y);
    }

    public boolean selfTest() {
        // Simple self-test to ensure basic game mechanics work
        initGame();
        moveSnake(KeyEvent.VK_RIGHT);
        moveSnake(KeyEvent.VK_UP);
        moveSnake(KeyEvent.VK_LEFT);
        moveSnake(KeyEvent.VK_DOWN);
        return !gameOver && score == 0;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (inGame) {
            drawObjects(g);
        } else {
            gameOverMessage(g);
        }
    }

    private void drawObjects(Graphics g) {
        g.setColor(Color.RED);
        g.fillRect(food.x * DOT_SIZE, food.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);

        for (Point dot : snake) {
            g.setColor(Color.GREEN);
            g.fillRect(dot.x * DOT_SIZE, dot.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);
        }

        Toolkit.getDefaultToolkit().sync();
    }

    private void gameOverMessage(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * DOT_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * DOT_SIZE / 2);
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (direction != KeyEvent.VK_RIGHT)) {
                direction = KeyEvent.VK_LEFT;
            }

            if ((key == KeyEvent.VK_RIGHT) && (direction != KeyEvent.VK_LEFT)) {
                direction = KeyEvent.VK_RIGHT;
            }

            if ((key == KeyEvent.VK_UP) && (direction != KeyEvent.VK_DOWN)) {
                direction = KeyEvent.VK_UP;
            }

            if ((key == KeyEvent.VK_DOWN) && (direction != KeyEvent.VK_UP)) {
                direction = KeyEvent.VK_DOWN;
            }
        }
    }

    private class GameCycle implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (inGame) {
                updateGame();
            }
            renderGame();
        }
    }

    public SnakeGame() {
        addKeyListener(new TAdapter());
        setBackground(Color.black);
        setFocusable(true);
        setPreferredSize(new Dimension(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE));
    }
}