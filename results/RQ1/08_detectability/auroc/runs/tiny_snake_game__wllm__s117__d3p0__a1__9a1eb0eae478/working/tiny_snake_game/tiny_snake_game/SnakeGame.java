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
    private static final int WIDTH = 20;
    private static final int HEIGHT = 20;
    private static final int DOT_SIZE = 20;
    private static final int ALL_DOTS = 900; // 20 * 20 / 2
    private static final int RAND_POS = 20;
    private static final int DELAY = 140; // Delay in milliseconds

    private final int[][] gameBoard = new int[HEIGHT][WIDTH];
    private int score;
    private boolean gameOver;
    private final List<Point> snake;
    private Point food;
    private Direction direction;
    private Timer timer;
    private final Random random;
    private final JFrame frame;
    private final JPanel canvasPanel;

    public SnakeGame() {
        snake = new ArrayList<>();
        random = new Random();
        frame = new JFrame("Snake Game");
        canvasPanel = new JPanel();

        initializeGame();
        createUI();
        addKeyListenerToCanvas();
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(SnakeGame::new);
    }

    private void initializeGame() {
        snake.clear();
        snake.add(new Point(WIDTH / 2, HEIGHT / 2));
        direction = Direction.RIGHT;
        score = 0;
        gameOver = false;
        placeFood();
    }

    private void createUI() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 450);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);

        canvasPanel.setBackground(Color.BLACK);
        canvasPanel.setFocusable(true);

        frame.getContentPane().add(canvasPanel, BorderLayout.CENTER);
        frame.pack();
        frame.setVisible(true);

        timer = new Timer(DELAY, new GameCycle());
        timer.start();
    }

    private void addKeyListenerToCanvas() {
        canvasPanel.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                int key = e.getKeyCode();

                if (key == KeyEvent.VK_LEFT && direction != Direction.RIGHT) {
                    direction = Direction.LEFT;
                }

                if (key == KeyEvent.VK_RIGHT && direction != Direction.LEFT) {
                    direction = Direction.RIGHT;
                }

                if (key == KeyEvent.VK_UP && direction != Direction.DOWN) {
                    direction = Direction.UP;
                }

                if (key == KeyEvent.VK_DOWN && direction != Direction.UP) {
                    direction = Direction.DOWN;
                }
            }
        });
    }

    public void startGame() {
        initializeGame();
        timer.start();
    }

    public void updateGame() {
        moveSnake(null); // Passing null as direction since we already update direction in keyPressed

        if (checkCollision()) {
            gameOver = true;
            timer.stop();
        }
    }

    public void renderGame() {
        Graphics g = canvasPanel.getGraphics();
        draw(g);
        Toolkit.getDefaultToolkit().sync();
        g.dispose();

        if (gameOver) {
            gameOverMessage(g);
        }
    }

    public boolean checkCollision() {
        // Check for collision with boundaries or self
        Point head = snake.get(0);
        for (int i = snake.size() - 1; i > 0; i--) {
            if (snake.get(i).equals(head)) {
                return true;
            }
        }
        return head.x < 0 || head.y < 0 || head.x >= WIDTH || head.y >= HEIGHT;
    }

    public void moveSnake(String directionString) {
        // Move the snake according to the current direction
        Point head = new Point(snake.get(0));

        switch (direction) {
            case LEFT:
                head.x--;
                break;
            case RIGHT:
                head.x++;
                break;
            case UP:
                head.y--;
                break;
            case DOWN:
                head.y++;
                break;
        }

        snake.add(0, head);

        // Check if snake eats food
        if (head.equals(food)) {
            score += 10;
            placeFood();
        } else {
            snake.remove(snake.size() - 1); // Move tail
        }
    }

    public void placeFood() {
        // Place food at a random position
        int x = ((random.nextInt(RAND_POS)));
        int y = ((random.nextInt(RAND_POS)));

        food = new Point(x, y);
    }

    public boolean selfTest() {
        // Simple test to ensure basic game mechanics work
        initializeGame();

        // Move right until food is eaten or wall collision occurs
        direction = Direction.RIGHT;
        while (score < 10) {
            updateGame();

            if (checkCollision()) {
                System.out.println("Self-test failed: Collision detected unexpectedly");
                return false;
            }
        }

        // Move down once
        direction = Direction.DOWN;
        updateGame();

        // Move left until food is eaten or wall collision occurs
        direction = Direction.LEFT;
        while (score < 20) {
            updateGame();

            if (checkCollision()) {
                System.out.println("Self-test failed: Collision detected unexpectedly");
                return false;
            }
        }

        // Move up once
        direction = Direction.UP;
        updateGame();

        System.out.println("Self-test passed");
        return true;
    }

    private void draw(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.RED);
            g.fillRect(food.x * DOT_SIZE, food.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);

            for (Point point : snake) {
                g.setColor(Color.GREEN);
                g.fillRect(point.x * DOT_SIZE, point.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);
            }
        }
    }

    private void gameOverMessage(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 24);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.white);
        g.setFont(small);
        g.drawString(msg, (WIDTH * DOT_SIZE - metr.stringWidth(msg)) / 2, HEIGHT * DOT_SIZE / 2);
    }

    enum Direction {
        LEFT,
        RIGHT,
        UP,
        DOWN
    }

    class GameCycle implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (!gameOver) {
                updateGame();
                renderGame();
            }
        }
    }
}