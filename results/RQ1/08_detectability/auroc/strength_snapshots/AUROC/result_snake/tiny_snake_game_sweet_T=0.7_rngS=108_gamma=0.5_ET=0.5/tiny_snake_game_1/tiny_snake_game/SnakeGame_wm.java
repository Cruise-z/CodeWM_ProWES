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

    private final int[][] gameBoard = new int[WIDTH / UNIT_SIZE][HEIGHT / UNIT_SIZE];
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private int score;
    private boolean gameOver;
    private char direction;
    private Timer timer;
    private Random random;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame game = new SnakeGame();
        frame.add(game);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Start game in headless mode if specified
        if (args.length > 0 && args[0].equals("--headless")) {
            game.startHeadlessMode();
        } else {
            game.startGame();
        }
    }

    public SnakeGame() {
        random = new Random();
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        initializeGame();
    }

    private void initializeGame() {
        snake.clear();
        snake.add(new Point(WIDTH / 2 / UNIT_SIZE, HEIGHT / 2 / UNIT_SIZE));
        direction = 'R';
        score = 0;
        gameOver = false;
        placeFood();
        timer = new Timer(DELAY, this);
        timer.start();
    }

    public void startGame() {
        initializeGame();
    }

    public void updateGame() {
        if (!gameOver) {
            moveSnake();
            checkCollision();
        }
    }

    public void renderGame() {
        repaint();
    }

    public void checkCollision() {
        // Check if head collides with body
        for (int i = 1; i < snake.size(); i++) {
            if (snake.get(i).equals(snake.get(0))) {
                gameOver = true;
                break;
            }
        }

        // Check if head collides with wall
        if (snake.get(0).x < 0 || snake.get(0).x >= WIDTH / UNIT_SIZE ||
            snake.get(0).y < 0 || snake.get(0).y >= HEIGHT / UNIT_SIZE) {
            gameOver = true;
        }

        if (gameOver) {
            timer.stop();
        }
    }

    public void moveSnake() {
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

        // Check if snake eats food
        if (head.equals(food)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    public void placeFood() {
        int x, y;
        do {
            x = random.nextInt(WIDTH / UNIT_SIZE);
            y = random.nextInt(HEIGHT / UNIT_SIZE);
        } while (isFoodOnSnake(x, y));
        food = new Point(x, y);
    }

    private boolean isFoodOnSnake(int x, int y) {
        for (Point p : snake) {
            if (p.x == x && p.y == y) {
                return true;
            }
        }
        return false;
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
            g.fillOval(food.x * UNIT_SIZE, food.y * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);

            // Draw snake
            for (int i = 0; i < snake.size(); i++) {
                if (i == 0) {
                    g.setColor(Color.GREEN);
                } else {
                    g.setColor(new Color(45, 180, 0));
                }
                g.fillRect(snake.get(i).x * UNIT_SIZE, snake.get(i).y * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);
            }

            // Draw score
            g.setColor(Color.WHITE);
            g.setFont(new Font("Ink Free", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (WIDTH - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        } else {
            gameOverScreen(g);
        }
    }

    private void gameOverScreen(Graphics g) {
        // Display game over message
        g.setColor(Color.RED);
        g.setFont(new Font("Ink Free", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Game Over", (WIDTH - metrics.stringWidth("Game Over")) / 2, HEIGHT / 2);

        // Display final score
        g.setColor(Color.WHITE);
        g.setFont(new Font("Ink Free", Font.BOLD, 40));
        metrics = getFontMetrics(g.getFont());
        g.drawString("Score: " + score, (WIDTH - metrics.stringWidth("Score: " + score)) / 2, HEIGHT / 2 + g.getFont().getSize());
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
        }
        renderGame();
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

    public boolean selfTest() {
        // Simple self-test to ensure basic functionality
        initializeGame();
        moveSnake();
        checkCollision();
        return !gameOver && score == 0;
    }

    public void startHeadlessMode() {
        // Implement headless mode logic here
        // This is a placeholder for now
        System.out.println("Starting headless mode...");
        // Example: Run a predefined sequence of moves and check the state
        direction = 'R';
        for (int i = 0; i < 10; i++) {
            updateGame();
            try {
                Thread.sleep(DELAY);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Headless mode test completed. Final score: " + score);
    }
}