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
    private int score;
    private boolean gameOver;
    private Timer timer;
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private char direction;
    private boolean inHeadlessMode;

    public SnakeGame() {
        setPreferredSize(new Dimension(BOARD_WIDTH * TILE_SIZE, BOARD_HEIGHT * TILE_SIZE));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new TAdapter());
        initGame();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame();
            frame.add(game);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);

            // Check for headless mode argument
            for (String arg : args) {
                if ("-headless".equals(arg)) {
                    game.setHeadlessMode(true);
                    game.startGame();
                    break;
                }
            }
        });
    }

    public void setHeadlessMode(boolean headlessMode) {
        this.inHeadlessMode = headlessMode;
    }

    private void initGame() {
        snake.clear();
        score = 0;
        gameOver = false;
        direction = 'R';

        // Initialize snake position
        for (int i = 0; i < INITIAL_SNAKE_LENGTH; i++) {
            snake.add(new Point(INITIAL_SNAKE_LENGTH - i - 1, 0));
        }

        placeFood();
        if (!inHeadlessMode) {
            timer = new Timer(DELAY, this);
            timer.start();
        }
    }

    public void startGame() {
        initGame();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
            if (!inHeadlessMode) {
                repaint();
            }
        } else {
            timer.stop();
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

        if (checkCollision(head)) {
            gameOver = true;
            return;
        }

        snake.add(0, head);
        if (head.equals(food)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    private boolean checkCollision(Point head) {
        // Check if snake hits the wall
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            return true;
        }

        // Check if snake bites itself
        for (int i = 1; i < snake.size(); i++) {
            if (snake.get(i).equals(head)) {
                return true;
            }
        }

        return false;
    }

    private void placeFood() {
        Random random = new Random();
        int x, y;
        do {
            x = random.nextInt(BOARD_WIDTH);
            y = random.nextInt(BOARD_HEIGHT);
            food = new Point(x, y);
        } while (snake.contains(food));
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
            g.fillRect(food.x * TILE_SIZE, food.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);

            // Draw snake
            g.setColor(Color.GREEN);
            for (Point segment : snake) {
                g.fillRect(segment.x * TILE_SIZE, segment.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
            }

            // Draw score
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 14));
            g.drawString("Score: " + score, 10, 20);
        } else {
            // Game over message
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Game Over", (getWidth() - metrics.stringWidth("Game Over")) / 2, getHeight() / 2);
        }
    }

    private void moveSnake(String dir) {
        if ("UP".equals(dir) && direction != 'D') {
            direction = 'U';
        } else if ("DOWN".equals(dir) && direction != 'U') {
            direction = 'D';
        } else if ("LEFT".equals(dir) && direction != 'R') {
            direction = 'L';
        } else if ("RIGHT".equals(dir) && direction != 'L') {
            direction = 'R';
        }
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

    public boolean selfTest() {
        // Simple self-test: Start game, move snake, check for collisions
        initGame();
        moveSnake("RIGHT");
        updateGame();
        moveSnake("DOWN");
        updateGame();
        moveSnake("LEFT");
        updateGame();
        moveSnake("UP");
        updateGame();

        // Ensure snake has moved correctly
        if (snake.get(0).x != 0 || snake.get(0).y != 0) {
            return false;
        }

        // Place food at (1, 0) and move snake to collide with food
        food = new Point(1, 0);
        moveSnake("RIGHT");
        updateGame();

        // Check if score has increased
        if (score != 1) {
            return false;
        }

        // Move snake into wall
        for (int i = 0; i < BOARD_WIDTH; i++) {
            moveSnake("RIGHT");
            updateGame();
        }

        // Check if game is over
        return gameOver;
    }
}