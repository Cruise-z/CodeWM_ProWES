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
    private static final int WIDTH = 30;
    private static final int HEIGHT = 30;
    private static final int DELAY = 150;
    private static final int TILE_SIZE = 20;
    private static final int ALL_DOTS = WIDTH * HEIGHT;
    private static final int RAND_POS = ALL_DOTS - 4;
    private static final int LEFT = 0;
    private static final int RIGHT = 1;
    private static final int UP = 2;
    private static final int DOWN = 3;

    private final int[][] gameBoard = new int[WIDTH][HEIGHT];
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private int score;
    private boolean gameOver;
    private int direction;
    private Timer timer;
    private boolean inGraphicsMode;

    public static void main(String[] args) {
        if (args.length > 0 && args[0].equalsIgnoreCase("headless")) {
            SnakeGame game = new SnakeGame(false);
            game.selfTest();
        } else {
            EventQueue.invokeLater(() -> {
                SnakeGame game = new SnakeGame(true);
                game.initGame();
            });
        }
    }

    public SnakeGame(boolean inGraphicsMode) {
        this.inGraphicsMode = inGraphicsMode;
        this.direction = RIGHT;
        this.score = 0;
        this.gameOver = false;
        this.snake.add(new Point(WIDTH / 2, HEIGHT / 2));
        this.placeFood();
    }

    public void startGame() {
        timer = new Timer(DELAY, this);
        timer.start();
    }

    public void initGame() {
        JFrame frame = new JFrame("Snake Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().add(this);
        frame.setSize(WIDTH * TILE_SIZE, HEIGHT * TILE_SIZE);
        frame.setFocusable(true);
        frame.addKeyListener(new TAdapter());
        frame.setVisible(true);
        startGame();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
            checkCollision();
        } else {
            timer.stop();
        }
        if (inGraphicsMode) {
            repaint();
        }
    }

    public void updateGame() {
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
        if (head.equals(food)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    public void renderGame(Graphics g) {
        if (gameOver) {
            gameOver(g);
        } else {
            drawSnake(g);
            drawFood(g);
            Toolkit.getDefaultToolkit().sync();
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

    private void gameOver(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);
        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (WIDTH * TILE_SIZE - metr.stringWidth(msg)) / 2, HEIGHT * TILE_SIZE / 2);
    }

    public void checkCollision() {
        Point head = snake.get(0);
        if (head.x >= WIDTH || head.x < 0 || head.y >= HEIGHT || head.y < 0) {
            gameOver = true;
        }
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
                break;
            }
        }
    }

    public void moveSnake(String direction) {
        switch (direction.toLowerCase()) {
            case "left":
                if (this.direction != RIGHT) this.direction = LEFT;
                break;
            case "right":
                if (this.direction != LEFT) this.direction = RIGHT;
                break;
            case "up":
                if (this.direction != DOWN) this.direction = UP;
                break;
            case "down":
                if (this.direction != UP) this.direction = DOWN;
                break;
        }
    }

    public void placeFood() {
        Random random = new Random();
        int x = random.nextInt(RAND_POS) % WIDTH;
        int y = random.nextInt(RAND_POS) % HEIGHT;
        food = new Point(x, y);
        for (Point segment : snake) {
            if (segment.equals(food)) {
                placeFood();
                return;
            }
        }
    }

    public boolean selfTest() {
        // Test initial setup
        if (snake.size() != 1 || score != 0 || gameOver) {
            System.out.println("Self-test failed: Initial setup incorrect.");
            return false;
        }

        // Test placing food
        placeFood();
        if (food == null || snake.contains(food)) {
            System.out.println("Self-test failed: Food placement incorrect.");
            return false;
        }

        // Test moving snake
        moveSnake("RIGHT");
        updateGame();
        if (snake.get(0).x != WIDTH / 2 + 1 || snake.size() != 1) {
            System.out.println("Self-test failed: Snake movement incorrect.");
            return false;
        }

        // Test collision detection
        snake.clear();
        snake.add(new Point(0, 0));
        snake.add(new Point(0, 0));
        checkCollision();
        if (!gameOver) {
            System.out.println("Self-test failed: Collision detection incorrect.");
            return false;
        }

        System.out.println("All self-tests passed.");
        return true;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
    }

    private class TAdapter extends KeyAdapter {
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