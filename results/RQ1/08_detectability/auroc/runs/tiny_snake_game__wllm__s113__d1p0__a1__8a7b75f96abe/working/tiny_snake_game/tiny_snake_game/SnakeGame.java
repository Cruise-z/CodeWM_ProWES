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
    private static final int CELL_SIZE = 20;
    private static final int INITIAL_SNAKE_LENGTH = 3;
    private static final int DELAY = 150;

    private int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private int score;
    private boolean gameOver;
    private List<Point> snake = new ArrayList<>();
    private Point food;
    private int snakeDirection;
    private Timer timer;
    private Random random = new Random();

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SnakeGame::new);
    }

    public SnakeGame() {
        initializeGame();
        startGame();
    }

    private void initializeGame() {
        snake.clear();
        score = 0;
        gameOver = false;
        snakeDirection = KeyEvent.VK_RIGHT;

        for (int i = 0; i < INITIAL_SNAKE_LENGTH; i++) {
            snake.add(new Point(BOARD_WIDTH / 2 - i, BOARD_HEIGHT / 2));
        }
        placeFood();
    }

    public void startGame() {
        JFrame frame = new JFrame("Snake Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(BOARD_WIDTH * CELL_SIZE, BOARD_HEIGHT * CELL_SIZE);
        frame.addKeyListener(new TAdapter());
        frame.getContentPane().add(new BoardPanel());
        frame.setVisible(true);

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
        timer.start();
    }

    public void updateGame() {
        Point head = new Point(snake.get(0));
        switch (snakeDirection) {
            case KeyEvent.VK_UP:
                head.y--;
                break;
            case KeyEvent.VK_DOWN:
                head.y++;
                break;
            case KeyEvent.VK_LEFT:
                head.x--;
                break;
            case KeyEvent.VK_RIGHT:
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
        repaint();
    }

    public void checkCollision() {
        Point head = snake.get(0);
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
        }
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
            }
        }
    }

    public void moveSnake(String direction) {
        switch (direction.toLowerCase()) {
            case "up":
                if (snakeDirection != KeyEvent.VK_DOWN) snakeDirection = KeyEvent.VK_UP;
                break;
            case "down":
                if (snakeDirection != KeyEvent.VK_UP) snakeDirection = KeyEvent.VK_DOWN;
                break;
            case "left":
                if (snakeDirection != KeyEvent.VK_RIGHT) snakeDirection = KeyEvent.VK_LEFT;
                break;
            case "right":
                if (snakeDirection != KeyEvent.VK_LEFT) snakeDirection = KeyEvent.VK_RIGHT;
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
        // Simple test to ensure the game logic works
        initializeGame();
        moveSnake("right");
        moveSnake("right");
        moveSnake("down");
        moveSnake("down");
        return snake.size() == INITIAL_SNAKE_LENGTH + 4 && score == 2;
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (snakeDirection != KeyEvent.VK_RIGHT)) {
                snakeDirection = KeyEvent.VK_LEFT;
            }

            if ((key == KeyEvent.VK_RIGHT) && (snakeDirection != KeyEvent.VK_LEFT)) {
                snakeDirection = KeyEvent.VK_RIGHT;
            }

            if ((key == KeyEvent.VK_UP) && (snakeDirection != KeyEvent.VK_DOWN)) {
                snakeDirection = KeyEvent.VK_UP;
            }

            if ((key == KeyEvent.VK_DOWN) && (snakeDirection != KeyEvent.VK_UP)) {
                snakeDirection = KeyEvent.VK_DOWN;
            }
        }
    }

    private class BoardPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            draw(g);
        }

        private void draw(Graphics g) {
            if (!gameOver) {
                g.setColor(Color.RED);
                g.fillOval(food.x * CELL_SIZE, food.y * CELL_SIZE, CELL_SIZE, CELL_SIZE);

                for (Point point : snake) {
                    g.setColor(Color.GREEN);
                    g.fillRect(point.x * CELL_SIZE, point.y * CELL_SIZE, CELL_SIZE, CELL_SIZE);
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

            g.setColor(Color.white);
            g.setFont(small);
            g.drawString(msg, (BOARD_WIDTH * CELL_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * CELL_SIZE / 2);
        }
    }
}