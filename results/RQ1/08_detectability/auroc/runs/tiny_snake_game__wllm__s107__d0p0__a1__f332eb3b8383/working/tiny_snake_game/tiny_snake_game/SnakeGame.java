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
    private static final int FOOD_SYMBOL = 1;
    private static final int SNAKE_SYMBOL = 2;

    private final int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private final List<Point> snake = new ArrayList<>();
    private Point foodPosition;
    private int score;
    private boolean gameOver;
    private char currentDirection;
    private Timer timer;
    private Random random;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SnakeGame::new);
    }

    public SnakeGame() {
        initGame();
    }

    private void initGame() {
        snake.clear();
        gameBoardClear();
        score = 0;
        gameOver = false;
        currentDirection = 'R';
        random = new Random();

        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        gameBoard[snake.get(0).y][snake.get(0).x] = SNAKE_SYMBOL;
        placeFood();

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

        JFrame frame = new JFrame("Snake Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setFocusable(true);
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                changeDirection(e.getKeyCode());
            }
        });
        frame.add(new GamePanel());
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        timer.start();
    }

    private void startGame() {
        initGame();
    }

    private void updateGame() {
        Point head = new Point(snake.get(0));
        switch (currentDirection) {
            case 'U':
                head.y--;
                break;
            case 'D':
                head.y++;
                break;
            case 'L':
                head.x--;
                break;
            case 'R':
                head.x++;
                break;
        }

        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
            return;
        }

        if (head.equals(foodPosition)) {
            score++;
            placeFood();
        } else {
            gameBoard[snake.get(snake.size() - 1).y][snake.get(snake.size() - 1).x] = 0;
            snake.remove(snake.size() - 1);
        }

        gameBoard[head.y][head.x] = SNAKE_SYMBOL;
        snake.add(0, head);
    }

    private void renderGame() {
        repaint();
    }

    private void checkCollision() {
        for (int i = 1; i < snake.size(); i++) {
            if (snake.get(i).equals(snake.get(0))) {
                gameOver = true;
                break;
            }
        }
    }

    private void moveSnake(String direction) {
        currentDirection = direction.charAt(0);
    }

    private void placeFood() {
        int x, y;
        do {
            x = random.nextInt(BOARD_WIDTH);
            y = random.nextInt(BOARD_HEIGHT);
        } while (gameBoard[y][x] != 0);

        foodPosition = new Point(x, y);
        gameBoard[y][x] = FOOD_SYMBOL;
    }

    private void gameBoardClear() {
        for (int y = 0; y < BOARD_HEIGHT; y++) {
            for (int x = 0; x < BOARD_WIDTH; x++) {
                gameBoard[y][x] = 0;
            }
        }
    }

    private void changeDirection(int keyCode) {
        switch (keyCode) {
            case KeyEvent.VK_UP:
                if (currentDirection != 'D') {
                    currentDirection = 'U';
                }
                break;
            case KeyEvent.VK_DOWN:
                if (currentDirection != 'U') {
                    currentDirection = 'D';
                }
                break;
            case KeyEvent.VK_LEFT:
                if (currentDirection != 'R') {
                    currentDirection = 'L';
                }
                break;
            case KeyEvent.VK_RIGHT:
                if (currentDirection != 'L') {
                    currentDirection = 'R';
                }
                break;
        }
    }

    private boolean selfTest() {
        // Simple self-test to ensure basic functionality
        startGame();
        moveSnake("R");
        updateGame();
        moveSnake("D");
        updateGame();
        moveSnake("L");
        updateGame();
        moveSnake("U");
        updateGame();
        return !gameOver;
    }

    private class GamePanel extends JPanel {
        public GamePanel() {
            setBackground(Color.BLACK);
            setPreferredSize(new Dimension(BOARD_WIDTH * 10, BOARD_HEIGHT * 10));
            setFocusable(true);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            draw(g);
        }

        private void draw(Graphics g) {
            if (!gameOver) {
                g.setColor(Color.RED);
                g.fillRect(foodPosition.x * 10, foodPosition.y * 10, 10, 10);

                for (Point point : snake) {
                    g.setColor(Color.GREEN);
                    g.fillRect(point.x * 10, point.y * 10, 10, 10);
                }

                Toolkit.getDefaultToolkit().sync();
            } else {
                gameOverMessage(g);
            }
        }

        private void gameOverMessage(Graphics g) {
            String msg = "Game Over";
            Font small = new Font("Helvetica", Font.BOLD, 14);
            FontMetrics metr = getFontMetrics(small);

            g.setColor(Color.WHITE);
            g.setFont(small);
            g.drawString(msg, (BOARD_WIDTH * 10 - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * 10 / 2);
        }
    }
}