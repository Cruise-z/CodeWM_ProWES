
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
    private boolean gameOver = false;
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private char direction = 'R';
    private final Timer timer;
    private final Random random;

    public SnakeGame() {
        this.random = new Random();
        initializeGame();
        timer = new Timer(DELAY, this);
        timer.start();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame game = new SnakeGame();
        frame.add(game);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Perform self-test
        if (!game.selfTest()) {
            System.err.println("Self-test failed.");
            System.exit(-1);
        }
    }

    public void startGame() {
        initializeGame();
        timer.start();
    }

    private void initializeGame() {
        snake.clear();
        score = 0;
        gameOver = false;
        direction = 'R';

        // Initialize snake position
        snake.add(new Point(WIDTH / 2, HEIGHT / 2));
        snake.add(new Point(WIDTH / 2 - UNIT_SIZE, HEIGHT / 2));
        snake.add(new Point(WIDTH / 2 - 2 * UNIT_SIZE, HEIGHT / 2));

        // Place initial food
        placeFood();

        // Add key listener
        addKeyListener(new MyKeyAdapter());
        setFocusable(true);
    }

    public void updateGame() {
        moveSnake(direction);
        checkCollision();
    }

    public void renderGame() {
        repaint();
    }

    public void checkCollision() {
        // Check for collision with body
        for (int i = 1; i < snake.size(); i++) {
            if (snake.get(i).equals(snake.get(0))) {
                gameOver = true;
                break;
            }
        }

        // Check for collision with boundaries
        if (snake.get(0).x < 0 || snake.get(0).x >= WIDTH ||
            snake.get(0).y < 0 || snake.get(0).y >= HEIGHT) {
            gameOver = true;
        }
    }

    public void moveSnake(String direction) {
        int headX = snake.get(0).x;
        int headY = snake.get(0).y;

        switch (direction) {
            case "U":
                headY -= UNIT_SIZE;
                break;
            case "D":
                headY += UNIT_SIZE;
                break;
            case "L":
                headX -= UNIT_SIZE;
                break;
            case "R":
                headX += UNIT_SIZE;
                break;
        }

        // Move the snake
        snake.add(0, new Point(headX, headY));

        // Check if snake eats food
        if (snake.get(0).equals(food)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1); // Remove tail if no food is eaten
        }
    }

    public void placeFood() {
        int foodX;
        int foodY;

        do {
            foodX = (random.nextInt(WIDTH / UNIT_SIZE)) * UNIT_SIZE;
            foodY = (random.nextInt(HEIGHT / UNIT_SIZE)) * UNIT_SIZE;
            food = new Point(foodX, foodY);
        } while (snake.contains(food));
    }

    public boolean selfTest() {
        // Simple test: Check snake movement in a controlled environment
        initializeGame();

        // Move right into food
        direction = 'R';
        moveSnake(direction);
        moveSnake(direction);

        // Check score increment
        if (score != 1) {
            return false;
        }

        // Check snake growth
        if (snake.size() != 4) {
            return false;
        }

        // Move down into food
        direction = 'D';
        moveSnake(direction);
        moveSnake(direction);

        // Check score increment
        if (score != 2) {
            return false;
        }

        // Check snake growth
        if (snake.size() != 5) {
            return false;
        }

        // Check collision with self by turning left then moving up into itself
        direction = 'L';
        moveSnake(direction);
        direction = 'U';
        moveSnake(direction);

        // Check game over state
        if (!gameOver) {
            return false;
        }

        return true;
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
            g.fillOval(food.x, food.y, UNIT_SIZE, UNIT_SIZE);

            // Draw snake
            for (Point point : snake) {
                g.setColor(Color.GREEN);
                g.fillRect(point.x, point.y, UNIT_SIZE, UNIT_SIZE);
            }

            // Display score
            g.setColor(Color.BLUE);
            g.setFont(new Font("Arial", Font.BOLD, 25));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score,
                    (WIDTH - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        } else {
            gameOverScreen(g);
        }
    }

    private void gameOverScreen(Graphics g) {
        // Display game over message
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Game Over",
                (WIDTH - metrics.stringWidth("Game Over")) / 2, HEIGHT / 2);

        // Display score
        g.setFont(new Font("Arial", Font.PLAIN, 20));
        metrics = getFontMetrics(g.getFont());
        g.drawString("Score: " + score,
                (WIDTH - metrics.stringWidth("Score: " + score)) / 2, HEIGHT / 2 + 40);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
        } else {
            timer.stop();
        }
        repaint();
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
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
            }
        }
    }
}