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
    private static final int WIDTH = 30;
    private static final int HEIGHT = 30;
    private static final int DOT_SIZE = 10;
    private static final int ALL_DOTS = 900;
    private static final int RAND_POS = 29;
    private static final int DELAY = 140;

    private final int[][] gameBoard = new int[HEIGHT][WIDTH];
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private int score;
    private boolean gameOver;
    private boolean leftDirection = false;
    private boolean rightDirection = true;
    private boolean upDirection = false;
    private boolean downDirection = false;
    private Timer timer;
    private Random random;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame();
            frame.add(game);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(300, 300);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            // Start self-test in headless mode
            if (GraphicsEnvironment.isHeadless()) {
                System.out.println("Running self-test in headless mode...");
                if (game.selfTest()) {
                    System.out.println("Self-test passed.");
                } else {
                    System.out.println("Self-test failed.");
                }
            }
        });
    }

    public SnakeGame() {
        initGame();
    }

    private void initGame() {
        snake.clear();
        snake.add(new Point(WIDTH / 2, HEIGHT / 2));
        random = new Random();
        placeFood();

        score = 0;
        gameOver = false;

        addKeyListener(new TAdapter());
        setFocusable(true);
        setBackground(Color.BLACK);
        setPreferredSize(new Dimension(DOT_SIZE * WIDTH, DOT_SIZE * HEIGHT));

        timer = new Timer(DELAY, this);
        timer.start();
    }

    public void startGame() {
        initGame();
    }

    public void updateGame() {
        if (!gameOver) {
            checkCollision();
            moveSnake(null);
            checkFoodCollision();
        }
    }

    public void renderGame() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        doDrawing(g);
    }

    private void doDrawing(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.RED);
            g.fillRect(food.x * DOT_SIZE, food.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);

            for (Point point : snake) {
                g.setColor(Color.GREEN);
                g.fillRect(point.x * DOT_SIZE, point.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);
            }

            Toolkit.getDefaultToolkit().sync();
        } else {
            gameOverMessage(g);
        }
    }

    private void gameOverMessage(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (WIDTH * DOT_SIZE - metr.stringWidth(msg)) / 2, HEIGHT * DOT_SIZE / 2);
    }

    public void checkCollision() {
        // Check for head collision with body
        for (int z = snake.size() - 1; z > 0; z--) {
            if ((z > 4) && (snake.get(0).equals(snake.get(z)))) {
                gameOver = true;
            }
        }

        // Check for head collision with wall
        if (snake.get(0).x >= WIDTH || snake.get(0).y >= HEIGHT || snake.get(0).x < 0 || snake.get(0).y < 0) {
            gameOver = true;
        }

        if (gameOver) {
            timer.stop();
        }
    }

    public void moveSnake(String direction) {
        if (direction != null) {
            switch (direction) {
                case "LEFT":
                    if (!rightDirection) {
                        leftDirection = true;
                        upDirection = false;
                        downDirection = false;
                    }
                    break;
                case "RIGHT":
                    if (!leftDirection) {
                        rightDirection = true;
                        upDirection = false;
                        downDirection = false;
                    }
                    break;
                case "UP":
                    if (!downDirection) {
                        upDirection = true;
                        rightDirection = false;
                        leftDirection = false;
                    }
                    break;
                case "DOWN":
                    if (!upDirection) {
                        downDirection = true;
                        rightDirection = false;
                        leftDirection = false;
                    }
                    break;
            }
        }

        Point head = new Point(snake.get(0));
        if (leftDirection) {
            head.x--;
        }
        if (rightDirection) {
            head.x++;
        }
        if (upDirection) {
            head.y--;
        }
        if (downDirection) {
            head.y++;
        }

        snake.add(0, head);
        snake.remove(snake.size() - 1);
    }

    public void placeFood() {
        int x = random.nextInt(RAND_POS);
        int y = random.nextInt(RAND_POS);

        food = new Point(x, y);
    }

    private void checkFoodCollision() {
        if (snake.get(0).equals(food)) {
            score++;
            placeFood();
            snake.add(new Point(-1, -1)); // Add a new segment to the snake
        }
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

            if ((key == KeyEvent.VK_LEFT) && (!rightDirection)) {
                leftDirection = true;
                upDirection = false;
                downDirection = false;
            }

            if ((key == KeyEvent.VK_RIGHT) && (!leftDirection)) {
                rightDirection = true;
                upDirection = false;
                downDirection = false;
            }

            if ((key == KeyEvent.VK_UP) && (!downDirection)) {
                upDirection = true;
                rightDirection = false;
                leftDirection = false;
            }

            if ((key == KeyEvent.VK_DOWN) && (!upDirection)) {
                downDirection = true;
                rightDirection = false;
                leftDirection = false;
            }
        }
    }

    public boolean selfTest() {
        // Simple self-test to ensure basic functionality
        initGame();

        // Move snake right and check position
        moveSnake("RIGHT");
        if (snake.get(0).x != WIDTH / 2 + 1) return false;

        // Move snake down and check position
        moveSnake("DOWN");
        if (snake.get(0).y != HEIGHT / 2 + 1) return false;

        // Place food and check food placement
        placeFood();
        if (food.x < 0 || food.x >= WIDTH || food.y < 0 || food.y >= HEIGHT) return false;

        // Check collision with wall
        snake.get(0).x = -1;
        checkCollision();
        if (!gameOver) return false;

        // Reset game over state
        gameOver = false;

        // Check collision with self
        snake.add(new Point(WIDTH / 2, HEIGHT / 2));
        checkCollision();
        if (!gameOver) return false;

        // Check food collision
        snake.get(0).setLocation(food);
        checkFoodCollision();
        if (snake.size() != 2 || score != 1) return false;

        return true;
    }
}