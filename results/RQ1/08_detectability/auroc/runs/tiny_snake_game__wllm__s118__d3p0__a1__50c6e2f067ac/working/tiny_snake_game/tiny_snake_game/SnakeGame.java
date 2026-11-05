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

    private static final int WIDTH = 30;
    private static final int HEIGHT = 20;
    private static final int DOT_SIZE = 20;
    private static final int ALL_DOTS = (WIDTH * HEIGHT);
    private static final int RAND_POS = (HEIGHT - 2) / 2;
    private static final int DELAY = 140;

    private final int[][] gameBoard = new int[HEIGHT][WIDTH];
    private final List<Point> snake = new ArrayList<>();
    private int snakeSize;
    private int foodX;
    private int foodY;

    private int score;
    private boolean gameOver = false;
    private boolean isHeadless = false;

    private Direction direction = Direction.RIGHT;
    private Timer timer;
    private Random random = new Random();

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            SnakeGame game = new SnakeGame();
            if (game.parseArgs(args)) {
                game.isHeadless = true;
            }
            game.initGame();
        });
    }

    public void startGame() {
        initSnake();
        locateFood();
        if (!isHeadless) {
            JFrame frame = new JFrame("Snake Game");
            frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            frame.getContentPane().add(this);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setResizable(false);
            frame.setVisible(true);

            addKeyListener(new TAdapter());
            setFocusable(true);
        }
        timer.start();
    }

    public void initGame() {
        score = 0;
        gameOver = false;
        direction = Direction.RIGHT;
        snake.clear();
        timer = new Timer(DELAY, this::updateGame);
        startGame();
    }

    public void initSnake() {
        snakeSize = 3;

        for (int i = snakeSize; i > 0; i--) {
            snake.add(new Point(i * DOT_SIZE, DOT_SIZE));
        }
    }

    public void locateFood() {
        do {
            foodX = (random.nextInt(RAND_POS) + 1) * DOT_SIZE;
            foodY = (random.nextInt(RAND_POS) + 1) * DOT_SIZE;
        } while (snake.stream().anyMatch(p -> p.x == foodX && p.y == foodY));
    }

    public void checkCollision() {
        // Check for head collision with body
        for (int i = snakeSize; i > 0; i--) {
            if ((i > 4) && (snake.get(0).x == snake.get(i).x) && (snake.get(0).y == snake.get(i).y)) {
                gameOver = true;
            }
        }

        // Check for head collision with the board boundaries
        if (snake.get(0).y >= HEIGHT * DOT_SIZE) {
            gameOver = true;
        }
        if (snake.get(0).y < 0) {
            gameOver = true;
        }
        if (snake.get(0).x >= WIDTH * DOT_SIZE) {
            gameOver = true;
        }
        if (snake.get(0).x < 0) {
            gameOver = true;
        }
    }

    public void moveSnake(String directionString) {
        switch (directionString) {
            case "RIGHT":
                direction = Direction.RIGHT;
                break;
            case "LEFT":
                direction = Direction.LEFT;
                break;
            case "UP":
                direction = Direction.UP;
                break;
            case "DOWN":
                direction = Direction.DOWN;
                break;
            default:
                // No-op
                break;
        }
    }

    public void updateGame(ActionEvent e) {
        if (!gameOver) {
            checkCollision();
            eatFood();
            move();

            if (!isHeadless) {
                repaint();
            }
        } else if (e.getSource() == timer) {
            timer.stop();
        }
    }

    public void eatFood() {
        if (snake.get(0).x == foodX && snake.get(0).y == foodY) {
            snakeSize++;
            score += 10;
            locateFood();
        }
    }

    public void move() {
        for (int z = snakeSize; z > 0; z--) {
            snake.get(z).setLocation(snake.get((z - 1)).x, snake.get((z - 1)).y);
        }

        switch (direction) {
            case RIGHT:
                snake.get(0).x += DOT_SIZE;
                break;
            case LEFT:
                snake.get(0).x -= DOT_SIZE;
                break;
            case UP:
                snake.get(0).y -= DOT_SIZE;
                break;
            case DOWN:
                snake.get(0).y += DOT_SIZE;
                break;
            default:
                // No-op
                break;
        }
    }

    public void renderGame(Graphics g) {
        if (!gameOver) {

            g.setColor(Color.red);
            g.fillRect(foodX, foodY, DOT_SIZE, DOT_SIZE);

            for (Point point : snake) {
                if (point == snake.get(0)) {
                    g.setColor(Color.green);
                } else {
                    g.setColor(Color.blue);
                }
                g.fillRect(point.x, point.y, DOT_SIZE, DOT_SIZE);
            }

            Toolkit.getDefaultToolkit().sync();
        } else {
            gameOver(g);
        }
    }

    public void gameOver(Graphics g) {
        String message = "Game Over";
        Font smallFont = new Font("Helvetica", Font.BOLD, 24);
        FontMetrics metrics = getFontMetrics(smallFont);

        g.setColor(Color.white);
        g.setFont(smallFont);
        g.drawString(message, (WIDTH * DOT_SIZE - metrics.stringWidth(message)) / 2, HEIGHT * DOT_SIZE / 2);

        String scoreString = "Score: " + Integer.toString(score);
        Font smallFontScore = new Font("Helvetica", Font.BOLD, 20);
        FontMetrics metricsScore = getFontMetrics(smallFontScore);

        g.setFont(smallFontScore);
        g.drawString(scoreString, (WIDTH * DOT_SIZE - metricsScore.stringWidth(scoreString)) / 2,
                     HEIGHT * DOT_SIZE / 2 + 40);
    }

    public boolean selfTest() {
        // Simple test to ensure the game initializes and handles a basic game loop
        startGame();

        // Move the snake left and right a few times
        moveSnake("LEFT");
        moveSnake("RIGHT");

        // Eat some food to grow
        snake.set(0, new Point(foodX, foodY));
        eatFood();

        // Check collision with self, boundary
        snake.set(0, snake.get(2));
        checkCollision();
        return gameOver; // Expected to be true due to self collision
    }

    private boolean parseArgs(String[] args) {
        for (String arg : args) {
            if ("-headless".equalsIgnoreCase(arg)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
    }

    private enum Direction {
        LEFT,
        RIGHT,
        UP,
        DOWN
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_LEFT && direction != Direction.RIGHT) {
                direction = Direction.LEFT;
            }
            if (e.getKeyCode() == KeyEvent.VK_RIGHT && direction != Direction.LEFT) {
                direction = Direction.RIGHT;
            }
            if (e.getKeyCode() == KeyEvent.VK_UP && direction != Direction.DOWN) {
                direction = Direction.UP;
            }
            if (e.getKeyCode() == KeyEvent.VK_DOWN && direction != Direction.UP) {
                direction = Direction.DOWN;
            }
        }
    }
}