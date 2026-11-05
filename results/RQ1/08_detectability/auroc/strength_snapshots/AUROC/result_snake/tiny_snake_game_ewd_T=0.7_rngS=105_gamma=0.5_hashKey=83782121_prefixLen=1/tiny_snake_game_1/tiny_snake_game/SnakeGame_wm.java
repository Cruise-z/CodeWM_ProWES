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
    private static final int TILE_SIZE = 20;
    private static final int INITIAL_SNAKE_LENGTH = 3;
    private static final int DELAY = 150;

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private int score;
    private boolean gameOver;
    private char direction;
    private Timer timer;
    private boolean headlessMode;

    public SnakeGame(boolean headlessMode) {
        this.headlessMode = headlessMode;
        setPreferredSize(new Dimension(BOARD_WIDTH * TILE_SIZE, BOARD_HEIGHT * TILE_SIZE));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new TAdapter());
        initGame();
    }

    public static void main(String[] args) {
        boolean headlessMode = false;
        if (args.length > 0 && args[0].equalsIgnoreCase("headless")) {
            headlessMode = true;
        }

        if (headlessMode) {
            SnakeGame game = new SnakeGame(headlessMode);
            game.selfTest();
        } else {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame(headlessMode);
            frame.add(game);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
            game.startGame();
        }
    }

    public void startGame() {
        snake.clear();
        score = 0;
        gameOver = false;
        direction = 'R';

        // Initialize snake position
        for (int i = 0; i < INITIAL_SNAKE_LENGTH; i++) {
            snake.add(new Point(INITIAL_SNAKE_LENGTH - i - 1, 0));
        }

        placeFood();
        timer = new Timer(DELAY, this);
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
            checkCollision();
        } else {
            timer.stop();
        }
        if (!headlessMode) {
            repaint();
        }
    }

    public void updateGame() {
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

        if (head.equals(food)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    public void renderGame() {
        if (headlessMode) {
            return;
        }

        Graphics g = getGraphics();

        if (gameOver) {
            drawGameOver(g);
        } else {
            drawFood(g);
            drawSnake(g);
            drawScore(g);
        }

        Toolkit.getDefaultToolkit().sync();
        g.dispose();
    }

    private void drawSnake(Graphics g) {
        for (Point p : snake) {
            g.setColor(Color.GREEN);
            g.fillRect(p.x * TILE_SIZE, p.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
            g.setColor(Color.DARK_GRAY);
            g.drawRect(p.x * TILE_SIZE, p.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
        }
    }

    private void drawFood(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(food.x * TILE_SIZE, food.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Verdana", Font.BOLD, 30));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Score: " + score, (BOARD_WIDTH * TILE_SIZE - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
    }

    private void drawGameOver(Graphics g) {
        String msg = "Game Over";
        g.setColor(Color.WHITE);
        g.setFont(new Font("Verdana", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString(msg, (BOARD_WIDTH * TILE_SIZE - metrics.stringWidth(msg)) / 2, BOARD_HEIGHT * TILE_SIZE / 2);
    }

    public void checkCollision() {
        // Check if snake collides with itself
        for (int i = 1; i < snake.size(); i++) {
            if (snake.get(i).equals(snake.get(0))) {
                gameOver = true;
            }
        }

        // Check if snake collides with the wall
        Point head = snake.get(0);
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
        }
    }

    public void moveSnake(String direction) {
        switch (direction.toUpperCase()) {
            case "UP":
                if (this.direction != 'D') {
                    this.direction = 'U';
                }
                break;
            case "DOWN":
                if (this.direction != 'U') {
                    this.direction = 'D';
                }
                break;
            case "LEFT":
                if (this.direction != 'R') {
                    this.direction = 'L';
                }
                break;
            case "RIGHT":
                if (this.direction != 'L') {
                    this.direction = 'R';
                }
                break;
        }
    }

    public void placeFood() {
        Random rand = new Random();
        int x, y;
        do {
            x = rand.nextInt(BOARD_WIDTH);
            y = rand.nextInt(BOARD_HEIGHT);
            food = new Point(x, y);
        } while (snake.contains(food));
    }

    public boolean selfTest() {
        // Test initial setup
        startGame();
        if (snake.size() != INITIAL_SNAKE_LENGTH || score != 0 || gameOver) {
            return false;
        }

        // Test moving right
        moveSnake("RIGHT");
        updateGame();
        if (snake.get(0).x != INITIAL_SNAKE_LENGTH || snake.size() != INITIAL_SNAKE_LENGTH) {
            return false;
        }

        // Test collision with self
        moveSnake("LEFT");
        updateGame();
        if (!gameOver) {
            return false;
        }

        // Reset game state
        startGame();
        gameOver = false;

        // Test collision with wall
        moveSnake("UP");
        for (int i = 0; i < BOARD_HEIGHT; i++) {
            updateGame();
        }
        if (!gameOver) {
            return false;
        }

        return true;
    }

    private void initGame() {
        placeFood();
        timer = new Timer(DELAY, this);
        timer.start();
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