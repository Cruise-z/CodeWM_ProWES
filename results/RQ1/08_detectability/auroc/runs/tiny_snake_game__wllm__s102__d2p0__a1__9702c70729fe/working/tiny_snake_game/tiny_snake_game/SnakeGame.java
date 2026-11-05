import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SnakeGame implements ActionListener {
    private static final int WIDTH = 30;
    private static final int HEIGHT = 30;
    private static final int UNIT_SIZE = 15;
    private static final int GAME_UNITS = (WIDTH * HEIGHT);
    private static final int DELAY = 150;

    private final int[][] gameBoard = new int[HEIGHT][WIDTH];
    private final List<Point> snake = new ArrayList<>();
    private int foodX;
    private int foodY;
    private int score;
    private boolean gameOver = false;
    private boolean running = false;
    private Direction direction = Direction.RIGHT;
    private final Random random = new Random();
    private Timer timer;
    private final JFrame frame = new JFrame("Snake Game");
    private final JPanel panel;

    public SnakeGame() {
        panel = new JPanel(new BorderLayout());
        panel.setPreferredSize(new Dimension(WIDTH * UNIT_SIZE, HEIGHT * UNIT_SIZE));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.addKeyListener(new MyKeyAdapter());
        frame.getContentPane().add(panel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(SnakeGame::new);
    }

    public void startGame() {
        snake.clear();
        snake.add(new Point(WIDTH / 2, HEIGHT / 2));
        score = 0;
        gameOver = false;
        running = true;
        direction = Direction.RIGHT;
        placeFood();
        timer = new Timer(DELAY, this);
        timer.start();
    }

    public void updateGame() {
        moveSnake();
        checkCollision();
    }

    public void renderGame() {
        Graphics g = panel.getGraphics();
        draw(g);
        g.dispose();
    }

    public void checkCollision() {
        // Check head collision with body
        for (int i = 1; i < snake.size(); i++) {
            if (snake.get(i).equals(snake.get(0))) {
                gameOver = true;
            }
        }

        // Check head collision with wall
        if (snake.get(0).x < 0 || snake.get(0).x >= WIDTH || snake.get(0).y < 0 || snake.get(0).y >= HEIGHT) {
            gameOver = true;
        }

        // Check for game over condition
        if (gameOver) {
            timer.stop();
        }
    }

    public void moveSnake() {
        if (!running) return;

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

        // Check if snake eats food
        if (head.x == foodX && head.y == foodY) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1); // Move tail
        }
    }

    public void placeFood() {
        do {
            foodX = random.nextInt(WIDTH);
            foodY = random.nextInt(HEIGHT);
        } while (isSnakeOnPosition(foodX, foodY));
    }

    public void selfTest() {
        // Simple test to ensure basic functionality
        startGame();
        moveSnake();
        checkCollision();
        System.out.println("Self-test completed.");
    }

    private boolean isSnakeOnPosition(int x, int y) {
        for (Point segment : snake) {
            if (segment.x == x && segment.y == y) {
                return true;
            }
        }
        return false;
    }

    private void draw(Graphics g) {
        if (running) {
            // Draw food
            g.setColor(Color.RED);
            g.fillOval(foodX * UNIT_SIZE, foodY * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);

            // Draw snake
            for (int i = 0; i < snake.size(); i++) {
                Point segment = snake.get(i);
                if (i == 0) {
                    g.setColor(Color.GREEN);
                } else {
                    g.setColor(new Color(45, 180, 0));
                }
                g.fillRect(segment.x * UNIT_SIZE, segment.y * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);
            }

            // Display score
            g.setColor(Color.BLACK);
            g.setFont(new Font("Ink Free", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (WIDTH * UNIT_SIZE - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        } else {
            gameOver(g);
        }
    }

    private void gameOver(Graphics g) {
        // Display game over message
        g.setColor(Color.RED);
        g.setFont(new Font("Ink Free", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Game Over", (WIDTH * UNIT_SIZE - metrics.stringWidth("Game Over")) / 2, HEIGHT * UNIT_SIZE / 2);

        // Display final score
        g.setFont(new Font("Ink Free", Font.BOLD, 20));
        metrics = getFontMetrics(g.getFont());
        g.drawString("Score: " + score, (WIDTH * UNIT_SIZE - metrics.stringWidth("Score: " + score)) / 2, (HEIGHT * UNIT_SIZE / 2) + g.getFont().getSize());
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            updateGame();
            renderGame();
        }
    }

    private enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_LEFT:
                    if (direction != Direction.RIGHT) {
                        direction = Direction.LEFT;
                    }
                    break;
                case KeyEvent.VK_RIGHT:
                    if (direction != Direction.LEFT) {
                        direction = Direction.RIGHT;
                    }
                    break;
                case KeyEvent.VK_UP:
                    if (direction != Direction.DOWN) {
                        direction = Direction.UP;
                    }
                    break;
                case KeyEvent.VK_DOWN:
                    if (direction != Direction.UP) {
                        direction = Direction.DOWN;
                    }
                    break;
            }
        }
    }
}