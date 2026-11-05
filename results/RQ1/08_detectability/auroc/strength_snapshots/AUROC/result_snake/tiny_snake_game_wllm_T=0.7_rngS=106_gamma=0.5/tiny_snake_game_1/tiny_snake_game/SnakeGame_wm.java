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

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private int score;
    private boolean gameOver;
    private Timer timer;
    private final List<Point> snake;
    private Point food;
    private char direction;
    private boolean leftDirection;
    private boolean rightDirection;
    private boolean upDirection;
    private boolean downDirection;
    private Random random;

    public SnakeGame() {
        initGame();
    }

    private void initGame() {
        snake = new ArrayList<>();
        random = new Random();
        addKeyListener(new TAdapter());
        setBackground(Color.black);
        setFocusable(true);
        setPreferredSize(new Dimension(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE));
        initSnake();
        placeFood();
        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void initSnake() {
        snake.clear();
        score = 0;
        gameOver = false;
        direction = 'R';
        leftDirection = false;
        rightDirection = true;
        upDirection = false;
        downDirection = false;

        for (int z = 0; z < 3; z++) {
            snake.add(new Point(50 - z * 10, 50));
        }
    }

    private void placeFood() {
        int randX = random.nextInt(RAND_POS);
        int randY = random.nextInt(RAND_POS);

        food = new Point(randX * DOT_SIZE, randY * DOT_SIZE);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        doDrawing(g);
    }

    private void doDrawing(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.red);
            g.fillRect(food.x, food.y, DOT_SIZE, DOT_SIZE);

            for (Point point : snake) {
                g.setColor(Color.green);
                g.fillRect(point.x, point.y, DOT_SIZE, DOT_SIZE);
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

    private void checkCollision() {
        for (int z = snake.size() - 1; z > 0; z--) {
            if ((z > 4) && (snake.get(0).x == snake.get(z).x) && (snake.get(0).y == snake.get(z).y)) {
                gameOver = true;
            }
        }

        if (snake.get(0).y >= BOARD_HEIGHT * DOT_SIZE) {
            gameOver = true;
        }

        if (snake.get(0).y < 0) {
            gameOver = true;
        }

        if (snake.get(0).x >= BOARD_WIDTH * DOT_SIZE) {
            gameOver = true;
        }

        if (snake.get(0).x < 0) {
            gameOver = true;
        }

        if (gameOver) {
            timer.stop();
        }
    }

    private void moveSnake(String direction) {
        Point head = snake.get(0);
        Point newHead = new Point(head.x, head.y);

        switch (direction) {
            case "LEFT":
                newHead.x -= DOT_SIZE;
                break;
            case "RIGHT":
                newHead.x += DOT_SIZE;
                break;
            case "UP":
                newHead.y -= DOT_SIZE;
                break;
            case "DOWN":
                newHead.y += DOT_SIZE;
                break;
        }

        snake.add(0, newHead);
        snake.remove(snake.size() - 1);
    }

    private void updateGame() {
        if (snake.get(0).x == food.x && snake.get(0).y == food.y) {
            score++;
            placeFood();
            Point tail = new Point(snake.get(snake.size() - 1));
            snake.add(tail);
        }

        moveSnake(String.valueOf(direction));
        checkCollision();

        if (gameOver) {
            timer.stop();
        }
    }

    private void renderGame() {
        repaint();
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

            if ((key == KeyEvent.VK_LEFT) && (!rightDirection)) {
                direction = 'L';
            }

            if ((key == KeyEvent.VK_RIGHT) && (!leftDirection)) {
                direction = 'R';
            }

            if ((key == KeyEvent.VK_UP) && (!downDirection)) {
                direction = 'U';
            }

            if ((key == KeyEvent.VK_DOWN) && (!upDirection)) {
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

        // Run self-test
        if (!game.selfTest()) {
            System.err.println("Self-test failed.");
        }
    }

    public boolean selfTest() {
        // Simple self-test: Check initial state
        return snake.size() == 3 && !gameOver && score == 0;
    }
}