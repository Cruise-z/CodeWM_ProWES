
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SnakeGame {

    private static final int BOARD_WIDTH = 20;
    private static final int BOARD_HEIGHT = 20;
    private static final int INITIAL_SNAKE_LENGTH = 3;
    private static final int FOOD_CHAR = 2;
    private static final int SNAKE_CHAR = 1;

    private int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private int score = 0;
    private boolean gameOver = false;
    private List<Point> snakePositions = new ArrayList<>();
    private Point foodPosition;
    private Direction currentDirection = Direction.RIGHT;
    private Random random = new Random();

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame();
        game.main(new JFrame());
    }

    public void startGame(JFrame frame) {
        initializeGameBoard();
        placeFood();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(BOARD_WIDTH * 20, BOARD_HEIGHT * 20);
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                changeDirection(e.getKeyCode());
            }
        });
        frame.getContentPane().add(new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                renderGame(g);
            }
        });
        frame.setVisible(true);

        while (!gameOver) {
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            updateGame();
            frame.repaint();
        }
        System.out.println("Game Over! Your Score: " + score);
        System.exit(0);
    }

    public void initializeGameBoard() {
        snakePositions.clear();
        for (int y = 0; y < BOARD_HEIGHT; y++) {
            for (int x = 0; x < BOARD_WIDTH; x++) {
                gameBoard[y][x] = 0;
            }
        }
        for (int i = 0; i < INITIAL_SNAKE_LENGTH; i++) {
            snakePositions.add(new Point(i, 0));
            gameBoard[0][i] = SNAKE_CHAR;
        }
    }

    public void updateGame() {
        moveSnake(currentDirection);
        checkCollision();
    }

    public void renderGame(Graphics g) {
        for (Point point : snakePositions) {
            g.setColor(Color.GREEN);
            g.fillRect(point.getX() * 20, point.getY() * 20, 20, 20);
        }
        g.setColor(Color.RED);
        g.fillRect(foodPosition.getX() * 20, foodPosition.getY() * 20, 20, 20);
    }

    public void checkCollision() {
        Point head = snakePositions.get(0);
        // Check boundary collision
        if (head.getX() < 0 || head.getX() >= BOARD_WIDTH || head.getY() < 0 || head.getY() >= BOARD_HEIGHT) {
            gameOver = true;
            return;
        }
        // Check self collision
        for (int i = 1; i < snakePositions.size(); i++) {
            if (snakePositions.get(i).equals(head)) {
                gameOver = true;
                return;
            }
        }
        // Check food collision
        if (head.equals(foodPosition)) {
            score++;
            snakePositions.add(new Point(snakePositions.get(snakePositions.size() - 1)));
            placeFood();
        }
    }

    public void moveSnake(Direction direction) {
        Point head = snakePositions.get(0);
        Point nextHead = new Point(head.getX() + direction.dx, head.getY() + direction.dy);
        snakePositions.add(0, nextHead);
        snakePositions.remove(snakePositions.size() - 1);

        // Update game board
        for (int y = 0; y < BOARD_HEIGHT; y++) {
            for (int x = 0; x < BOARD_WIDTH; x++) {
                if (snakePositions.contains(new Point(x, y))) {
                    gameBoard[y][x] = SNAKE_CHAR;
                } else if (foodPosition.getX() == x && foodPosition.getY() == y) {
                    gameBoard[y][x] = FOOD_CHAR;
                } else {
                    gameBoard[y][x] = 0;
                }
            }
        }
    }

    public void placeFood() {
        do {
            foodPosition = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        } while (snakePositions.contains(foodPosition));
    }

    public void changeDirection(int keyCode) {
        switch (keyCode) {
            case KeyEvent.VK_UP:
                if (currentDirection != Direction.DOWN) currentDirection = Direction.UP;
                break;
            case KeyEvent.VK_DOWN:
                if (currentDirection != Direction.UP) currentDirection = Direction.DOWN;
                break;
            case KeyEvent.VK_LEFT:
                if (currentDirection != Direction.RIGHT) currentDirection = Direction.LEFT;
                break;
            case KeyEvent.VK_RIGHT:
                if (currentDirection != Direction.LEFT) currentDirection = Direction.RIGHT;
                break;
            default:
                // Ignore other key events
                break;
        }
    }

    public boolean selfTest() {
        // Simple test to ensure the game can start and place food correctly
        initializeGameBoard();
        placeFood();
        return !snakePositions.isEmpty() && foodPosition != null;
    }

    enum Direction {
        UP(0, -1),
        DOWN(0, 1),
        LEFT(-1, 0),
        RIGHT(1, 0);

        private final int dx;
        private final int dy;

        Direction(int dx, int dy) {
            this.dx = dx;
            this.dy = dy;
        }
    }

    static class Point {
        private final int x;
        private final int y;

        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Point point = (Point) o;
            return x == point.x && y == point.y;
        }

        @Override
        public int hashCode() {
            return 31 * x + y;
        }
    }
}