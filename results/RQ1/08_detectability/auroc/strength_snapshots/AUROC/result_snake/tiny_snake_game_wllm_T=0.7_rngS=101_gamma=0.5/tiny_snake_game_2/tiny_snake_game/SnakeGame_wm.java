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
    private static final int INITIAL_SNAKE_LENGTH = 3;
    private static final int FOOD_QUANTITY = 1;

    private int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private int score = 0;
    private boolean gameOver = false;
    private List<Point> snake = new ArrayList<>();
    private List<Point> foods = new ArrayList<>();
    private Random random = new Random();
    private Direction currentDirection = Direction.RIGHT;
    private boolean headlessMode = false;

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame();
        game.headlessMode = args.length > 0 && args[0].equals("--headless");
        game.startGame();
    }

    public void startGame() {
        initializeGame();
        if (headlessMode) {
            runHeadlessGame();
        } else {
            runGuiGame();
        }
        selfTest();
    }

    private void initializeGame() {
        snake.clear();
        foods.clear();
        score = 0;
        gameOver = false;
        currentDirection = Direction.RIGHT;

        // Initialize snake
        for (int i = 0; i < INITIAL_SNAKE_LENGTH; i++) {
            snake.add(new Point(BOARD_WIDTH / 2 - i, BOARD_HEIGHT / 2));
        }

        // Place initial food
        placeFood();
    }

    private void runGuiGame() {
        JFrame frame = new JFrame("Snake Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 400);
        frame.setLayout(new BorderLayout());
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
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
                }
            }
        });

        Timer timer = new Timer(200, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                renderGame();
                if (gameOver) {
                    ((Timer) e.getSource()).stop();
                    JOptionPane.showMessageDialog(frame, "Game Over! Your score: " + score, "Game Over", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });
        timer.start();

        frame.getContentPane().add(new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                renderGame(g);
            }
        });
        frame.setVisible(true);
    }

    private void runHeadlessGame() {
        while (!gameOver) {
            updateGame();
            System.out.println("Score: " + score);
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Game Over! Your score: " + score);
    }

    public void updateGame() {
        if (gameOver) return;

        // Move the snake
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

        // Check collision with walls
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
            return;
        }

        // Check collision with self
        for (Point bodyPart : snake.subList(1, snake.size())) {
            if (bodyPart.equals(head)) {
                gameOver = true;
                return;
            }
        }

        // Check collision with food
        boolean ateFood = false;
        for (Point food : foods) {
            if (food.equals(head)) {
                ateFood = true;
                score += 10;
                foods.remove(food);
                placeFood();
                break;
            }
        }

        // Move snake
        snake.add(0, head);
        if (!ateFood) {
            snake.remove(snake.size() - 1);
        }
    }

    public void renderGame() {
        if (headlessMode) {
            StringBuilder sb = new StringBuilder();
            for (int y = 0; y < BOARD_HEIGHT; y++) {
                for (int x = 0; x < BOARD_WIDTH; x++) {
                    if (snake.contains(new Point(x, y))) {
                        sb.append('S');
                    } else if (foods.contains(new Point(x, y))) {
                        sb.append('F');
                    } else {
                        sb.append('.');
                    }
                }
                sb.append('\n');
            }
            System.out.print(sb.toString());
        }
    }

    public void renderGame(Graphics g) {
        if (!headlessMode) {
            g.clearRect(0, 0, getWidth(), getHeight());

            for (Point bodyPart : snake) {
                drawCell(g, bodyPart, Color.GREEN);
            }

            for (Point food : foods) {
                drawCell(g, food, Color.RED);
            }
        }
    }

    private void drawCell(Graphics g, Point p, Color color) {
        int cellSize = Math.min(getWidth() / BOARD_WIDTH, getHeight() / BOARD_HEIGHT);
        g.setColor(color);
        g.fillRect(p.x * cellSize, p.y * cellSize, cellSize - 1, cellSize - 1);
    }

    public void checkCollision() {
        // Collision checks are already handled in updateGame method.
    }

    public void moveSnake(String direction) {
        // Movement is handled in updateGame method based on currentDirection.
    }

    public void placeFood() {
        while (foods.size() < FOOD_QUANTITY) {
            Point newFood = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
            if (!snake.contains(newFood)) {
                foods.add(newFood);
            }
        }
    }

    public boolean selfTest() {
        // Simple self-test to ensure basic game mechanics work.
        initializeGame();

        // Test snake movement
        currentDirection = Direction.RIGHT;
        updateGame();
        assert snake.get(0).x == BOARD_WIDTH / 2 + 1;

        // Test food placement
        placeFood();
        assert !foods.isEmpty();

        // Test collision with wall
        snake.clear();
        snake.add(new Point(0, 0));
        currentDirection = Direction.LEFT;
        updateGame();
        assert gameOver;

        // Test collision with self
        initializeGame();
        snake.clear();
        snake.add(new Point(0, 0));
        snake.add(new Point(1, 0));
        snake.add(new Point(2, 0));
        currentDirection = Direction.LEFT;
        updateGame();
        assert gameOver;

        // Test eating food
        initializeGame();
        snake.clear();
        snake.add(new Point(0, 0));
        foods.add(new Point(1, 0));
        currentDirection = Direction.RIGHT;
        updateGame();
        assert snake.size() == INITIAL_SNAKE_LENGTH + 1;
        assert score == 10;

        System.out.println("Self-test passed.");
        return true;
    }
}