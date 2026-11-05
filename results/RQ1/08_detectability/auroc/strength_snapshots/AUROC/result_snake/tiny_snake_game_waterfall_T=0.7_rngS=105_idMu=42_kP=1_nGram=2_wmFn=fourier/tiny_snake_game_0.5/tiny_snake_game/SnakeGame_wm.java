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
    private Timer timer;
    private Random random;

    public SnakeGame() {
        initGame();
    }

    private void initGame() {
        setPreferredSize(new Dimension(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE));
        setBackground(Color.black);
        setFocusable(true);
        addKeyListener(new TAdapter());
        initSnake();
        placeFood();
        gameOver = false;
        direction = 'R';
        timer = new Timer(DELAY, this);
        timer.start();
        random = new Random();
        score = 0;
    }

    private void initSnake() {
        snake.clear();
        for (int z = 0; z < 3; z++) {
            snake.add(new Point(50 - z * 10, 50));
        }
    }

    @Override
    public void paintComponent(Graphics g) {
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
            g.setColor(Color.green);
            g.fillRect(point.x, point.y, DOT_SIZE, DOT_SIZE);
        }
    }

    private void drawFood(Graphics g) {
        g.setColor(Color.red);
        g.fillOval(food.x, food.y, DOT_SIZE, DOT_SIZE);
    }

    private void gameOverMessage(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.white);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * DOT_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * DOT_SIZE / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            checkCollision();
            moveSnake(direction);
            if (snake.get(0).equals(food)) {
                score++;
                placeFood();
            }
        }
        repaint();
    }

    private void checkCollision() {
        Point head = snake.get(0);

        // Check if snake hits itself
        for (int z = 1; z < snake.size(); z++) {
            if (head.equals(snake.get(z))) {
                gameOver = true;
            }
        }

        // Check if snake hits the border
        if (head.x < 0 || head.x >= BOARD_WIDTH * DOT_SIZE || head.y < 0 || head.y >= BOARD_HEIGHT * DOT_SIZE) {
            gameOver = true;
        }

        if (gameOver) {
            timer.stop();
        }
    }

    private void moveSnake(char direction) {
        Point head = snake.get(0);
        Point newHead = switch (direction) {
            case 'U' -> new Point(head.x, head.y - DOT_SIZE);
            case 'D' -> new Point(head.x, head.y + DOT_SIZE);
            case 'L' -> new Point(head.x - DOT_SIZE, head.y);
            case 'R' -> new Point(head.x + DOT_SIZE, head.y);
            default -> throw new IllegalStateException("Unexpected value: " + direction);
        };

        snake.add(0, newHead);
        snake.remove(snake.size() - 1);
    }

    private void placeFood() {
        int randX = random.nextInt(RAND_POS) * DOT_SIZE;
        int randY = random.nextInt(RAND_POS) * DOT_SIZE;
        food = new Point(randX, randY);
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
        timer.restart();
    }

    public void renderGame() {
        repaint();
    }

    public void checkCollision() {
        checkCollision();
    }

    public void moveSnake(String direction) {
        moveSnake(direction.charAt(0));
    }

    public void placeFood() {
        placeFood();
    }

    public boolean selfTest() {
        // Simple self-test: Check if snake can move and eat food
        initSnake();
        placeFood();
        moveSnake('R');
        if (snake.get(0).equals(food)) {
            score++;
            placeFood();
        }
        return score == 1;
    }
}