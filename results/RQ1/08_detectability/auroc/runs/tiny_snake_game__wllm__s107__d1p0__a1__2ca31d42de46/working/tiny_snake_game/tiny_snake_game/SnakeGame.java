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
    private static final int DELAY = 150;
    private static final int FOOD_SYMBOL = 9;
    private static final int SNAKE_SYMBOL = 1;

    private final int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private final List<Point> snake = new ArrayList<>();
    private Point foodPosition;
    private int score;
    private boolean gameOver;
    private char currentDirection = 'R'; // R, L, U, D for right, left, up, down

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame();
            frame.add(game.createGamePanel());
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            game.startGame();
        });
    }

    public void startGame() {
        initializeGame();
        Timer timer = new Timer(DELAY, e -> {
            if (!gameOver) {
                updateGame();
                renderGame();
                checkCollision();
            }
        });
        timer.start();
    }

    private JPanel createGamePanel() {
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                draw(g);
            }
        };
        panel.setPreferredSize(new Dimension(BOARD_WIDTH * 20, BOARD_HEIGHT * 20));
        panel.setFocusable(true);
        panel.addKeyListener(new TAdapter());

        return panel;
    }

    private void initializeGame() {
        snake.clear();
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        score = 0;
        gameOver = false;
        currentDirection = 'R';
        placeFood();
    }

    public void updateGame() {
        Point head = new Point(snake.get(0));

        switch (currentDirection) {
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

        if (head.equals(foodPosition)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }

        snake.add(0, head);
    }

    public void renderGame() {
        Arrays.stream(gameBoard).forEach(row -> Arrays.fill(row, 0));
        snake.forEach(segment -> gameBoard[segment.y][segment.x] = SNAKE_SYMBOL);
        gameBoard[foodPosition.y][foodPosition.x] = FOOD_SYMBOL;

        // Headless mode could be handled here by checking a flag and outputting state to console instead
    }

    public void checkCollision() {
        Point head = snake.get(0);

        // Check for wall collision
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
            return;
        }

        // Check for self-collision
        for (int i = 1; i < snake.size(); i++) {
            if (snake.get(i).equals(head)) {
                gameOver = true;
                return;
            }
        }
    }

    public void moveSnake(String direction) {
        switch (direction) {
            case "UP":
                if (currentDirection != 'D') currentDirection = 'U';
                break;
            case "DOWN":
                if (currentDirection != 'U') currentDirection = 'D';
                break;
            case "LEFT":
                if (currentDirection != 'R') currentDirection = 'L';
                break;
            case "RIGHT":
                if (currentDirection != 'L') currentDirection = 'R';
                break;
        }
    }

    public void placeFood() {
        Random random = new Random();
        do {
            foodPosition = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        } while (snake.contains(foodPosition));
    }

    public boolean selfTest() {
        // Basic test to ensure the game can start, place food, and handle a simple move
        initializeGame();
        placeFood();
        updateGame();

        return !snake.isEmpty() && foodPosition != null && !gameOver;
    }

    private void draw(Graphics g) {
        for (int y = 0; y < BOARD_HEIGHT; y++) {
            for (int x = 0; x < BOARD_WIDTH; x++) {
                switch (gameBoard[y][x]) {
                    case SNAKE_SYMBOL:
                        g.setColor(Color.GREEN);
                        break;
                    case FOOD_SYMBOL:
                        g.setColor(Color.RED);
                        break;
                    default:
                        g.setColor(Color.BLACK);
                }
                g.fillRect(x * 20, y * 20, 20, 20);
            }
        }

        if (gameOver) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Game Over", (BOARD_WIDTH * 20 - metrics.stringWidth("Game Over")) / 2, BOARD_HEIGHT * 20 / 2);
        }
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_LEFT:
                    moveSnake("LEFT");
                    break;
                case KeyEvent.VK_RIGHT:
                    moveSnake("RIGHT");
                    break;
                case KeyEvent.VK_UP:
                    moveSnake("UP");
                    break;
                case KeyEvent.VK_DOWN:
                    moveSnake("DOWN");
                    break;
            }
        }
    }
}