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
    private static final int RAND_POS = ALL_DOTS - 1;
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
                game.startGame();
            });
        }
    }

    public SnakeGame(boolean inGraphicsMode) {
        this.inGraphicsMode = inGraphicsMode;
        initGame();
    }

    private void initGame() {
        score = 0;
        gameOver = false;
        direction = RIGHT;

        snake.clear();
        snake.add(new Point(WIDTH / 2, HEIGHT / 2));

        placeFood();

        if (inGraphicsMode) {
            JFrame frame = new JFrame("Snake Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(this);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            addKeyListener(new TAdapter());
            setFocusable(true);
            setPreferredSize(new Dimension(WIDTH * TILE_SIZE, HEIGHT * TILE_SIZE));

            timer = new Timer(DELAY, this);
            timer.start();
        }
    }

    public void startGame() {
        if (!inGraphicsMode) {
            timer = new Timer(DELAY, this);
            timer.start();
        }
    }

    public void updateGame() {
        if (!gameOver) {
            checkCollision();
            moveSnake(direction);
            if (snake.get(0).equals(food)) {
                score++;
                placeFood();
            }
        }
    }

    public void renderGame() {
        if (inGraphicsMode) {
            repaint();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (!gameOver) {
            draw(g);
        } else {
            gameOver(g);
        }
    }

    private void draw(Graphics g) {
        g.setColor(Color.RED);
        g.fillRect(food.x * TILE_SIZE, food.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);

        for (Point point : snake) {
            g.setColor(Color.GREEN);
            g.fillRect(point.x * TILE_SIZE, point.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
        }

        Toolkit.getDefaultToolkit().sync();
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
        for (int z = snake.size() - 1; z > 0; z--) {
            if ((snake.get(0).x == snake.get(z).x) && (snake.get(0).y == snake.get(z).y)) {
                gameOver = true;
            }
        }

        if (snake.get(0).y >= HEIGHT || snake.get(0).y < 0 || snake.get(0).x >= WIDTH || snake.get(0).x < 0) {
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
        snake.remove(snake.size() - 1);
    }

    public void placeFood() {
        Random rand = new Random();
        int rX = rand.nextInt(RAND_POS);
        int rY = rand.nextInt(RAND_POS);
        food = new Point(rX, rY);
    }

    public void selfTest() {
        // Basic self-test for game mechanics
        initGame();
        moveSnake(RIGHT);
        updateGame();
        assert !gameOver : "Game over unexpectedly after initial move";

        // Simulate eating food
        food = new Point(snake.get(0).x + 1, snake.get(0).y);
        updateGame();
        assert score == 1 : "Score did not increase after eating food";

        // Simulate collision with wall
        while (snake.get(0).x < WIDTH - 1) {
            moveSnake(RIGHT);
            updateGame();
        }
        moveSnake(RIGHT);
        updateGame();
        assert gameOver : "Game did not end after hitting the wall";

        System.out.println("Self-test passed.");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
        }
        renderGame();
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