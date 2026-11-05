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
    private static final int BOARD_WIDTH = 30;
    private static final int BOARD_HEIGHT = 30;
    private static final int SCALE = 20;
    private static final int DELAY = 100;

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private int score = 0;
    private boolean gameOver = false;
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private Direction direction = Direction.RIGHT;

    private enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    private final Timer timer = new Timer(DELAY, this);
    private final Random random = new Random();

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame();
            frame.add(game);
            frame.pack();
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            if (!game.selfTest()) {
                JOptionPane.showMessageDialog(frame, "Self-test failed!", "Error", JOptionPane.ERROR_MESSAGE);
                System.exit(1);
            }

            game.startGame();
        });
    }

    public void startGame() {
        snake.clear();
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        placeFood();
        gameOver = false;
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
            checkCollision();
        } else {
            timer.stop();
        }
        repaint();
    }

    public void updateGame() {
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

        if (head.equals(food)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    public void renderGame() {
        // No-op for now, rendering is handled by paintComponent
    }

    public void checkCollision() {
        Point head = snake.get(0);
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
        }

        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
                break;
            }
        }
    }

    public void moveSnake(String direction) {
        switch (direction.toUpperCase()) {
            case "UP":
                if (this.direction != Direction.DOWN) this.direction = Direction.UP;
                break;
            case "DOWN":
                if (this.direction != Direction.UP) this.direction = Direction.DOWN;
                break;
            case "LEFT":
                if (this.direction != Direction.RIGHT) this.direction = Direction.LEFT;
                break;
            case "RIGHT":
                if (this.direction != Direction.LEFT) this.direction = Direction.RIGHT;
                break;
        }
    }

    public void placeFood() {
        int x, y;
        do {
            x = random.nextInt(BOARD_WIDTH);
            y = random.nextInt(BOARD_HEIGHT);
        } while (snake.contains(new Point(x, y)));
        food = new Point(x, y);
    }

    public boolean selfTest() {
        // Simple self-test to ensure the game can be initialized and a basic move can be made
        startGame();
        moveSnake("UP");
        updateGame();
        return !gameOver && snake.size() == 2;
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    private void draw(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.RED);
            g.fillRect(food.x * SCALE, food.y * SCALE, SCALE, SCALE);

            g.setColor(Color.GREEN);
            for (Point point : snake) {
                g.fillRect(point.x * SCALE, point.y * SCALE, SCALE, SCALE);
            }

            g.setColor(Color.BLUE);
            g.setFont(new Font("Verdana", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (BOARD_WIDTH * SCALE - metrics.stringWidth("Score: " + score)) / 2, BOARD_HEIGHT * SCALE);
        } else {
            g.setColor(Color.RED);
            g.setFont(new Font("Verdana", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Game Over", (BOARD_WIDTH * SCALE - metrics.stringWidth("Game Over")) / 2, BOARD_HEIGHT * SCALE / 2);
        }
    }

    public SnakeGame() {
        setPreferredSize(new Dimension(BOARD_WIDTH * SCALE, BOARD_HEIGHT * SCALE));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                moveSnake(KeyEvent.getKeyText(e.getKeyCode()));
            }
        });
    }
}