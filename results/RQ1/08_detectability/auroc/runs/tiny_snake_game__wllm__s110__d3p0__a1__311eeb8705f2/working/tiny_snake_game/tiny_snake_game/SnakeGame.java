import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SnakeGame {
    private static final int WIDTH = 40;
    private static final int HEIGHT = 40;
    private static final int DOT_SIZE = 16;
    private static final int ALL_DOTS = WIDTH * HEIGHT;
    private static final int RAND_POS = 29;
    private static final int DELAY = 140;

    private final int[][] gameBoard = new int[HEIGHT][WIDTH];
    private int score;
    private boolean gameOver;
    private final List<Point> snake;
    private Point food;
    private Direction direction;

    public SnakeGame() {
        this.snake = new ArrayList<>();
        initGame();
    }

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame();
        game.startGame();
    }

    public void startGame() {
        addSnake();
        placeFood();
        new Thread(() -> {
            while (!gameOver) {
                updateGame();
                renderGame();
                checkCollision();
                try {
                    Thread.sleep(DELAY);
                } catch (InterruptedException ignored) {}
            }
            if (!gameOver) {
                gameOver = !selfTest();
            }
        }).start();
    }

    public void updateGame() {
        moveSnake();
    }

    public void renderGame() {
        JFrame frame = new JFrame("Snake Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(new Dimension(WIDTH * DOT_SIZE, HEIGHT * DOT_SIZE));
        frame.getContentPane().add(new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                draw(g);
            }
        });
        frame.addKeyListener(new TAdapter());
        frame.setVisible(!gameOver);

        // Headless mode rendering would be handled separately if required.
    }

    public void checkCollision() {
        // Check snake with wall
        if (snake.get(0).x < 0 || snake.get(0).x >= WIDTH ||
            snake.get(0).y < 0 || snake.get(0).y >= HEIGHT) {
            gameOver = true;
            return;
        }
        // Check snake with body
        for (int i = snake.size() - 1; i > 0; i--) {
            if (snake.get(0).equals(snake.get(i))) {
                gameOver = true;
                return;
            }
        }
    }

    public void moveSnake(String direction) {
        switch (direction) {
            case "UP" -> this.direction = Direction.UP;
            case "DOWN" -> this.direction = Direction.DOWN;
            case "LEFT" -> this.direction = Direction.LEFT;
            case "RIGHT" -> this.direction = Direction.RIGHT;
            default -> throw new IllegalArgumentException("Invalid direction");
        }
    }

    public void moveSnake() {
        Point head = new Point(snake.get(0));
        switch (direction) {
            case UP -> head.y--;
            case DOWN -> head.y++;
            case LEFT -> head.x--;
            case RIGHT -> head.x++;
        }
        snake.add(0, head);
        if (head.equals(food)) {
            score += 10;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    public void placeFood() {
        Random rand = new Random();
        do {
            food = new Point(rand.nextInt(RAND_POS), rand.nextInt(RAND_POS));
        } while (snake.contains(food));
    }

    public boolean selfTest() {
        // Simple test to ensure the game starts properly
        return snake.size() == 4 && score == 0 && !gameOver && food != null;
    }

    private void initGame() {
        direction = Direction.RIGHT;
        score = 0;
        gameOver = false;
    }

    private void addSnake() {
        for (int i = 4; i >= 0; i--) {
            snake.add(new Point(i, 0));
        }
    }

    private void draw(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.RED);
            g.fillRect(food.x * DOT_SIZE, food.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);

            for (Point dot : snake) {
                g.setColor(Color.BLUE);
                g.fillRect(dot.x * DOT_SIZE, dot.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);
            }
            g.setColor(Color.BLACK);
            g.drawString("Score: " + Integer.toString(score), 25, 25);
        } else {
            g.setColor(Color.BLACK);
            g.drawString("Game Over", WIDTH * DOT_SIZE / 4, HEIGHT * DOT_SIZE / 2);
        }
    }

    private enum Direction {
        UP, RIGHT, DOWN, LEFT
    }

    private static class Point {
        int x;
        int y;

        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        Point(Point other) {
            this.x = other.x;
            this.y = other.y;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Point point = (Point) obj;
            return x == point.x && y == point.y;
        }
    }

    private class TAdapter extends KeyAdapter {

        @Override
        public void keyPressed(KeyEvent e) {

            int key = e.getKeyCode();

            if (key == KeyEvent.VK_UP) {
                if (direction != Direction.DOWN) {
                    moveSnake("UP");
                }
            }

            if (key == KeyEvent.VK_DOWN) {
                if (direction != Direction.UP) {
                    moveSnake("DOWN");
                }
            }

            if (key == KeyEvent.VK_LEFT) {
                if (direction != Direction.RIGHT) {
                    moveSnake("LEFT");
                }
            }

            if (key == KeyEvent.VK_RIGHT) {
                if (direction != Direction.LEFT) {
                    moveSnake("RIGHT");
                }
            }
        }
    }
}