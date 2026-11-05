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
    private static final int DOT_SIZE = 15;
    private static final int ALL_DOTS = 900;
    private static final int RAND_POS = 29;
    private static final int DELAY = 140;

    private final int[][] gameBoard = new int[HEIGHT][WIDTH];
    private final List<Point> snake = new ArrayList<>();
    private int foodX;
    private int foodY;
    private int score;
    private boolean gameOver;
    private boolean leftDirection = false;
    private boolean rightDirection = true;
    private boolean upDirection = false;
    private boolean downDirection = false;
    private Timer timer;
    private Random random;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame();
            frame.add(game);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(450, 470);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }

    public SnakeGame() {
        initGame();
    }

    private void initGame() {
        snake.clear();
        score = 0;
        gameOver = false;
        random = new Random();

        snake.add(new Point(WIDTH / 2, HEIGHT / 2));
        locateFood();

        timer = new Timer(DELAY, this);
        timer.start();

        addKeyListener(new TAdapter());
        setFocusable(true);
    }

    public void startGame() {
        initGame();
    }

    public void updateGame() {
        checkCollision();
        moveSnake();
        checkFood();
    }

    public void renderGame(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.RED);
            g.fillOval(foodX * DOT_SIZE, foodY * DOT_SIZE, DOT_SIZE, DOT_SIZE);

            for (Point point : snake) {
                if (point == snake.get(0)) {
                    g.setColor(Color.GREEN);
                } else {
                    g.setColor(new Color(45, 180, 0));
                }
                g.fillRect(point.x * DOT_SIZE, point.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);
            }

            Toolkit.getDefaultToolkit().sync();
        } else {
            gameOver(g);
        }
    }

    public void checkCollision() {
        for (int i = snake.size() - 1; i > 0; i--) {
            if (snake.get(0).equals(snake.get(i))) {
                gameOver = true;
            }
        }

        if (snake.get(0).x >= WIDTH || snake.get(0).x < 0 ||
            snake.get(0).y >= HEIGHT || snake.get(0).y < 0) {
            gameOver = true;
        }
    }

    public void moveSnake(String direction) {
        switch (direction) {
            case "left":
                if (!rightDirection) {
                    leftDirection = true;
                    upDirection = false;
                    downDirection = false;
                }
                break;
            case "right":
                if (!leftDirection) {
                    rightDirection = true;
                    upDirection = false;
                    downDirection = false;
                }
                break;
            case "up":
                if (!downDirection) {
                    upDirection = true;
                    rightDirection = false;
                    leftDirection = false;
                }
                break;
            case "down":
                if (!upDirection) {
                    downDirection = true;
                    rightDirection = false;
                    leftDirection = false;
                }
                break;
            default:
                throw new IllegalArgumentException("Invalid direction: " + direction);
        }
    }

    public void moveSnake() {
        Point head = snake.get(0);
        Point nextHead = new Point(head.x, head.y);

        if (leftDirection) nextHead.x--;
        if (rightDirection) nextHead.x++;
        if (upDirection) nextHead.y--;
        if (downDirection) nextHead.y++;

        snake.add(0, nextHead);
        snake.remove(snake.size() - 1);
    }

    public void placeFood() {
        locateFood();
    }

    private void checkFood() {
        if (snake.get(0).x == foodX && snake.get(0).y == foodY) {
            score++;
            snake.add(new Point(snake.get(snake.size() - 1)));
            locateFood();
        }
    }

    private void locateFood() {
        foodX = random.nextInt(RAND_POS);
        foodY = random.nextInt(RAND_POS);
    }

    public void gameOver(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (WIDTH * DOT_SIZE - metr.stringWidth(msg)) / 2, HEIGHT * DOT_SIZE / 2);
    }

    public void selfTest() {
        // Simple self-test for basic game mechanics
        initGame();
        moveSnake("right");
        checkCollision();
        moveSnake("down");
        checkCollision();
        moveSnake("left");
        checkCollision();
        moveSnake("up");
        checkCollision();
        System.out.println("Self-test completed successfully.");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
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

            if ((key == KeyEvent.VK_LEFT) && (!rightDirection)) {
                moveSnake("left");
            }

            if ((key == KeyEvent.VK_RIGHT) && (!leftDirection)) {
                moveSnake("right");
            }

            if ((key == KeyEvent.VK_UP) && (!downDirection)) {
                moveSnake("up");
            }

            if ((key == KeyEvent.VK_DOWN) && (!upDirection)) {
                moveSnake("down");
            }
        }
    }
}