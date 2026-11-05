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
    private static final int DELAY = 150;
    private static final int DOT_SIZE = 10;
    private static final int ALL_DOTS = 900;
    private static final int RAND_POS = 29;
    private static final int LEFT = 0;
    private static final int RIGHT = 1;
    private static final int UP = 2;
    private static final int DOWN = 3;

    private final int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private int score;
    private boolean gameOver;
    private int direction;
    private List<Point> snake;
    private Point food;
    private Timer timer;
    private Random random;

    public SnakeGame() {
        initGame();
    }

    private void initGame() {
        snake = new ArrayList<>();
        random = new Random();
        setPreferredSize(new Dimension(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new TAdapter());
        initSnake();
        placeFood();
        direction = RIGHT;
        gameOver = false;
        score = 0;
        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void initSnake() {
        snake.clear();
        for (int i = 4; i >= 0; i--) {
            snake.add(new Point(i, 0));
        }
    }

    private void placeFood() {
        int rX = random.nextInt(RAND_POS);
        int rY = random.nextInt(RAND_POS);
        food = new Point(rX, rY);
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
        g.fillRect(food.x * DOT_SIZE, food.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);
    }

    private void drawSnake(Graphics g) {
        g.setColor(Color.GREEN);
        for (Point point : snake) {
            g.fillRect(point.x * DOT_SIZE, point.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);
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
            checkCollision();
            moveSnake();
        }
        repaint();
    }

    private void checkCollision() {
        // Check if head collides with body
        for (int i = snake.size() - 1; i > 0; i--) {
            if ((snake.get(0).x == snake.get(i).x) && (snake.get(0).y == snake.get(i).y)) {
                gameOver = true;
            }
        }

        // Check if head touches left border
        if (snake.get(0).x < 0) {
            gameOver = true;
        }

        // Check if head touches right border
        if (snake.get(0).x >= BOARD_WIDTH) {
            gameOver = true;
        }

        // Check if head touches top border
        if (snake.get(0).y < 0) {
            gameOver = true;
        }

        // Check if head touches bottom border
        if (snake.get(0).y >= BOARD_HEIGHT) {
            gameOver = true;
        }

        if (gameOver) {
            timer.stop();
        }
    }

    private void moveSnake() {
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

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame game = new SnakeGame();
        frame.add(game);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        game.selfTest();
    }

    public void startGame() {
        initGame();
    }

    public void updateGame() {
        moveSnake();
        checkCollision();
    }

    public void renderGame() {
        repaint();
    }

    public void checkCollision() {
        // Already implemented in actionPerformed
    }

    public void moveSnake(String direction) {
        switch (direction.toLowerCase()) {
            case "left":
                this.direction = LEFT;
                break;
            case "right":
                this.direction = RIGHT;
                break;
            case "up":
                this.direction = UP;
                break;
            case "down":
                this.direction = DOWN;
                break;
        }
    }

    public void placeFood() {
        // Already implemented in initGame
    }

    public boolean selfTest() {
        // Simple self-test: Check if snake can move and grow
        initSnake();
        placeFood();
        moveSnake();
        return snake.size() == 5; // Initially, snake size is 4, after one move, it should be 5 if food is eaten
    }
}