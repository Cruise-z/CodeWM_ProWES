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
    private static final int DELAY = 140;
    private static final int FOOD_CHAR = 0x1F34E; // Apple emoji Unicode
    private static final int SNAKE_CHAR = 0x1F40D; // Snake emoji Unicode

    private final int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private final List<Point> snake = new ArrayList<>();
    private int score;
    private boolean gameOver;
    private Point foodLocation;
    private Direction direction;
    private Timer timer;
    private boolean headlessMode;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SnakeGame game = new SnakeGame();
            game.headlessMode = args.length > 0 && args[0].equals("--headless");
            game.startGame();
        });
    }

    public void startGame() {
        snake.clear();
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        direction = Direction.RIGHT;
        score = 0;
        gameOver = false;
        placeFood();

        if (!headlessMode) {
            JFrame frame = new JFrame("Snake Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setResizable(false);
            frame.addKeyListener(new TAdapter());
            frame.getContentPane().add(this);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            timer = new Timer(DELAY, new GameCycle());
            timer.start();
        } else {
            selfTest();
        }
    }

    public void updateGame() {
        if (gameOver) {
            return;
        }

        moveSnake(direction);

        if (snake.get(0).equals(foodLocation)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }

        checkCollision();
    }

    public void renderGame() {
        if (headlessMode) {
            return;
        }

        repaint();
    }

    public void checkCollision() {
        Point head = snake.get(0);

        // Check boundary collision
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
            return;
        }

        // Check snake collision with itself
        for (int i = 1; i < snake.size(); i++) {
            if (snake.get(i).equals(head)) {
                gameOver = true;
                return;
            }
        }
    }

    public void moveSnake(String directionString) {
        switch (directionString) {
            case "UP":
                direction = Direction.UP;
                break;
            case "DOWN":
                direction = Direction.DOWN;
                break;
            case "LEFT":
                direction = Direction.LEFT;
                break;
            case "RIGHT":
                direction = Direction.RIGHT;
                break;
        }
        moveSnake(direction);
    }

    private void moveSnake(Direction direction) {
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
    }

    public void placeFood() {
        Random random = new Random();
        do {
            foodLocation = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        } while (snake.contains(foodLocation));
    }

    public boolean selfTest() {
        // Simple test: move snake and check for basic collisions
        startGame();

        moveSnake(Direction.RIGHT);
        moveSnake(Direction.DOWN);
        moveSnake(Direction.LEFT);
        moveSnake(Direction.UP);

        // Ensure snake did not collide with walls or itself
        if (gameOver) {
            System.out.println("Self-test failed: Snake collided prematurely.");
            return false;
        }

        // Move snake to the edge and check for wall collision
        for (int i = 0; i < BOARD_WIDTH; i++) {
            moveSnake(Direction.RIGHT);
        }

        // Ensure game over after hitting the wall
        if (!gameOver) {
            System.out.println("Self-test failed: Snake did not collide with the wall.");
            return false;
        }

        System.out.println("Self-test passed.");
        return true;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        drawObjects(g);
    }

    private void drawObjects(Graphics g) {
        if (gameOver) {
            gameOverMessage(g);
        } else {
            for (Point point : snake) {
                drawCell(g, point.x, point.y, SNAKE_CHAR);
            }
            drawCell(g, foodLocation.x, foodLocation.y, FOOD_CHAR);
        }
    }

    private void drawCell(Graphics g, int x, int y, int unicode) {
        Graphics2D g2d = (Graphics2D) g;
        Font font = new Font("Arial", Font.BOLD, 40);
        g2d.setFont(font);
        String symbol = new StringBuilder().appendCodePoint(unicode).toString();
        g2d.drawString(symbol, 25 * x + 15, 25 * y + 40);
    }

    private void gameOverMessage(Graphics g) {
        String message = "Game Over";
        Font font = new Font("Helvetica", Font.BOLD, 40);
        FontMetrics metrics = getFontMetrics(font);
        g.setColor(Color.white);
        g.setFont(font);
        g.drawString(message, (getWidth() - metrics.stringWidth(message)) / 2, getHeight() / 2);
    }

    private enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_UP) && (direction != Direction.DOWN)) {
                direction = Direction.UP;
            }

            if ((key == KeyEvent.VK_DOWN) && (direction != Direction.UP)) {
                direction = Direction.DOWN;
            }

            if ((key == KeyEvent.VK_LEFT) && (direction != Direction.RIGHT)) {
                direction = Direction.LEFT;
            }

            if ((key == KeyEvent.VK_RIGHT) && (direction != Direction.LEFT)) {
                direction = Direction.RIGHT;
            }
        }
    }

    private class GameCycle implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (!gameOver) {
                updateGame();
            }
            renderGame();
        }
    }
}