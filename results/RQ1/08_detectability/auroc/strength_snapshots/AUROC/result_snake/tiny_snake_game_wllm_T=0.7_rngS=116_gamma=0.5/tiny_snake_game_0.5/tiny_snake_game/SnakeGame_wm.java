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
    private static final int DELAY = 150;
    private static final int FOOD_QUANTITY = 1;

    private int[][] gameBoard;
    private int score;
    private boolean gameOver;
    private List<Point> snake;
    private List<Point> foodList;
    private Random random;
    private Timer timer;
    private Direction direction;
    private boolean headlessMode;

    public SnakeGame(boolean headlessMode) {
        this.headlessMode = headlessMode;
        gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
        snake = new ArrayList<>();
        foodList = new ArrayList<>();
        random = new Random();
        direction = Direction.RIGHT;
        score = 0;
        gameOver = false;
        initGame();
    }

    public static void main(String[] args) {
        boolean headlessMode = args.length > 0 && args[0].equals("headless");
        SwingUtilities.invokeLater(() -> {
            SnakeGame game = new SnakeGame(headlessMode);
            game.startGame();
        });
    }

    public void startGame() {
        if (!headlessMode) {
            JFrame frame = new JFrame("Snake Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.addKeyListener(new TAdapter());
            frame.getContentPane().add(this);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        }
        timer = new Timer(DELAY, new GameCycle());
        timer.start();
    }

    public void updateGame() {
        if (gameOver) {
            timer.stop();
            return;
        }

        moveSnake(direction);
        checkCollision();
        if (foodList.isEmpty()) {
            placeFood();
        }
    }

    public void renderGame() {
        if (headlessMode) {
            printBoard();
        } else {
            repaint();
        }
    }

    public void checkCollision() {
        Point head = snake.get(0);

        // Check for collision with walls
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
            return;
        }

        // Check for collision with itself
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
                return;
            }
        }

        // Check for eating food
        List<Point> foodToRemove = new ArrayList<>();
        for (Point food : foodList) {
            if (head.equals(food)) {
                score++;
                snake.add(new Point(-1, -1)); // Add a new segment to the snake
                foodToRemove.add(food);
            }
        }
        foodList.removeAll(foodToRemove);
    }

    public void moveSnake(Direction direction) {
        Point head = snake.get(0);
        Point newHead = switch (direction) {
            case UP -> new Point(head.x, head.y - 1);
            case DOWN -> new Point(head.x, head.y + 1);
            case LEFT -> new Point(head.x - 1, head.y);
            case RIGHT -> new Point(head.x + 1, head.y);
        };

        snake.add(0, newHead);
        snake.remove(snake.size() - 1);
    }

    public void placeFood() {
        while (foodList.size() < FOOD_QUANTITY) {
            int x = random.nextInt(BOARD_WIDTH);
            int y = random.nextInt(BOARD_HEIGHT);
            Point food = new Point(x, y);
            if (!snake.contains(food)) {
                foodList.add(food);
            }
        }
    }

    public boolean selfTest() {
        // Simple self-test to ensure basic functionality
        SnakeGame testGame = new SnakeGame(true);
        testGame.placeFood();
        testGame.moveSnake(Direction.RIGHT);
        testGame.checkCollision();
        return !testGame.gameOver && testGame.snake.size() == 2 && testGame.score == 1;
    }

    @Override
    public void paintComponent(Graphics g) {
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
            g.fillRect(food.x * 10, food.y * 10, 10, 10);
        }

        for (Point segment : snake) {
            g.setColor(Color.GREEN);
            g.fillRect(segment.x * 10, segment.y * 10, 10, 10);
        }

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 14));
        g.drawString("Score: " + score, 5, 15);
    }

    private void gameOverMessage(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.RED);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * 10 - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * 10 / 2);
    }

    private void printBoard() {
        for (int y = 0; y < BOARD_HEIGHT; y++) {
            for (int x = 0; x < BOARD_WIDTH; x++) {
                if (snake.contains(new Point(x, y))) {
                    System.out.print("S ");
                } else if (foodList.contains(new Point(x, y))) {
                    System.out.print("F ");
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
        System.out.println("Score: " + score);
        System.out.println(gameOver ? "Game Over" : "");
    }

    private enum Direction {
        UP, DOWN, LEFT, RIGHT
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

    private class GameCycle implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            updateGame();
            renderGame();
        }
    }

    private void initGame() {
        snake.clear();
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        placeFood();
    }
}