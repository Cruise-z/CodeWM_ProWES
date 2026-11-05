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

    // Constants for game settings
    private static final int WIDTH = 30;
    private static final int HEIGHT = 30;
    private static final int DELAY = 100;
    private static final int DOT_SIZE = 10;
    private static final int ALL_DOTS = 900;
    private static final int RAND_POS = 29;

    // Game state variables
    private final int[][] gameBoard = new int[HEIGHT][WIDTH];
    private int score = 0;
    private boolean gameOver = false;
    private Timer timer;
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private int direction;
    private static final int LEFT = 0;
    private static final int RIGHT = 1;
    private static final int UP = 2;
    private static final int DOWN = 3;

    // Constructor
    public SnakeGame() {
        initGame();
    }

    // Main method to start the game
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame();
            frame.add(game);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(DOT_SIZE * WIDTH, DOT_SIZE * HEIGHT);
            frame.setVisible(true);
            frame.addKeyListener(new TAdapter());
        });
    }

    // Initialize game components
    private void initGame() {
        snake.clear();
        score = 0;
        gameOver = false;
        direction = RIGHT;
        snake.add(new Point(5, 5));
        placeFood();
        timer = new Timer(DELAY, this);
        timer.start();
    }

    // Start the game
    public void startGame() {
        initGame();
    }

    // Update the game state
    public void updateGame() {
        if (!gameOver) {
            moveSnake("");
            checkCollision();
        }
    }

    // Render the game board
    public void renderGame() {
        repaint();
    }

    // Check for collisions
    public void checkCollision() {
        // Check if snake collides with itself
        for (int i = 1; i < snake.size(); i++) {
            if (snake.get(0).equals(snake.get(i))) {
                gameOver = true;
                break;
            }
        }

        // Check if snake collides with the wall
        if (snake.get(0).x >= WIDTH || snake.get(0).x < 0 ||
            snake.get(0).y >= HEIGHT || snake.get(0).y < 0) {
            gameOver = true;
        }

        // If collision detected, stop the timer
        if (gameOver) {
            timer.stop();
        }
    }

    // Move the snake
    public void moveSnake(String directionInput) {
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

        // Check if snake eats the food
        if (head.equals(food)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    // Place food at a random position
    public void placeFood() {
        Random rand = new Random();
        int x = ((rand.nextInt(RAND_POS) * DOT_SIZE) / DOT_SIZE) * DOT_SIZE;
        int y = ((rand.nextInt(RAND_POS) * DOT_SIZE) / DOT_SIZE) * DOT_SIZE;

        food = new Point(x, y);

        // Ensure food does not appear inside the snake
        while (snake.contains(food)) {
            x = ((rand.nextInt(RAND_POS) * DOT_SIZE) / DOT_SIZE) * DOT_SIZE;
            y = ((rand.nextInt(RAND_POS) * DOT_SIZE) / DOT_SIZE) * DOT_SIZE;
            food = new Point(x, y);
        }
    }

    // Self-test function to verify game logic
    public boolean selfTest() {
        initGame();

        // Test snake movement
        direction = RIGHT;
        moveSnake("");
        if (!snake.get(0).equals(new Point(6, 5))) return false;

        direction = DOWN;
        moveSnake("");
        if (!snake.get(0).equals(new Point(6, 6))) return false;

        // Test food placement
        placeFood();
        if (food == null || snake.contains(food)) return false;

        // Test collision detection
        snake.add(new Point(6, 6));
        checkCollision();
        if (!gameOver) return false;

        return true;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (!gameOver) {
            draw(g);
        } else {
            gameOverMessage(g);
        }
    }

    private void draw(Graphics g) {
        if (food != null) {
            g.setColor(Color.RED);
            g.fillRect(food.x, food.y, DOT_SIZE, DOT_SIZE);
        }

        for (Point point : snake) {
            g.setColor(Color.GREEN);
            g.fillRect(point.x, point.y, DOT_SIZE, DOT_SIZE);
        }

        Toolkit.getDefaultToolkit().sync();
    }

    private void gameOverMessage(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (WIDTH * DOT_SIZE - metr.stringWidth(msg)) / 2, HEIGHT * DOT_SIZE / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
            renderGame();
        }
    }

    private static class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (direction != RIGHT)) {
                direction = LEFT;
            }

            if ((key == KeyEvent.VK_RIGHT) && (direction != LEFT)) {
                direction = RIGHT;
            }

            if ((key == KeyEvent.VK_UP) && (direction != DOWN)) {
                direction = UP;
            }

            if ((key == KeyEvent.VK_DOWN) && (direction != UP)) {
                direction = DOWN;
            }
        }
    }
}