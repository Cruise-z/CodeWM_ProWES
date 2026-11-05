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
    private int score;
    private boolean gameOver;
    private Timer timer;
    private List<Point> snake;
    private Point food;
    private char direction;
    private boolean inGame;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame();
            frame.add(game);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            game.startGame();
        });
    }

    public SnakeGame() {
        initGame();
    }

    private void initGame() {
        snake = new ArrayList<>();
        snake.add(new Point(5, 5));
        direction = 'R';
        inGame = true;
        gameOver = false;
        score = 0;
        placeFood();

        setFocusable(true);
        addKeyListener(new TAdapter());
        setBackground(Color.black);
        setDoubleBuffered(true);

        timer = new Timer(DELAY, this);
        timer.start();
    }

    public void startGame() {
        initGame();
    }

    public void updateGame() {
        if (!inGame) {
            return;
        }

        checkCollision();
        moveSnake(direction);
        checkFoodCollision();
    }

    public void renderGame() {
        Graphics g = this.getGraphics();
        draw(g);
        g.dispose();
    }

    private void draw(Graphics g) {
        if (inGame) {
            g.setColor(Color.red);
            g.fillOval(food.x * DOT_SIZE, food.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);

            for (Point point : snake) {
                g.setColor(Color.green);
                g.fillRect(point.x * DOT_SIZE, point.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);
            }

            Toolkit.getDefaultToolkit().sync();
        } else {
            gameOver(g);
        }
    }

    private void gameOver(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.white);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * DOT_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * DOT_SIZE / 2);
    }

    public void checkCollision() {
        Point head = snake.get(0);

        // Check for collision with body
        for (int i = snake.size() - 1; i > 0; i--) {
            if ((head.x == snake.get(i).x) && (head.y == snake.get(i).y)) {
                inGame = false;
            }
        }

        // Check for collision with walls
        if (head.x >= BOARD_WIDTH || head.x < 0 || head.y >= BOARD_HEIGHT || head.y < 0) {
            inGame = false;
        }

        if (!inGame) {
            timer.stop();
        }
    }

    public void moveSnake(char direction) {
        Point head = snake.get(0);
        Point newHead = switch (direction) {
            case 'U' -> new Point(head.x, head.y - 1);
            case 'D' -> new Point(head.x, head.y + 1);
            case 'L' -> new Point(head.x - 1, head.y);
            case 'R' -> new Point(head.x + 1, head.y);
            default -> throw new IllegalStateException("Unexpected direction: " + direction);
        };

        snake.add(0, newHead);
        snake.remove(snake.size() - 1);
    }

    public void placeFood() {
        Random rand = new Random();
        int x = rand.nextInt(RAND_POS);
        int y = rand.nextInt(RAND_POS);
        food = new Point(x, y);
    }

    private void checkFoodCollision() {
        Point head = snake.get(0);
        if (head.x == food.x && head.y == food.y) {
            score++;
            placeFood();
            snake.add(new Point(-1, -1)); // Add a new segment to the snake
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (inGame) {
            updateGame();
        }
        renderGame();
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
        // Basic self-test to ensure the game can start and handle basic operations
        initGame();
        moveSnake('R');
        checkCollision();
        checkFoodCollision();
        return inGame && !gameOver;
    }
}