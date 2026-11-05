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
    private static final int DELAY = 140;
    private static final int FOOD_INITIAL_POSITION = 5;

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private int score = 0;
    private boolean gameOver = false;
    private char direction = 'R';
    private Timer timer;
    private boolean running = false;
    private boolean headless = false;

    public static void main(String[] args) {
        if (args.length > 0 && args[0].equalsIgnoreCase("--headless")) {
            SnakeGame game = new SnakeGame(true);
            if (game.selfTest()) {
                System.out.println("Self-test passed.");
            } else {
                System.err.println("Self-test failed.");
            }
        } else {
            EventQueue.invokeLater(() -> {
                JFrame frame = new JFrame("Snake Game");
                SnakeGame game = new SnakeGame(false);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.add(game);
                frame.pack();
                frame.setLocationRelativeTo(null);
                frame.setVisible(true);
                game.startGame();
            });
        }
    }

    public SnakeGame(boolean headless) {
        this.headless = headless;
        setPreferredSize(new Dimension(BOARD_WIDTH * TILE_SIZE, BOARD_HEIGHT * TILE_SIZE));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new TAdapter());
        initializeGame();
    }

    private void initializeGame() {
        snake.clear();
        snake.add(new Point(FOOD_INITIAL_POSITION, FOOD_INITIAL_POSITION));
        placeFood();
        direction = 'R';
        gameOver = false;
        score = 0;
        running = true;
        timer = new Timer(DELAY, this);
        timer.start();
    }

    public void startGame() {
        if (!running) {
            initializeGame();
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
            gameOverMessage(g);
        }
    }

    private void drawSnake(Graphics g) {
        for (Point point : snake) {
            g.setColor(Color.GREEN);
            g.fillRect(point.x * TILE_SIZE, point.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
            g.setColor(Color.DARK_GRAY);
            g.drawRect(point.x * TILE_SIZE, point.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
        }
    }

    private void drawFood(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(food.x * TILE_SIZE, food.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
    }

    private void gameOverMessage(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * TILE_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * TILE_SIZE / 2);
    }

    public void updateGame() {
        if (gameOver) {
            timer.stop();
            return;
        }

        checkCollision();
        moveSnake(direction);
    }

    public void moveSnake(char direction) {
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

    public void checkCollision() {
        Point head = snake.get(0);

        if (head.x >= BOARD_WIDTH || head.x < 0 || head.y >= BOARD_HEIGHT || head.y < 0) {
            gameOver = true;
        }

        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
            }
        }
    }

    public void placeFood() {
        Random random = new Random();
        food = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));

        while (snake.contains(food)) {
            food = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
            if (!headless) {
                renderGame();
            }
        }
    }

    public void renderGame() {
        repaint();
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
        initializeGame();
        snake.clear();
        snake.add(new Point(5, 5));
        snake.add(new Point(5, 6));
        snake.add(new Point(5, 7));
        food = new Point(5, 4);

        moveSnake('U'); // Should eat food
        if (snake.size() != 4 || score != 1) {
            return false;
        }

        moveSnake('D'); // Should move down
        if (snake.get(0).y != 5 || snake.size() != 3 || score != 1) {
            return false;
        }

        snake.add(new Point(5, 7)); // Creating collision
        checkCollision();
        if (!gameOver) {
            return false;
        }

        return true;
    }
}