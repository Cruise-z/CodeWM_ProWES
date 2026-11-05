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
    private static final int BOARD_HEIGHT = 20;
    private static final int DELAY = 150;
    private static final int FOOD_CHAR = 0x1F34E; // Apple emoji Unicode
    private static final int SNAKE_CHAR = 0x1F40D; // Snake emoji Unicode

    private int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private int score = 0;
    private boolean gameOver = false;
    private List<Point> snake = new ArrayList<>();
    private Point foodPosition;
    private Direction currentDirection = Direction.RIGHT;
    private Timer timer;
    private Random random = new Random();

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame();
        game.startGame();
    }

    public void startGame() {
        snake.clear();
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        placeFood();
        gameOver = false;
        score = 0;

        JFrame frame = new JFrame("Snake Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(new GamePanel());
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                changeDirection(e.getKeyCode());
            }
        });

        timer = new Timer(DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                renderGame();
                checkCollision();
                if (gameOver) {
                    timer.stop();
                }
            }
        });
        timer.start();
    }

    public void updateGame() {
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

        if (head.equals(foodPosition)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    public void renderGame() {
        for (int y = 0; y < BOARD_HEIGHT; y++) {
            for (int x = 0; x < BOARD_WIDTH; x++) {
                gameBoard[y][x] = 0;
            }
        }
        for (Point point : snake) {
            gameBoard[point.y][point.x] = SNAKE_CHAR;
        }
        gameBoard[foodPosition.y][foodPosition.x] = FOOD_CHAR;
    }

    public void checkCollision() {
        Point head = snake.get(0);
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
        }
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
            }
        }
    }

    public void moveSnake(String direction) {
        switch (direction) {
            case "UP":
                if (currentDirection != Direction.DOWN) currentDirection = Direction.UP;
                break;
            case "DOWN":
                if (currentDirection != Direction.UP) currentDirection = Direction.DOWN;
                break;
            case "LEFT":
                if (currentDirection != Direction.RIGHT) currentDirection = Direction.LEFT;
                break;
            case "RIGHT":
                if (currentDirection != Direction.LEFT) currentDirection = Direction.RIGHT;
                break;
        }
    }

    public void placeFood() {
        do {
            foodPosition = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        } while (snake.contains(foodPosition));
    }

    public boolean selfTest() {
        // Simple self-test to ensure basic game mechanics work
        startGame();
        moveSnake("RIGHT");
        updateGame();
        moveSnake("DOWN");
        updateGame();
        moveSnake("LEFT");
        updateGame();
        moveSnake("UP");
        updateGame();
        return !gameOver && score == 0;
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

    private enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    private class GamePanel extends JPanel {
        private static final int DOT_SIZE = 20;

        public GamePanel() {
            setPreferredSize(new Dimension(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE));
            setBackground(Color.BLACK);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            draw(g);
        }

        private void draw(Graphics g) {
            for (int y = 0; y < BOARD_HEIGHT; y++) {
                for (int x = 0; x < BOARD_WIDTH; x++) {
                    int value = gameBoard[y][x];
                    if (value == SNAKE_CHAR) {
                        g.setColor(Color.GREEN);
                    } else if (value == FOOD_CHAR) {
                        g.setColor(Color.RED);
                    } else {
                        continue;
                    }
                    g.fillOval(x * DOT_SIZE, y * DOT_SIZE, DOT_SIZE, DOT_SIZE);
                }
            }
            if (gameOver) {
                g.setColor(Color.WHITE);
                g.setFont(new Font("Helvetica", Font.BOLD, 40));
                FontMetrics metrics = getFontMetrics(g.getFont());
                g.drawString("Game Over", (getWidth() - metrics.stringWidth("Game Over")) / 2, getHeight() / 2);
            }
        }
    }
}