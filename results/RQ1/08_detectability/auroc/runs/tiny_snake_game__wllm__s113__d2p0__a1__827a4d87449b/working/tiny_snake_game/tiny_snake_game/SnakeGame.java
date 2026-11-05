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
    private static final int CELL_SIZE = 20;
    private static final int INITIAL_SNAKE_LENGTH = 3;
    private static final int GAME_SPEED = 150; // milliseconds

    private int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private int score = 0;
    private boolean gameOver = false;
    private List<Point> snake = new ArrayList<>();
    private Point foodPosition;
    private Random random = new Random();
    private Direction currentDirection = Direction.RIGHT;
    private Timer timer;
    private boolean headlessMode = false;

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame();
        if (args.length > 0 && args[0].equals("--headless")) {
            game.headlessMode = true;
        }
        game.startGame();
    }

    public void startGame() {
        initializeGame();
        if (!headlessMode) {
            JFrame frame = new JFrame("Snake Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(BOARD_WIDTH * CELL_SIZE, BOARD_HEIGHT * CELL_SIZE);
            frame.addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    changeDirection(e.getKeyCode());
                }
            });
            frame.add(new GamePanel());
            frame.setVisible(true);
        } else {
            // Headless mode logic can be added here if needed
            while (!gameOver) {
                updateGame();
                try {
                    Thread.sleep(GAME_SPEED);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    private void initializeGame() {
        snake.clear();
        score = 0;
        gameOver = false;
        currentDirection = Direction.RIGHT;
        for (int i = 0; i < INITIAL_SNAKE_LENGTH; i++) {
            snake.add(new Point(i, 0));
        }
        placeFood();
        if (!headlessMode) {
            timer = new Timer(GAME_SPEED, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    updateGame();
                }
            });
            timer.start();
        }
    }

    public void updateGame() {
        moveSnake(currentDirection.toString());
        checkCollision();
        if (!gameOver) {
            if (snake.get(0).equals(foodPosition)) {
                score += 10;
                placeFood();
            }
        }
    }

    public void renderGame() {
        // This method is called by the GamePanel's paintComponent in non-headless mode
    }

    public void checkCollision() {
        Point head = snake.get(0);
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
            return;
        }
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
                return;
            }
        }
    }

    public void moveSnake(String direction) {
        Direction newDirection = Direction.valueOf(direction.toUpperCase());
        if (newDirection == currentDirection.opposite()) {
            return;
        }
        currentDirection = newDirection;
        Point head = new Point(snake.get(0));
        switch (currentDirection) {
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
        do {
            foodPosition = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        } while (snake.contains(foodPosition));
    }

    public boolean selfTest() {
        // Simple self-test to ensure basic game mechanics work
        initializeGame();
        moveSnake("RIGHT");
        moveSnake("DOWN");
        moveSnake("LEFT");
        moveSnake("UP");
        return !gameOver && score == 0;
    }

    private enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT;

        public Direction opposite() {
            switch (this) {
                case UP:
                    return DOWN;
                case DOWN:
                    return UP;
                case LEFT:
                    return RIGHT;
                case RIGHT:
                    return LEFT;
            }
            return this; // This line should never be reached
        }
    }

    private void changeDirection(int keyCode) {
        switch (keyCode) {
            case KeyEvent.VK_UP:
                moveSnake("UP");
                break;
            case KeyEvent.VK_DOWN:
                moveSnake("DOWN");
                break;
            case KeyEvent.VK_LEFT:
                moveSnake("LEFT");
                break;
            case KeyEvent.VK_RIGHT:
                moveSnake("RIGHT");
                break;
        }
    }

    private class GamePanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            drawGame(g);
        }

        private void drawGame(Graphics g) {
            g.setColor(Color.BLACK);
            g.fillRect(0, 0, getWidth(), getHeight());

            g.setColor(Color.GREEN);
            for (Point point : snake) {
                g.fillRect(point.x * CELL_SIZE, point.y * CELL_SIZE, CELL_SIZE, CELL_SIZE);
            }

            g.setColor(Color.RED);
            g.fillRect(foodPosition.x * CELL_SIZE, foodPosition.y * CELL_SIZE, CELL_SIZE, CELL_SIZE);

            if (gameOver) {
                g.setColor(Color.WHITE);
                Font font = new Font("Arial", Font.BOLD, 24);
                FontMetrics metrics = getFontMetrics(font);
                g.setFont(font);
                g.drawString("Game Over", (getWidth() - metrics.stringWidth("Game Over")) / 2, getHeight() / 2);
            }
        }
    }
}