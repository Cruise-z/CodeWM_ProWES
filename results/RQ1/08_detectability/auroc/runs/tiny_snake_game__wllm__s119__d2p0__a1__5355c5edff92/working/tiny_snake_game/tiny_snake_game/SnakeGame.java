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
    private boolean running;
    private Direction direction;
    private Timer timer;
    private Random random;
    private final JFrame frame = new JFrame("Snake Game");
    private final JPanel panel = new JPanel();

    public SnakeGame() {
        score = 0;
        gameOver = false;
        direction = Direction.RIGHT;
        random = new Random();
        initializeGame();
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            SnakeGame game = new SnakeGame();
            if (args.length > 0 && args[0].equals("--test")) {
                if (!game.selfTest()) {
                    System.out.println("Self-test failed.");
                } else {
                    System.out.println("Self-test passed.");
                }
            } else {
                game.startGame();
            }
        });
    }

    public void startGame() {
        running = true;
        spawnSnake();
        placeFood();
        timer = new Timer(DELAY, this);
        timer.start();

        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.addKeyListener(new MyKeyAdapter());
        frame.add(panel);
        frame.setVisible(true);

        while (running) {
            updateGame();
            renderGame();
            checkCollision();
        }
    }

    public void updateGame() {
        moveSnake();
    }

    public void renderGame() {
        Graphics g = panel.getGraphics();
        draw(g);
        g.dispose();
    }

    public void checkCollision() {
        // Check for head collision with body
        for (int i = snake.size() - 1; i > 0; i--) {
            if (snake.get(0).equals(snake.get(i))) {
                gameOver = true;
            }
        }

        // Check for head collision with walls
        if (snake.get(0).x < 0 || snake.get(0).x >= WIDTH / UNIT_SIZE || snake.get(0).y < 0 || snake.get(0).y >= HEIGHT / UNIT_SIZE) {
            gameOver = true;
        }

        // Check for head collision with food
        if (snake.get(0).equals(food)) {
            score += 10;
            placeFood();
            snake.add(new Point());
        }

        // End the game if there's a collision
        if (gameOver) {
            timer.stop();
        }
    }

    public void moveSnake() {
        for (int i = snake.size() - 1; i > 0; i--) {
            snake.get(i).x = snake.get(i - 1).x;
            snake.get(i).y = snake.get(i - 1).y;
        }

        switch (direction) {
            case UP:
                snake.get(0).y--;
                break;
            case DOWN:
                snake.get(0).y++;
                break;
            case LEFT:
                snake.get(0).x--;
                break;
            case RIGHT:
                snake.get(0).x++;
                break;
        }
    }

    public void placeFood() {
        int x = random.nextInt(WIDTH / UNIT_SIZE);
        int y = random.nextInt(HEIGHT / UNIT_SIZE);
        food = new Point(x, y);
    }

    public boolean selfTest() {
        // Initialize a basic state for testing
        snake.clear();
        snake.add(new Point(5, 5));
        snake.add(new Point(4, 5));
        food = new Point(6, 5);
        direction = Direction.RIGHT;
        score = 0;
        gameOver = false;

        // Move right and check for correct snake position and score
        moveSnake();
        if (!snake.get(0).equals(new Point(6, 5)) || !snake.get(1).equals(new Point(5, 5)) || !snake.get(2).equals(new Point(4, 5)) || score != 10) {
            return false;
        }

        // Move down and check for correct snake position and score
        direction = Direction.DOWN;
        moveSnake();
        if (!snake.get(0).equals(new Point(6, 6)) || !snake.get(1).equals(new Point(6, 5)) || !snake.get(2).equals(new Point(5, 5)) || score != 20) {
            return false;
        }

        // Move left and check for correct snake position and score
        direction = Direction.LEFT;
        moveSnake();
        if (!snake.get(0).equals(new Point(5, 6)) || !snake.get(1).equals(new Point(6, 6)) || !snake.get(2).equals(new Point(6, 5)) || score != 30) {
            return false;
        }

        // Move up and check for correct snake position and score
        direction = Direction.UP;
        moveSnake();
        if (!snake.get(0).equals(new Point(5, 5)) || !snake.get(1).equals(new Point(5, 6)) || !snake.get(2).equals(new Point(6, 6)) || score != 40) {
            return false;
        }

        // Check for self-collision
        snake.add(new Point(5, 5));
        checkCollision();
        if (!gameOver) {
            return false;
        }

        // Reset game state for next test
        snake.clear();
        snake.add(new Point(5, 5));
        snake.add(new Point(4, 5));
        food = new Point(6, 5);
        direction = Direction.RIGHT;
        score = 0;
        gameOver = false;

        // Check for wall collision
        snake.clear();
        snake.add(new Point(-1, 0));
        checkCollision();
        if (!gameOver) {
            return false;
        }

        return true;
    }

    private void initializeGame() {
        snake.clear();
        score = 0;
        gameOver = false;
    }

    private void spawnSnake() {
        snake.clear();
        snake.add(new Point(5, 5));
        snake.add(new Point(4, 5));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            updateGame();
            renderGame();
            checkCollision();
        }
    }

    private void draw(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.RED);
            g.fillRect(food.x * UNIT_SIZE, food.y * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);

            for (Point segment : snake) {
                g.setColor(Color.BLUE);
                g.fillRect(segment.x * UNIT_SIZE, segment.y * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);
            }

            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (WIDTH - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        } else {
            gameOver(g);
        }
    }

    private void gameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Game Over", (WIDTH - metrics.stringWidth("Game Over")) / 2, HEIGHT / 2);

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        metrics = getFontMetrics(g.getFont());
        g.drawString("Score: " + score, (WIDTH - metrics.stringWidth("Score: " + score)) / 2, (HEIGHT / 2) + g.getFont().getSize());
    }

    private enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_UP:
                    if (direction != Direction.DOWN) {
                        direction = Direction.UP;
                    }
                    break;
                case KeyEvent.VK_DOWN:
                    if (direction != Direction.UP) {
                        direction = Direction.DOWN;
                    }
                    break;
                case KeyEvent.VK_LEFT:
                    if (direction != Direction.RIGHT) {
                        direction = Direction.LEFT;
                    }
                    break;
                case KeyEvent.VK_RIGHT:
                    if (direction != Direction.LEFT) {
                        direction = Direction.RIGHT;
                    }
                    break;
            }
        }
    }
}