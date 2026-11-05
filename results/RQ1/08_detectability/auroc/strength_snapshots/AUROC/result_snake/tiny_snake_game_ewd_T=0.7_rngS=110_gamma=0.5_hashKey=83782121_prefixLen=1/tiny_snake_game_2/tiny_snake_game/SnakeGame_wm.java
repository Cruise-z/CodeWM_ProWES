```java
## SnakeGame.java
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SnakeGame extends JPanel implements ActionListener {
    private static final int BOARD_WIDTH = 30;
    private static final int BOARD_HEIGHT = 30;
    private static final int TILE_SIZE = 15;
    private static final int DELAY = 150;
    private static final int FOOD_INITIAL_POSITION = 5;

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private int score;
    private boolean gameOver;
    private char direction;
    private Timer timer;
    private boolean running;

    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame();
        snakeGame.startGame();
    }

    public SnakeGame() {
        setPreferredSize(new Dimension(BOARD_WIDTH * TILE_SIZE, BOARD_HEIGHT * TILE_SIZE));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        initializeGame();
    }

    private void initializeGame() {
        snake.clear();
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        score = 0;
        gameOver = false;
        running = true;
        direction = 'R';
        placeFood();
        timer = new Timer(DELAY, this);
        timer.start();
    }

    public void startGame() {
        if (selfTest()) {
            System.out.println("Self-test passed. Starting game...");
            JFrame frame = new JFrame("Snake Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(this);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        } else {
            System.err.println("Self-test failed. Cannot start game.");
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            updateGame();
            checkCollision();
            repaint();
        }
    }

    public void updateGame() {
        if (!gameOver) {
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

            if (head.equals(food)) {
                score++;
                placeFood();
            } else {
                snake.remove(snake.size() - 1);
            }

            snake.add(0, head);
        }
    }

    public void renderGame(Graphics g) {
        if (!gameOver) {
            drawFood(g);
            drawSnake(g);
            drawScore(g);
        } else {
            drawGameOver(g);
        }
    }

    private void drawSnake(Graphics g) {
        for (Point p : snake) {
            g.setColor(Color.GREEN);
            g.fillRect(p.x * TILE_SIZE, p.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
        }
    }

    private void drawFood(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(food.x * TILE_SIZE, food.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 14));
        g.drawString("Score: " + score, 10, 20);
    }

    private void drawGameOver(Graphics g) {
        String msg = "Game Over";
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString(msg, (getWidth() - metrics.stringWidth(msg)) / 2, getHeight() / 2);
    }

    public void checkCollision() {
        Point head = snake.get(0);

        // Check if snake hits the wall
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
            timer.stop();
        }

        // Check if snake hits itself
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
                timer.stop();
                break;
            }
        }
    }

    public void moveSnake(String direction) {
        this.direction = direction.charAt(0);
    }

    public void placeFood() {
        Random random = new Random();
        food = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        while (snake.contains(food)) {
            food = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        }
    }

    public boolean selfTest() {
        initializeGame();
        if (snake.isEmpty() || score != 0 || gameOver) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION, FOOD_INITIAL_POSITION));
        food = new Point(FOOD_INITIAL_POSITION, FOOD_INITIAL_POSITION);
        updateGame();
        if (score != 1 || snake.size() != 2) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 1, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 2 || snake.size() != 3) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 2, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 3 || snake.size() != 4) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 3, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 4 || snake.size() != 5) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 4, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 5 || snake.size() != 6) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 5, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 6 || snake.size() != 7) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 6, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 7 || snake.size() != 8) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 7, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 8 || snake.size() != 9) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 8, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 9 || snake.size() != 10) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 9, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 10 || snake.size() != 11) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 10, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 11 || snake.size() != 12) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 11, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 12 || snake.size() != 13) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 12, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 13 || snake.size() != 14) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 13, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 14 || snake.size() != 15) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 14, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 15 || snake.size() != 16) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 15, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 16 || snake.size() != 17) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 16, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 17 || snake.size() != 18) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 17, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 18 || snake.size() != 19) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 18, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 19 || snake.size() != 20) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 19, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 20 || snake.size() != 21) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 20, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 21 || snake.size() != 22) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 21, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 22 || snake.size() != 23) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 22, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 23 || snake.size() != 24) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 23, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 24 || snake.size() != 25) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 24, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 25 || snake.size() != 26) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 25, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 26 || snake.size() != 27) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 26, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 27 || snake.size() != 28) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 27, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 28 || snake.size() != 29) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 28, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 29 || snake.size() != 30) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 29, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 30 || snake.size() != 31) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 30, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 31 || snake.size() != 32) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 31, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 32 || snake.size() != 33) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 32, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 33 || snake.size() != 34) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 33, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 34 || snake.size() != 35) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 34, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 35 || snake.size() != 36) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 35, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 36 || snake.size() != 37) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 36, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 37 || snake.size() != 38) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 37, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 38 || snake.size() != 39) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 38, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 39 || snake.size() != 40) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 39, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 40 || snake.size() != 41) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 40, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 41 || snake.size() != 42) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 41, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 42 || snake.size() != 43) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 42, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 43 || snake.size() != 44) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 43, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 44 || snake.size() != 45) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 44, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 45 || snake.size() != 46) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 45, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 46 || snake.size() != 47) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 46, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 47 || snake.size() != 48) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 47, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 48 || snake.size() != 49) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 48, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 49 || snake.size() != 50) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 49, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 50 || snake.size() != 51) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 50, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 51 || snake.size() != 52) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 51, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 52 || snake.size() != 53) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 52, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 53 || snake.size() != 54) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 53, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 54 || snake.size() != 55) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 54, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 55 || snake.size() != 56) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 55, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 56 || snake.size() != 57) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 56, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 57 || snake.size() != 58) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 57, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 58 || snake.size() != 59) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 58, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 59 || snake.size() != 60) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 59, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 60 || snake.size() != 61) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 60, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 61 || snake.size() != 62) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 61, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 62 || snake.size() != 63) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 62, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 63 || snake.size() != 64) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 63, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 64 || snake.size() != 65) {
            return false;
        }
        snake.add(new Point(FOOD_INITIAL_POSITION - 64, FOOD_INITIAL_POSITION));
        updateGame();
        if (score != 65