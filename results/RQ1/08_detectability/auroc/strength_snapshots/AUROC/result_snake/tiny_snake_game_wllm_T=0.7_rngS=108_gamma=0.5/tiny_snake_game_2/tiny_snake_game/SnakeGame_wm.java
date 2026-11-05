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
    private static final int BOARD_WIDTH = 30;
    private static final int BOARD_HEIGHT = 30;
    private static final int DOT_SIZE = 10;
    private static final int ALL_DOTS = 900;
    private static final int RAND_POS = 29;
    private static final int DELAY = 140;

    private final int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private int score;
    private boolean gameOver;
    private char direction;
    private boolean inGame;
    private Timer timer;
    private Random random;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame();
            frame.add(game);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            frame.setResizable(false);
        });
    }

    public SnakeGame() {
        initGame();
    }

    private void initGame() {
        snake.clear();
        score = 0;
        gameOver = false;
        direction = 'R';
        inGame = true;
        random = new Random();

        snake.add(new Point(50, 50));
        locateFood();

        timer = new Timer(DELAY, this);
        timer.start();

        addKeyListener(new TAdapter());
        setFocusable(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (inGame) {
            updateGame();
            checkCollision();
        }
        repaint();
    }

    public void startGame() {
        initGame();
    }

    public void updateGame() {
        if (!gameOver) {
            moveSnake(direction);
            checkFoodCollision();
        }
    }

    public void renderGame() {
        // This method is implicitly handled by the paintComponent method in Swing
    }

    public void checkCollision() {
        // Check for collision with the board boundaries
        Point head = snake.get(0);
        if (head.x >= BOARD_WIDTH || head.x < 0 || head.y >= BOARD_HEIGHT || head.y < 0) {
            gameOver = true;
        }

        // Check for collision with the snake itself
        for (int i = snake.size() - 1; i > 0; i--) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
            }
        }

        if (gameOver) {
            timer.stop();
        }
    }

    public void moveSnake(String direction) {
        switch (direction) {
            case "L":
                moveLeft();
                break;
            case "R":
                moveRight();
                break;
            case "U":
                moveUp();
                break;
            case "D":
                moveDown();
                break;
        }
    }

    private void moveLeft() {
        Point head = snake.get(0);
        snake.add(0, new Point(head.x - DOT_SIZE, head.y));
        snake.remove(snake.size() - 1);
    }

    private void moveRight() {
        Point head = snake.get(0);
        snake.add(0, new Point(head.x + DOT_SIZE, head.y));
        snake.remove(snake.size() - 1);
    }

    private void moveUp() {
        Point head = snake.get(0);
        snake.add(0, new Point(head.x, head.y - DOT_SIZE));
        snake.remove(snake.size() - 1);
    }

    private void moveDown() {
        Point head = snake.get(0);
        snake.add(0, new Point(head.x, head.y + DOT_SIZE));
        snake.remove(snake.size() - 1);
    }

    public void placeFood() {
        locateFood();
    }

    private void checkFoodCollision() {
        Point head = snake.get(0);
        if (head.equals(food)) {
            score++;
            locateFood();
            growSnake();
        }
    }

    private void locateFood() {
        int randX = ((random.nextInt(RAND_POS) * DOT_SIZE));
        int randY = ((random.nextInt(RAND_POS) * DOT_SIZE));
        food = new Point(randX, randY);
    }

    private void growSnake() {
        Point tail = snake.get(snake.size() - 1);
        snake.add(new Point(tail));
    }

    public boolean selfTest() {
        // Simple self-test to ensure basic functionality
        initGame();
        moveSnake("R");
        moveSnake("R");
        moveSnake("R");
        moveSnake("U");
        moveSnake("U");
        moveSnake("U");
        return !gameOver && snake.size() == 4;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (inGame) {
            drawFood(g);
            drawSnake(g);
            Toolkit.getDefaultToolkit().sync();
        } else {
            gameOverMessage(g);
        }
    }

    private void drawFood(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(food.x, food.y, DOT_SIZE, DOT_SIZE);
    }

    private void drawSnake(Graphics g) {
        for (Point point : snake) {
            g.setColor(Color.GREEN);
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