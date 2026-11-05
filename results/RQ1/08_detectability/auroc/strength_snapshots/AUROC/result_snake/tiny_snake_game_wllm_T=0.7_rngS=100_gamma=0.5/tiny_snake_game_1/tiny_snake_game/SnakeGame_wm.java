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
    private static final int FOOD_SIZE = 10;
    private static final int INITIAL_SNAKE_SIZE = 3;

    private int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private int score = 0;
    private boolean gameOver = false;
    private List<Point> snake = new ArrayList<>();
    private Point foodPosition;
    private Direction currentDirection = Direction.RIGHT;
    private Timer timer;
    private Random random = new Random();
    private boolean headlessMode = false;

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame();
        if (args.length > 0 && args[0].equals("--headless")) {
            game.headlessMode = true;
        }
        game.startGame();
    }

    public void startGame() {
        initializeSnake();
        placeFood();
        if (!headlessMode) {
            JFrame frame = new JFrame("Snake Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.addKeyListener(new TAdapter());
            frame.getContentPane().add(this);
            frame.setSize(BOARD_WIDTH * FOOD_SIZE, BOARD_HEIGHT * FOOD_SIZE);
            frame.setVisible(true);
        }
        timer = new Timer(DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                if (gameOver) {
                    timer.stop();
                }
            }
        });
        timer.start();
        if (headlessMode) {
            while (!gameOver) {
                updateGame();
            }
        }
        selfTest();
    }

    public void updateGame() {
        moveSnake(currentDirection.toString());
        checkCollision();
        if (snake.get(0).equals(foodPosition)) {
            score++;
            snake.add(new Point(snake.get(snake.size() - 1)));
            placeFood();
        }
    }

    public void renderGame() {
        if (headlessMode) {
            return;
        }
        repaint();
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

        g.setColor(Color.RED);
        g.fillRect(foodPosition.x * FOOD_SIZE, foodPosition.y * FOOD_SIZE, FOOD_SIZE, FOOD_SIZE);

        for (Point point : snake) {
            g.setColor(Color.GREEN);
            g.fillRect(point.x * FOOD_SIZE, point.y * FOOD_SIZE, FOOD_SIZE, FOOD_SIZE);
        }

        Toolkit.getDefaultToolkit().sync();
    }

    public void checkCollision() {
        Point head = snake.get(0);
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
        }
        for (int i = 1; i < snake.size(); i++) {
            if (snake.get(i).equals(head)) {
                gameOver = true;
            }
        }
    }

    public void moveSnake(String direction) {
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
        do {
            foodPosition = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        } while (snake.contains(foodPosition));
    }

    public boolean selfTest() {
        // Simple test to ensure the snake moves correctly and collision detection works
        initializeSnake();
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        moveSnake("UP");
        moveSnake("UP");
        moveSnake("LEFT");
        moveSnake("LEFT");
        moveSnake("DOWN");
        moveSnake("DOWN");
        assert !gameOver : "Snake should not collide with itself or the walls";

        // Test collision with wall
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        assert gameOver : "Snake should collide with the wall";

        System.out.println("Self-test passed.");
        return true;
    }

    private void initializeSnake() {
        snake.clear();
        score = 0;
        gameOver = false;
        currentDirection = Direction.RIGHT;
        for (int i = 0; i < INITIAL_SNAKE_SIZE; i++) {
            snake.add(new Point(INITIAL_SNAKE_SIZE - i - 1, 0));
        }
    }

    private void gameOverMessage(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.white);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * FOOD_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * FOOD_SIZE / 2);
    }

    private enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (currentDirection != Direction.RIGHT)) {
                currentDirection = Direction.LEFT;
            }

            if ((key == KeyEvent.VK_RIGHT) && (currentDirection != Direction.LEFT)) {
                currentDirection = Direction.RIGHT;
            }

            if ((key == KeyEvent.VK_UP) && (currentDirection != Direction.DOWN)) {
                currentDirection = Direction.UP;
            }

            if ((key == KeyEvent.VK_DOWN) && (currentDirection != Direction.UP)) {
                currentDirection = Direction.DOWN;
            }
        }
    }
}