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
    private static final int FOOD_SYMBOL = 1;
    private static final int SNAKE_SYMBOL = 2;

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
        resetGame();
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
                drawBoard(g);
            }
        };
        panel.setPreferredSize(new Dimension(BOARD_WIDTH * 20, BOARD_HEIGHT * 20));
        panel.addKeyListener(new TAdapter());
        panel.setFocusable(true);
        return panel;
    }

    private void resetGame() {
        snake.clear();
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        placeFood();
        score = 0;
        gameOver = false;
        currentDirection = 'R';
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
        for (Point p : snake) {
            gameBoard[p.y][p.x] = SNAKE_SYMBOL;
        }
        gameBoard[foodPosition.y][foodPosition.x] = FOOD_SYMBOL;
        repaint();
    }

    private void drawBoard(Graphics g) {
        for (int y = 0; y < BOARD_HEIGHT; y++) {
            for (int x = 0; x < BOARD_WIDTH; x++) {
                if (gameBoard[y][x] == SNAKE_SYMBOL) {
                    drawSquare(g, x, y, Color.GREEN);
                } else if (gameBoard[y][x] == FOOD_SYMBOL) {
                    drawSquare(g, x, y, Color.RED);
                }
            }
        }
        if (gameOver) {
            gameOverMessage(g);
        }
    }

    private void drawSquare(Graphics g, int col, int row, Color color) {
        g.setColor(color);
        g.fillRect(col * 20, row * 20, 20, 20);
        g.setColor(Color.BLACK);
        g.drawRect(col * 20, row * 20, 20, 20);
    }

    private void placeFood() {
        Random random = new Random();
        do {
            foodPosition = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        } while (snake.contains(foodPosition));
    }

    public void checkCollision() {
        Point head = snake.get(0);
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT || snake.subList(1, snake.size()).contains(head)) {
            gameOver = true;
        }
    }

    public void moveSnake(String direction) {
        if ("RIGHT".equals(direction) && currentDirection != 'L') {
            currentDirection = 'R';
        } else if ("LEFT".equals(direction) && currentDirection != 'R') {
            currentDirection = 'L';
        } else if ("UP".equals(direction) && currentDirection != 'D') {
            currentDirection = 'U';
        } else if ("DOWN".equals(direction) && currentDirection != 'U') {
            currentDirection = 'D';
        }
    }

    private void gameOverMessage(Graphics g) {
        String message = "Game Over";
        Font font = new Font("Helvetica", Font.BOLD, 40);
        FontMetrics metrics = getFontMetrics(font);
        g.setColor(Color.WHITE);
        g.setFont(font);
        g.drawString(message, (BOARD_WIDTH * 20 - metrics.stringWidth(message)) / 2, BOARD_HEIGHT * 20 / 2);
    }

    public boolean selfTest() {
        resetGame();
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

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();
            if (key == KeyEvent.VK_LEFT) {
                moveSnake("LEFT");
            } else if (key == KeyEvent.VK_RIGHT) {
                moveSnake("RIGHT");
            } else if (key == KeyEvent.VK_UP) {
                moveSnake("UP");
            } else if (key == KeyEvent.VK_DOWN) {
                moveSnake("DOWN");
            }
        }
    }
}