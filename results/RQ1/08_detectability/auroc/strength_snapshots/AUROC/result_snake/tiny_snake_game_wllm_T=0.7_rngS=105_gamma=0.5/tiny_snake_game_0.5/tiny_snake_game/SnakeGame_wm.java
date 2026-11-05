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

        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void initSnake() {
        snake.clear();
        score = 0;
        gameOver = false;
        direction = 'R';

        for (int z = 0; z < 3; z++) {
            snake.add(new Point(50 - z * 10, 50));
        }
    }

    private void placeFood() {
        random = new Random();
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
        for (Point point : snake) {
            g.setColor(Color.green);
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

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            checkCollision();
            moveSnake(direction);
            checkFoodCollision();
        }

        repaint();
    }

    private void checkCollision() {
        // Check if head collides with body
        for (int z = snake.size() - 1; z > 0; z--) {
            if ((z > 4) && (snake.get(z).x == snake.get(0).x) && (snake.get(z).y == snake.get(0).y)) {
                gameOver = true;
            }
        }

        // Check if head collides with border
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

    private void moveSnake(char direction) {
        Point head = new Point(snake.get(0));

        switch (direction) {
            case 'U':
                head.y -= DOT_SIZE;
                break;
            case 'D':
                head.y += DOT_SIZE;
                break;
            case 'L':
                head.x -= DOT_SIZE;
                break;
            case 'R':
                head.x += DOT_SIZE;
                break;
        }

        snake.add(0, head);
        snake.remove(snake.size() - 1);
    }

    private void checkFoodCollision() {
        if (snake.get(0).equals(food)) {
            score++;
            placeFood();
            snake.add(new Point(-1, -1)); // Add a new segment to the snake
        }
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

        // Run self-test
        if (!game.selfTest()) {
            System.err.println("Self-test failed!");
        }
    }

    public void startGame() {
        initGame();
    }

    public void updateGame() {
        checkCollision();
        moveSnake(direction);
        checkFoodCollision();
    }

    public void renderGame() {
        repaint();
    }

    public void checkCollision() {
        // Already implemented in actionPerformed
    }

    public void moveSnake(String direction) {
        this.direction = direction.charAt(0);
    }

    public void placeFood() {
        placeFood();
    }

    public boolean selfTest() {
        // Basic self-test: Initialize game, place food, move snake, check collision
        initSnake();
        placeFood();
        moveSnake('R');
        checkCollision();

        return !gameOver && snake.size() == 4; // Snake should have grown by one segment
    }
}