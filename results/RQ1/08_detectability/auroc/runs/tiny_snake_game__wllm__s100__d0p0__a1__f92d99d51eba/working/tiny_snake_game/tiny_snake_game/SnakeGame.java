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
                JFrame frame = new JFrame("Snake Game");
                SnakeGame game = new SnakeGame(true);
                frame.add(game);
                frame.pack();
                frame.setLocationRelativeTo(null);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setVisible(true);
            });
        }
    }

    public SnakeGame(boolean inGraphicsMode) {
        this.inGraphicsMode = inGraphicsMode;
        initGame();
    }

    private void initGame() {
        snake.clear();
        score = 0;
        gameOver = false;
        direction = RIGHT;

        snake.add(new Point(WIDTH / 2, HEIGHT / 2));
        placeFood();

        if (inGraphicsMode) {
            addKeyListener(new TAdapter());
            setFocusable(true);
            setPreferredSize(new Dimension(WIDTH * TILE_SIZE, HEIGHT * TILE_SIZE));
            setBackground(Color.black);
            timer = new Timer(DELAY, this);
            timer.start();
        }
    }

    public void startGame() {
        initGame();
    }

    public void updateGame() {
        if (!gameOver) {
            moveSnake(direction);
            checkCollision();
        }
    }

    public void renderGame() {
        if (!inGraphicsMode) {
            return;
        }

        Graphics g = getGraphics();
        if (!gameOver) {
            draw(g);
        } else {
            gameOverMessage(g);
        }
        Toolkit.getDefaultToolkit().sync();
        g.dispose();
    }

    private void draw(Graphics g) {
        g.setColor(Color.yellow);
        g.fillRect(food.x * TILE_SIZE, food.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);

        for (Point segment : snake) {
            g.setColor(Color.green);
            g.fillRect(segment.x * TILE_SIZE, segment.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
        }

        Toolkit.getDefaultToolkit().sync();
    }

    private void gameOverMessage(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);
        g.setColor(Color.white);
        g.setFont(small);
        g.drawString(msg, (WIDTH * TILE_SIZE - metr.stringWidth(msg)) / 2, HEIGHT * TILE_SIZE / 2);
    }

    public void checkCollision() {
        Point head = snake.get(0);

        // Check if head touches body
        for (int i = snake.size() - 1; i > 0; i--) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
                break;
            }
        }

        // Check if head touches walls
        if (head.x >= WIDTH || head.x < 0 || head.y >= HEIGHT || head.y < 0) {
            gameOver = true;
        }

        if (gameOver) {
            timer.stop();
        }
    }

    public void moveSnake(int direction) {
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

    public void placeFood() {
        Random random = new Random();
        int foodX = random.nextInt(RAND_POS) % WIDTH;
        int foodY = random.nextInt(RAND_POS) % HEIGHT;
        food = new Point(foodX, foodY);

        // Ensure food does not spawn inside the snake
        while (snake.contains(food)) {
            foodX = random.nextInt(RAND_POS) % WIDTH;
            foodY = random.nextInt(RAND_POS) % HEIGHT;
            food = new Point(foodX, foodY);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
            renderGame();
        }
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

    public boolean selfTest() {
        // Initial setup test
        initGame();
        if (snake.size() != 1 || score != 0 || gameOver) {
            return false;
        }

        // Move snake test
        moveSnake(RIGHT);
        if (snake.size() != 1 || !snake.get(0).equals(new Point(WIDTH / 2 + 1, HEIGHT / 2))) {
            return false;
        }

        // Food placement test
        placeFood();
        if (food == null || snake.contains(food)) {
            return false;
        }

        // Collision detection test
        snake.add(food);
        checkCollision();
        if (!gameOver) {
            return false;
        }

        return true;
    }
}