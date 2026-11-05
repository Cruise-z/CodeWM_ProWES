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
        initGame();
    }

    private void initGame() {
        setPreferredSize(new Dimension(BOARD_WIDTH * TILE_SIZE, BOARD_HEIGHT * TILE_SIZE));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new TAdapter());

        snake.clear();
        score = 0;
        gameOver = false;
        direction = 'R';

        for (int i = 0; i < INITIAL_SNAKE_LENGTH; i++) {
            snake.add(new Point(INITIAL_SNAKE_LENGTH - i - 1, 0));
        }
        placeFood();

        timer = new Timer(DELAY, this);
        timer.start();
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

    private void drawFood(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(food.x * TILE_SIZE, food.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
    }

    private void drawSnake(Graphics g) {
        g.setColor(Color.GREEN);
        for (Point point : snake) {
            g.fillRect(point.x * TILE_SIZE, point.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
        }
    }

    private void gameOverMessage(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * TILE_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * TILE_SIZE / 2);
    }

    private void checkCollision() {
        // Check if snake collides with itself
        for (int i = 1; i < snake.size(); i++) {
            if (snake.get(i).equals(snake.get(0))) {
                gameOver = true;
            }
        }

        // Check if snake collides with wall
        if (snake.get(0).x >= BOARD_WIDTH || snake.get(0).x < 0 ||
            snake.get(0).y >= BOARD_HEIGHT || snake.get(0).y < 0) {
            gameOver = true;
        }

        if (gameOver) {
            timer.stop();
        }
    }

    private void moveSnake(String direction) {
        Point head = new Point(snake.get(0));

        switch (direction) {
            case "UP":
                head.y--;
                break;
            case "DOWN":
                head.y++;
                break;
            case "LEFT":
                head.x--;
                break;
            case "RIGHT":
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

    private void placeFood() {
        Random rand = new Random();
        food = new Point(rand.nextInt(BOARD_WIDTH), rand.nextInt(BOARD_HEIGHT));

        // Ensure food does not spawn inside the snake
        while (snake.contains(food)) {
            food = new Point(rand.nextInt(BOARD_WIDTH), rand.nextInt(BOARD_HEIGHT));
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            checkCollision();
            moveSnake(String.valueOf(direction));
        }

        if (!headlessMode) {
            repaint();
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

    public static void main(String[] args) {
        boolean headlessMode = false; // Default to normal mode
        if (args.length > 0 && args[0].equalsIgnoreCase("--headless")) {
            headlessMode = true;
        }

        if (!headlessMode) {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame(headlessMode);
            frame.add(game);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        } else {
            SnakeGame game = new SnakeGame(headlessMode);
            game.selfTest();
        }
    }

    public void startGame() {
        initGame();
    }

    public void updateGame() {
        if (!gameOver) {
            checkCollision();
            moveSnake(String.valueOf(direction));
        }
    }

    public void renderGame() {
        if (!headlessMode) {
            repaint();
        }
    }

    public void checkCollision() {
        checkCollision();
    }

    public void moveSnake(String direction) {
        moveSnake(direction);
    }

    public void placeFood() {
        placeFood();
    }

    public boolean selfTest() {
        // Basic self-test: check initial state
        if (snake.size() != INITIAL_SNAKE_LENGTH || score != 0 || gameOver) {
            return false;
        }

        // Test collision detection
        snake.add(new Point(snake.get(0)));
        checkCollision();
        if (!gameOver) {
            return false;
        }

        // Reset game state
        initGame();

        // Test food placement
        placeFood();
        if (snake.contains(food)) {
            return false;
        }

        // Test snake movement
        moveSnake("RIGHT");
        if (snake.get(0).x != INITIAL_SNAKE_LENGTH) {
            return false;
        }

        return true;
    }
}