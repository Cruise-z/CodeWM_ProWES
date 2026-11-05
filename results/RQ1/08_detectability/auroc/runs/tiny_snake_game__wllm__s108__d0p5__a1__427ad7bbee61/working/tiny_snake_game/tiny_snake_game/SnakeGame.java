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
    private static final int BOARD_WIDTH = 30;
    private static final int BOARD_HEIGHT = 30;
    private static final int DELAY = 150;
    private static final int DOT_SIZE = 10;
    private static final int ALL_DOTS = 900;
    private static final int RAND_POS = 29;
    private static final int LEFT = 0;
    private static final int RIGHT = 1;
    private static final int UP = 2;
    private static final int DOWN = 3;

    // Game state variables
    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private int score = 0;
    private boolean gameOver = false;
    private Timer timer;
    private int snakeDirection = RIGHT;
    private final List<Point> snakePoints = new ArrayList<>();
    private Point foodPoint;
    private Random random;

    public SnakeGame() {
        initGame();
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame snakeGame = new SnakeGame();
            frame.add(snakeGame);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }

    private void initGame() {
        random = new Random();
        snakePoints.clear();
        score = 0;
        gameOver = false;
        snakeDirection = RIGHT;

        // Initialize snake position
        for (int i = 0; i < 3; i++) {
            snakePoints.add(new Point(50 - i * 10, 50));
        }

        locateFood();
        timer = new Timer(DELAY, this);
        timer.start();

        addKeyListener(new TAdapter());
        setFocusable(true);
    }

    private void startGame() {
        initGame();
    }

    private void updateGame() {
        if (!gameOver) {
            checkCollision();
            moveSnake(snakeDirection);
            checkFoodCollision();
        }
    }

    private void renderGame(Graphics g) {
        if (!gameOver) {
            drawFood(g);
            drawSnake(g);
            Toolkit.getDefaultToolkit().sync();
        } else {
            gameOverMessage(g);
        }
    }

    private void checkCollision() {
        // Check for collisions with the board edges
        Point head = snakePoints.get(0);
        if (head.x >= BOARD_WIDTH || head.x < 0 || head.y >= BOARD_HEIGHT || head.y < 0) {
            gameOver = true;
        }

        // Check for collisions with itself
        for (int i = snakePoints.size() - 1; i > 0; i--) {
            if ((head.x == snakePoints.get(i).x) && (head.y == snakePoints.get(i).y)) {
                gameOver = true;
            }
        }

        if (gameOver) {
            timer.stop();
        }
    }

    private void moveSnake(int direction) {
        Point head = new Point(snakePoints.get(0));
        switch (direction) {
            case LEFT:
                head.x -= DOT_SIZE;
                break;
            case RIGHT:
                head.x += DOT_SIZE;
                break;
            case UP:
                head.y -= DOT_SIZE;
                break;
            case DOWN:
                head.y += DOT_SIZE;
                break;
        }
        snakePoints.add(0, head);
        snakePoints.remove(snakePoints.size() - 1);
    }

    private void placeFood() {
        locateFood();
    }

    private void checkFoodCollision() {
        Point head = snakePoints.get(0);
        if ((head.x == foodPoint.x) && (head.y == foodPoint.y)) {
            score++;
            locateFood();
            snakePoints.add(new Point(-1, -1)); // Grow snake
        }
    }

    private void locateFood() {
        int randX = ((random.nextInt(RAND_POS) * DOT_SIZE));
        int randY = ((random.nextInt(RAND_POS) * DOT_SIZE));
        foodPoint = new Point(randX, randY);
    }

    private void drawFood(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(foodPoint.x, foodPoint.y, DOT_SIZE, DOT_SIZE);
    }

    private void drawSnake(Graphics g) {
        g.setColor(Color.GREEN);
        for (Point point : snakePoints) {
            g.fillRect(point.x, point.y, DOT_SIZE, DOT_SIZE);
        }
    }

    private void gameOverMessage(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * DOT_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * DOT_SIZE / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
        }
        repaint();
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (snakeDirection != RIGHT)) {
                snakeDirection = LEFT;
            }

            if ((key == KeyEvent.VK_RIGHT) && (snakeDirection != LEFT)) {
                snakeDirection = RIGHT;
            }

            if ((key == KeyEvent.VK_UP) && (snakeDirection != DOWN)) {
                snakeDirection = UP;
            }

            if ((key == KeyEvent.VK_DOWN) && (snakeDirection != UP)) {
                snakeDirection = DOWN;
            }
        }
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
    }

    public boolean selfTest() {
        // Basic self-test to ensure the game initializes correctly
        startGame();
        return !gameOver && snakePoints.size() == 3 && score == 0;
    }
}