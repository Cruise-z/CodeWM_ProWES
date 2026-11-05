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
    private static final int BOARD_WIDTH = 20;
    private static final int BOARD_HEIGHT = 20;
    private static final int DELAY = 150;
    private static final int FOOD_QUANTITY = 1;

    private int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private int score;
    private boolean gameOver;
    private List<Point> snake;
    private List<Point> foodList;
    private Random random;
    private Timer timer;
    private Direction direction;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame snakeGame = new SnakeGame();
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setResizable(false);
            frame.add(snakeGame);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            snakeGame.startGame();
        });
    }

    public SnakeGame() {
        initGame();
    }

    private void initGame() {
        snake = new ArrayList<>();
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        direction = Direction.RIGHT;
        random = new Random();
        score = 0;
        gameOver = false;
        foodList = new ArrayList<>();
        placeFood();

        addKeyListener(new TAdapter());
        setFocusable(true);
        setBackground(Color.BLACK);
        setPreferredSize(new Dimension(BOARD_WIDTH * 20, BOARD_HEIGHT * 20));

        timer = new Timer(DELAY, new GameCycle());
        timer.start();
    }

    public void startGame() {
        // Initialize game state
        initGame();
        timer.start();
    }

    public void updateGame() {
        if (gameOver) {
            timer.stop();
            return;
        }

        moveSnake(direction);

        for (Point food : foodList) {
            if (snake.get(0).equals(food)) {
                snake.add(new Point(-1, -1)); // Grow snake
                score++;
                foodList.remove(food);
                placeFood();
                break;
            }
        }

        checkCollision();
    }

    public void renderGame() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    private void draw(Graphics g) {
        if (gameOver) {
            gameOverMessage(g);
            return;
        }

        for (Point food : foodList) {
            g.setColor(Color.RED);
            g.fillRect(food.x * 20, food.y * 20, 20, 20);
        }

        for (Point bodyPart : snake) {
            g.setColor(Color.GREEN);
            g.fillRect(bodyPart.x * 20, bodyPart.y * 20, 20, 20);
        }

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 20);
    }

    public void checkCollision() {
        // Check for head collision with body or walls
        for (int i = 1; i < snake.size(); i++) {
            if (snake.get(i).equals(snake.get(0))) {
                gameOver = true;
            }
        }

        if (snake.get(0).x < 0 || snake.get(0).x >= BOARD_WIDTH || snake.get(0).y < 0 || snake.get(0).y >= BOARD_HEIGHT) {
            gameOver = true;
        }
    }

    public void moveSnake(Direction direction) {
        Point head = new Point(snake.get(0));
        switch (direction) {
            case UP:
                head.y--;
                break;
            case DOWN:
                head.y++;
                break;
            case LEFT:
                head.x--;
                break;
            case RIGHT:
                head.x++;
                break;
        }
        snake.add(0, head);
        snake.remove(snake.size() - 1);
    }

    public void placeFood() {
        while (foodList.size() < FOOD_QUANTITY) {
            Point food = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
            if (!snake.contains(food) && !foodList.contains(food)) {
                foodList.add(food);
            }
        }
    }

    public boolean selfTest() {
        // Simple self-test to verify basic functionality
        initGame();
        moveSnake(Direction.RIGHT);
        moveSnake(Direction.UP);
        return snake.size() == 2 && snake.get(0).equals(new Point(BOARD_WIDTH / 2 + 1, BOARD_HEIGHT / 2 - 1));
    }

    private void gameOverMessage(Graphics g) {
        String message = "Game Over";
        Font font = new Font("Arial", Font.BOLD, 40);
        FontMetrics metrics = getFontMetrics(font);
        g.setColor(Color.RED);
        g.setFont(font);
        g.drawString(message, (getWidth() - metrics.stringWidth(message)) / 2, getHeight() / 2);

        String scoreMessage = "Score: " + score;
        Font scoreFont = new Font("Arial", Font.BOLD, 20);
        FontMetrics scoreMetrics = getFontMetrics(scoreFont);
        g.setColor(Color.WHITE);
        g.setFont(scoreFont);
        g.drawString(scoreMessage, (getWidth() - scoreMetrics.stringWidth(scoreMessage)) / 2, getHeight() / 2 + 50);
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (direction != Direction.RIGHT)) {
                direction = Direction.LEFT;
            }

            if ((key == KeyEvent.VK_RIGHT) && (direction != Direction.LEFT)) {
                direction = Direction.RIGHT;
            }

            if ((key == KeyEvent.VK_UP) && (direction != Direction.DOWN)) {
                direction = Direction.UP;
            }

            if ((key == KeyEvent.VK_DOWN) && (direction != Direction.UP)) {
                direction = Direction.DOWN;
            }
        }
    }

    private enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    private class GameCycle implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            updateGame();
            renderGame();
        }
    }
}