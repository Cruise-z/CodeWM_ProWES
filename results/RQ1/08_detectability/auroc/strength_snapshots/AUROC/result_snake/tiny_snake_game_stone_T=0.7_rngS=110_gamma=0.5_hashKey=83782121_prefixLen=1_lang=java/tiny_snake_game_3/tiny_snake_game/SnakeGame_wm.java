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
    private static final int DELAY = 140;
    private static final int FOOD_INITIAL_POSITION = 5;

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private int score;
    private boolean gameOver;
    private char direction;
    private Timer timer;
    private boolean runningInHeadlessMode;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SnakeGame snakeGame = new SnakeGame(false);
            snakeGame.startGame();
        });
    }

    public SnakeGame(boolean headless) {
        this.runningInHeadlessMode = headless;
        setPreferredSize(new Dimension(BOARD_WIDTH * TILE_SIZE, BOARD_HEIGHT * TILE_SIZE));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new TAdapter());
        initializeGame();
    }

    public void startGame() {
        snake.clear();
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        placeFood();
        score = 0;
        gameOver = false;
        direction = 'R';
        if (!runningInHeadlessMode) {
            timer = new Timer(DELAY, this);
            timer.start();
        }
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

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (!gameOver) {
            draw(g);
        } else {
            drawGameOver(g);
        }
    }

    private void draw(Graphics g) {
        if (food != null) {
            g.setColor(Color.RED);
            g.fillOval(food.x * TILE_SIZE, food.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
        }

        for (Point point : snake) {
            g.setColor(Color.GREEN);
            g.fillRect(point.x * TILE_SIZE, point.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
        }

        String scoreText = "Score: " + score;
        g.setColor(Color.WHITE);
        g.setFont(new Font("Helvetica", Font.BOLD, 14));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString(scoreText, (BOARD_WIDTH * TILE_SIZE - metrics.stringWidth(scoreText)) / 2, g.getFont().getSize());
    }

    private void drawGameOver(Graphics g) {
        String msg = "Game Over";
        g.setColor(Color.WHITE);
        g.setFont(new Font("Helvetica", Font.BOLD, 14));
        FontMetrics metr = getFontMetrics(g.getFont());
        g.drawString(msg, (BOARD_WIDTH * TILE_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * TILE_SIZE / 2);

        String scoreText = "Score: " + score;
        g.drawString(scoreText, (BOARD_WIDTH * TILE_SIZE - metr.stringWidth(scoreText)) / 2, BOARD_HEIGHT * TILE_SIZE / 2 + 30);
    }

    public void updateGame() {
        if (gameOver) {
            return;
        }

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

    public void checkCollision() {
        Point head = snake.get(0);

        if (head.x >= BOARD_WIDTH || head.x < 0 || head.y >= BOARD_HEIGHT || head.y < 0) {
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
        switch (direction.toUpperCase()) {
            case "UP":
                if (this.direction != 'D') {
                    this.direction = 'U';
                }
                break;
            case "DOWN":
                if (this.direction != 'U') {
                    this.direction = 'D';
                }
                break;
            case "LEFT":
                if (this.direction != 'R') {
                    this.direction = 'L';
                }
                break;
            case "RIGHT":
                if (this.direction != 'L') {
                    this.direction = 'R';
                }
                break;
        }
    }

    public void placeFood() {
        Random random = new Random();
        int foodX = random.nextInt(BOARD_WIDTH);
        int foodY = random.nextInt(BOARD_HEIGHT);
        food = new Point(foodX, foodY);
    }

    public boolean selfTest() {
        // Basic self-test to ensure the game can start and handle a few moves
        startGame();
        moveSnake("RIGHT");
        updateGame();
        checkCollision();
        return !gameOver && score == 0 && snake.size() == 1;
    }

    private void initializeGame() {
        if (selfTest()) {
            System.out.println("Self-test passed.");
        } else {
            System.err.println("Self-test failed.");
        }
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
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
    }
}