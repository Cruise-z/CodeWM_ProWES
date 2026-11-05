import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SnakeGame {

    private static final int BOARD_WIDTH = 30;
    private static final int BOARD_HEIGHT = 30;
    private static final int DELAY = 140;
    private static final int FOOD_SIZE = 10;
    private static final int INITIAL_SNAKE_SIZE = 3;

    private int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private int score;
    private boolean gameOver;
    private List<Point> snake;
    private Point food;
    private Timer timer;
    private String direction;
    private Random random;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame();
            frame.add(game);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(BOARD_WIDTH * FOOD_SIZE, BOARD_HEIGHT * FOOD_SIZE);
            frame.setVisible(true);
            game.startGame();
        });
    }

    public SnakeGame() {
        snake = new ArrayList<>();
        random = new Random();
        initSnake();
        placeFood();
        gameOver = false;
        score = 0;
        direction = "RIGHT";
        addKeyListener(new TAdapter());
        setFocusable(true);
        setPreferredSize(new Dimension(BOARD_WIDTH * FOOD_SIZE, BOARD_HEIGHT * FOOD_SIZE));
    }

    private void initSnake() {
        snake.clear();
        for (int i = 0; i < INITIAL_SNAKE_SIZE; i++) {
            snake.add(new Point(INITIAL_SNAKE_SIZE - i - 1, 0));
        }
    }

    public void startGame() {
        timer = new Timer(DELAY, new GameCycle());
        timer.start();
    }

    public void updateGame() {
        moveSnake(direction);
        checkCollision();
        if (snake.get(0).equals(food)) {
            score++;
            placeFood();
        }
    }

    public void renderGame(Graphics g) {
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
        g.fillOval(food.x * FOOD_SIZE, food.y * FOOD_SIZE, FOOD_SIZE, FOOD_SIZE);
    }

    private void drawSnake(Graphics g) {
        g.setColor(Color.GREEN);
        for (Point point : snake) {
            g.fillRect(point.x * FOOD_SIZE, point.y * FOOD_SIZE, FOOD_SIZE, FOOD_SIZE);
        }
    }

    private void gameOverMessage(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * FOOD_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * FOOD_SIZE / 2);
    }

    public void checkCollision() {
        Point head = snake.get(0);
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
            }
        }
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
        }
    }

    public void moveSnake(String direction) {
        if (gameOver) {
            return;
        }
        Point head = new Point(snake.get(0));
        switch (direction) {
            case "UP":
                head.y--;
                break;
            case "DOWN":
                head.y++;
                break;
            case "LEFT":
                head.x--;
                break;
            case "RIGHT":
                head.x++;
                break;
        }
        snake.add(0, head);
        snake.remove(snake.size() - 1);
    }

    public void placeFood() {
        int x = random.nextInt(BOARD_WIDTH);
        int y = random.nextInt(BOARD_HEIGHT);
        food = new Point(x, y);
    }

    public boolean selfTest() {
        // Simple test to ensure the snake can move and grow
        initSnake();
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        placeFood();
        snake.add(0, new Point(snake.get(0).x + 1, snake.get(0).y));
        return snake.size() == INITIAL_SNAKE_SIZE + 1 && score == 1;
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (!direction.equals("RIGHT"))) {
                direction = "LEFT";
            }

            if ((key == KeyEvent.VK_RIGHT) && (!direction.equals("LEFT"))) {
                direction = "RIGHT";
            }

            if ((key == KeyEvent.VK_UP) && (!direction.equals("DOWN"))) {
                direction = "UP";
            }

            if ((key == KeyEvent.VK_DOWN) && (!direction.equals("UP"))) {
                direction = "DOWN";
            }
        }
    }

    private class GameCycle implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (!gameOver) {
                updateGame();
            }
            repaint();
        }
    }
}