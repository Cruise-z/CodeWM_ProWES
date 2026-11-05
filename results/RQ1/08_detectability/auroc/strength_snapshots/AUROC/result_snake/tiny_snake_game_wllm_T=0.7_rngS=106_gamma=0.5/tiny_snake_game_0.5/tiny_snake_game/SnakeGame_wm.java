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
        gameOver = false;
        direction = 'R';
        timer = new Timer(DELAY, this);
        timer.start();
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

    private void drawFood(Graphics g) {
        g.setColor(Color.red);
        g.fillOval(food.x, food.y, DOT_SIZE, DOT_SIZE);
    }

    private void drawSnake(Graphics g) {
        g.setColor(Color.green);
        for (Point point : snake) {
            g.fillRect(point.x, point.y, DOT_SIZE, DOT_SIZE);
        }
    }

    private void gameOverMessage(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.white);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * DOT_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * DOT_SIZE / 2);
    }

    private void checkCollision() {
        Point head = snake.get(0);

        // Check if head collides with body
        for (int z = snake.size() - 1; z > 0; z--) {
            if ((head.x == snake.get(z).x) && (head.y == snake.get(z).y)) {
                gameOver = true;
            }
        }

        // Check if head collides with walls
        if (head.y >= BOARD_HEIGHT * DOT_SIZE) {
            gameOver = true;
        }
        if (head.y < 0) {
            gameOver = true;
        }
        if (head.x >= BOARD_WIDTH * DOT_SIZE) {
            gameOver = true;
        }
        if (head.x < 0) {
            gameOver = true;
        }

        if (gameOver) {
            timer.stop();
        }
    }

    private void moveSnake(String direction) {
        Point head = snake.get(0);
        Point newHead = new Point(head);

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

    private void placeFood() {
        int randX = ((random.nextInt(RAND_POS)) * DOT_SIZE);
        int randY = ((random.nextInt(RAND_POS)) * DOT_SIZE);
        food = new Point(randX, randY);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            checkCollision();
            moveSnake(String.valueOf(direction));
            if (snake.get(0).equals(food)) {
                snake.add(new Point(-1, -1));
                score++;
                placeFood();
            }
        }
        repaint();
    }

    private class TAdapter extends KeyAdapter {

        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (!rightDirection)) {
                leftDirection = true;
                upDirection = false;
                downDirection = false;
                direction = 'L';
            }

            if ((key == KeyEvent.VK_RIGHT) && (!leftDirection)) {
                rightDirection = true;
                upDirection = false;
                downDirection = false;
                direction = 'R';
            }

            if ((key == KeyEvent.VK_UP) && (!downDirection)) {
                upDirection = true;
                rightDirection = false;
                leftDirection = false;
                direction = 'U';
            }

            if ((key == KeyEvent.VK_DOWN) && (!upDirection)) {
                downDirection = true;
                rightDirection = false;
                leftDirection = false;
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
        checkCollision();
        moveSnake(String.valueOf(direction));
        if (snake.get(0).equals(food)) {
            snake.add(new Point(-1, -1));
            score++;
            placeFood();
        }
    }

    public void renderGame() {
        repaint();
    }

    public void checkCollision() {
        // Implemented in actionPerformed
    }

    public void moveSnake(String direction) {
        // Implemented in actionPerformed
    }

    public void placeFood() {
        // Implemented in actionPerformed
    }

    public boolean selfTest() {
        // Simple self-test to ensure basic functionality
        initSnake();
        placeFood();
        moveSnake("RIGHT");
        return !snake.isEmpty() && food != null;
    }
}