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
    private static final int BOARD_WIDTH = 30;
    private static final int BOARD_HEIGHT = 30;
    private static final int TILE_SIZE = 15;
    private static final int DELAY = 150;
    private static final int FOOD_INITIAL_POSITION = 5;

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private int score;
    private boolean gameOver;
    private char direction;
    private Timer timer;
    private boolean runningInHeadlessMode;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SnakeGame snakeGame = new SnakeGame();
            snakeGame.selfTest();
            snakeGame.startGame();
        });
    }

    public SnakeGame() {
        initializeGame();
    }

    private void initializeGame() {
        setPreferredSize(new Dimension(BOARD_WIDTH * TILE_SIZE, BOARD_HEIGHT * TILE_SIZE));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new TAdapter());
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        placeFood();
        direction = 'R';
        score = 0;
        gameOver = false;
        runningInHeadlessMode = GraphicsEnvironment.isHeadless();
        if (!runningInHeadlessMode) {
            timer = new Timer(DELAY, this);
            timer.start();
        }
    }

    public void startGame() {
        if (runningInHeadlessMode) {
            // Implement headless mode start logic here
            System.out.println("Starting game in headless mode.");
            while (!gameOver) {
                updateGame();
                try {
                    Thread.sleep(DELAY);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            System.out.println("Game over. Score: " + score);
        } else {
            timer.start();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
        } else {
            timer.stop();
        }
    }

    private void updateGame() {
        checkCollision();
        if (!gameOver) {
            moveSnake(direction);
            checkFoodCollision();
            repaint();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        doDrawing(g);
    }

    private void doDrawing(Graphics g) {
        if (!gameOver) {
            drawFood(g);
            drawSnake(g);
            Toolkit.getDefaultToolkit().sync();
        } else {
            drawGameOver(g);
        }
    }

    private void drawSnake(Graphics g) {
        for (Point point : snake) {
            g.setColor(Color.GREEN);
            g.fillRect(point.x * TILE_SIZE, point.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
        }
    }

    private void drawFood(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(food.x * TILE_SIZE, food.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
    }

    private void drawGameOver(Graphics g) {
        String message = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(message, (BOARD_WIDTH * TILE_SIZE - metr.stringWidth(message)) / 2, BOARD_HEIGHT * TILE_SIZE / 2);
    }

    private void moveSnake(char direction) {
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
        snake.remove(snake.size() - 1);
    }

    private void checkCollision() {
        Point head = snake.get(0);

        if (head.x >= BOARD_WIDTH || head.x < 0 || head.y >= BOARD_HEIGHT || head.y < 0) {
            gameOver = true;
        }

        for (int i = 1; i < snake.size(); i++) {
            if (snake.get(i).equals(head)) {
                gameOver = true;
            }
        }
    }

    private void checkFoodCollision() {
        if (snake.get(0).equals(food)) {
            snake.add(new Point(-1, -1)); // Add a dummy segment to grow the snake
            placeFood();
            score++;
        }
    }

    private void placeFood() {
        Random random = new Random();
        int x = random.nextInt(BOARD_WIDTH);
        int y = random.nextInt(BOARD_HEIGHT);
        food = new Point(x, y);

        // Ensure food does not spawn on the snake
        while (snake.contains(food)) {
            x = random.nextInt(BOARD_WIDTH);
            y = random.nextInt(BOARD_HEIGHT);
            food = new Point(x, y);
        }
    }

    public boolean selfTest() {
        // Basic self-test to ensure game components are initialized correctly
        if (snake == null || snake.isEmpty()) {
            return false;
        }
        if (food == null) {
            return false;
        }
        if (timer == null && !runningInHeadlessMode) {
            return false;
        }
        return true;
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (direction != 'R')) {
                direction = 'L';
            }

            if ((key == KeyEvent.VK_RIGHT) && (direction != 'L')) {
                direction = 'R';
            }

            if ((key == KeyEvent.VK_UP) && (direction != 'D')) {
                direction = 'U';
            }

            if ((key == KeyEvent.VK_DOWN) && (direction != 'U')) {
                direction = 'D';
            }
        }
    }
}