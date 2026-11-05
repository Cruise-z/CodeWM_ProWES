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
    private int score = 0;
    private boolean gameOver = false;
    private boolean running = false;
    private int direction = RIGHT;
    private Timer timer;
    private List<Point> snake;
    private Point food;
    private Random random;

    public SnakeGame() {
        initGame();
    }

    private void initGame() {
        setPreferredSize(new Dimension(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE));
        setBackground(Color.black);
        setFocusable(true);
        addKeyListener(new TAdapter());

        snake = new ArrayList<>();
        random = new Random();

        placeSnake();
        placeFood();

        running = true;
        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void placeSnake() {
        snake.clear();
        for (int i = 4; i >= 0; i--) {
            snake.add(new Point(50 - i * DOT_SIZE, 50));
        }
    }

    private void placeFood() {
        int r = random.nextInt(RAND_POS);
        food = new Point((r * DOT_SIZE), (random.nextInt(RAND_POS) * DOT_SIZE));

        for (Point point : snake) {
            if (point.equals(food)) {
                placeFood();
            }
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
        g.setColor(Color.red);
        g.fillRect(food.x, food.y, DOT_SIZE, DOT_SIZE);

        for (Point point : snake) {
            g.setColor(Color.green);
            g.fillRect(point.x, point.y, DOT_SIZE, DOT_SIZE);
        }

        Toolkit.getDefaultToolkit().sync();
    }

    private void gameOver(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.white);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * DOT_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * DOT_SIZE / 2);
    }

    private void checkCollision() {
        Point head = snake.get(0);

        for (int z = snake.size() - 1; z > 0; z--) {
            if ((z > 4) && (head.equals(snake.get(z)))) {
                gameOver = true;
            }
        }

        if (head.x >= BOARD_WIDTH * DOT_SIZE) {
            gameOver = true;
        }

        if (head.y >= BOARD_HEIGHT * DOT_SIZE) {
            gameOver = true;
        }

        if (head.x < 0) {
            gameOver = true;
        }

        if (head.y < 0) {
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
        snake.add(0, head);

        if (head.equals(food)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            checkCollision();
            moveSnake();
        }

        repaint();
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

        // Self-test
        if (!game.selfTest()) {
            System.err.println("Self-test failed.");
        }
    }

    public boolean selfTest() {
        // Simple self-test to ensure basic functionality
        placeSnake();
        placeFood();
        moveSnake();
        checkCollision();
        return !gameOver && score == 1;
    }
}