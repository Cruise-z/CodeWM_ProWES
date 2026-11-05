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

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private final List<Point> snake = new ArrayList<>();
    private Point foodPosition;
    private int score;
    private boolean gameOver;
    private char direction;
    private Timer timer;
    private boolean running;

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
        snake.clear();
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        score = 0;
        gameOver = false;
        direction = 'R';
        running = false;
        placeFood();
        resetGameBoard();
    }

    private void resetGameBoard() {
        for (int i = 0; i < BOARD_WIDTH; i++) {
            for (int j = 0; j < BOARD_HEIGHT; j++) {
                gameBoard[i][j] = 0;
            }
        }
        for (Point p : snake) {
            gameBoard[p.x][p.y] = SNAKE_SYMBOL;
        }
        gameBoard[foodPosition.x][foodPosition.y] = FOOD_SYMBOL;
    }

    public void startGame() {
        if (running) return;
        running = true;
        timer = new Timer(DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                renderGame();
                checkCollision();
            }
        });
        timer.start();
    }

    private void updateGame() {
        if (!running || gameOver) return;

        Point head = new Point(snake.get(0));
        switch (direction) {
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

        if (head.equals(foodPosition)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }

        snake.add(0, head);
        resetGameBoard();
    }

    private void renderGame() {
        if (!running || gameOver) return;

        JFrame frame = new JFrame("Snake Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(BOARD_WIDTH * 10, BOARD_HEIGHT * 10);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);

        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                changeDirection(e);
            }
        });

        frame.add(new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                draw(g);
            }
        });

        frame.setVisible(true);
    }

    private void draw(Graphics g) {
        for (int i = 0; i < BOARD_WIDTH; i++) {
            for (int j = 0; j < BOARD_HEIGHT; j++) {
                switch (gameBoard[i][j]) {
                    case FOOD_SYMBOL:
                        g.setColor(Color.RED);
                        break;
                    case SNAKE_SYMBOL:
                        g.setColor(Color.GREEN);
                        break;
                    default:
                        g.setColor(Color.BLACK);
                        break;
                }
                g.fillRect(i * 10, j * 10, 10, 10);
            }
        }

        if (gameOver) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Game Over", (BOARD_WIDTH * 10 - metrics.stringWidth("Game Over")) / 2, BOARD_HEIGHT * 10 / 2);
            timer.stop();
        }
    }

    private void checkCollision() {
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

    private void moveSnake(String direction) {
        this.direction = direction.charAt(0);
    }

    private void placeFood() {
        Random random = new Random();
        do {
            foodPosition = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        } while (gameBoard[foodPosition.x][foodPosition.y] != 0);
    }

    private void changeDirection(KeyEvent e) {
        int key = e.getKeyCode();

        if ((key == KeyEvent.VK_LEFT) && (direction != 'R')) {
            direction = 'L';
        }

        if ((key == KeyEvent.VK_RIGHT) && (direction != 'L')) {
            direction = 'R';
        }

        if ((key == KeyEvent.VK_UP) && (direction != 'D')) {
            direction = 'U';
        }

        if ((key == KeyEvent.VK_DOWN) && (direction != 'U')) {
            direction = 'D';
        }
    }

    public boolean selfTest() {
        initializeGame();
        if (snake.size() != 1 || score != 0 || gameOver) {
            return false;
        }

        placeFood();
        if (foodPosition == null || gameBoard[foodPosition.x][foodPosition.y] != FOOD_SYMBOL) {
            return false;
        }

        moveSnake("R");
        updateGame();
        if (snake.size() != 1 || score != 0 || gameOver) {
            return false;
        }

        moveSnake("U");
        updateGame();
        if (snake.size() != 1 || score != 0 || gameOver) {
            return false;
        }

        moveSnake("L");
        updateGame();
        if (snake.size() != 1 || score != 0 || gameOver) {
            return false;
        }

        moveSnake("D");
        updateGame();
        if (snake.size() != 1 || score != 0 || gameOver) {
            return false;
        }

        return true;
    }
}