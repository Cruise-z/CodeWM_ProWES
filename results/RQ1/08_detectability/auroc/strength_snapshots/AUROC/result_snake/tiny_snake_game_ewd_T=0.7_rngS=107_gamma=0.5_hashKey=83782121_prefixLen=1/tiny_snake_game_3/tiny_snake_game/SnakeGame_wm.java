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
    private static final int DELAY = 140;
    private static final int FOOD_SYMBOL = -1;
    private static final int EMPTY_SPACE = 0;

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private int score = 0;
    private boolean gameOver = false;
    private char direction = 'R'; // R (Right), L (Left), U (Up), D (Down)
    private Timer timer;
    private JFrame frame;
    private Canvas canvas;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SnakeGame::new);
    }

    public SnakeGame() {
        initializeGame();
        if (!selfTest()) {
            System.err.println("Self-test failed.");
            System.exit(1);
        }
        startGame();
    }

    private void initializeGame() {
        frame = new JFrame("Snake Game");
        canvas = new Canvas();
        canvas.setPreferredSize(new Dimension(BOARD_WIDTH * 15, BOARD_HEIGHT * 15));
        frame.add(canvas);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_LEFT:
                        if (direction != 'R') direction = 'L';
                        break;
                    case KeyEvent.VK_RIGHT:
                        if (direction != 'L') direction = 'R';
                        break;
                    case KeyEvent.VK_UP:
                        if (direction != 'D') direction = 'U';
                        break;
                    case KeyEvent.VK_DOWN:
                        if (direction != 'U') direction = 'D';
                        break;
                }
            }
        });

        snake.clear();
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        placeFood();
        score = 0;
        gameOver = false;
    }

    public void startGame() {
        timer = new Timer(DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!gameOver) {
                    updateGame();
                    renderGame();
                    checkCollision();
                } else {
                    timer.stop();
                }
            }
        });
        timer.start();
    }

    public void updateGame() {
        Point head = new Point(snake.get(0));
        switch (direction) {
            case 'R':
                head.x++;
                break;
            case 'L':
                head.x--;
                break;
            case 'U':
                head.y--;
                break;
            case 'D':
                head.y++;
                break;
        }

        if (head.equals(food)) {
            score += 10;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }

        snake.add(0, head);
    }

    public void renderGame() {
        canvas.repaint();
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
        this.direction = direction.charAt(0);
    }

    public void placeFood() {
        Random random = new Random();
        do {
            food = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        } while (gameBoard[food.x][food.y] != EMPTY_SPACE);
    }

    public boolean selfTest() {
        initializeGame();

        // Test initial state
        if (snake.size() != 1 || score != 0 || gameOver) {
            return false;
        }

        // Test moving right
        moveSnake("R");
        updateGame();
        if (snake.get(0).x != BOARD_WIDTH / 2 + 1) {
            return false;
        }

        // Test collision with wall
        for (int i = 0; i < BOARD_WIDTH - snake.get(0).x; i++) {
            updateGame();
        }
        if (!gameOver) {
            return false;
        }

        return true;
    }

    private class Canvas extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            draw(g);
        }

        private void draw(Graphics g) {
            if (!gameOver) {
                g.setColor(Color.RED);
                g.fillOval(food.x * 15, food.y * 15, 15, 15);

                for (Point point : snake) {
                    g.setColor(Color.GREEN);
                    g.fillRect(point.x * 15, point.y * 15, 15, 15);
                }

                Toolkit.getDefaultToolkit().sync();
            } else {
                g.setColor(Color.RED);
                g.setFont(new Font("Helvetica", Font.BOLD, 48));
                FontMetrics metr = getFontMetrics(g.getFont());
                g.drawString("Game Over", (BOARD_WIDTH * 15 - metr.stringWidth("Game Over")) / 2, BOARD_HEIGHT * 15 / 2);
            }
        }
    }
}