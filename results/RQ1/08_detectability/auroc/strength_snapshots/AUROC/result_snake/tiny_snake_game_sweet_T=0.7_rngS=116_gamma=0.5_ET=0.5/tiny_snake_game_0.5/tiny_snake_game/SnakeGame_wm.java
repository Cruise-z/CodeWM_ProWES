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
        gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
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
            System.out.println("Score: " + score);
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
        }

        // Check for collision with itself
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
            }
        }

        // Check for collision with food
        for (Point food : foodList) {
            if (head.equals(food)) {
                score++;
                snake.add(new Point(-1, -1)); // Add a new segment to the snake
                foodList.remove(food);
                break;
            }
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
        for (int i = 0; i < FOOD_QUANTITY; i++) {
            Point food;
            do {
                food = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
            } while (snake.contains(food) || foodList.contains(food));
            foodList.add(food);
        }
    }

    public boolean selfTest() {
        // Simple test to check if the game can start and handle basic game mechanics
        startGame();
        moveSnake(Direction.UP);
        moveSnake(Direction.DOWN);
        moveSnake(Direction.LEFT);
        moveSnake(Direction.RIGHT);
        return !gameOver;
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

        Toolkit.getDefaultToolkit().sync();
    }

    private void gameOverMessage(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.WHITE);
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
        System.out.println();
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

    private void initGame() {
        snake.clear();
        snake.add(new Point(5, 5));
        snake.add(new Point(4, 5));
        snake.add(new Point(3, 5));

        foodList.clear();
        placeFood();
    }
}