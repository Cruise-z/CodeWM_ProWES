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
    private static final int DOT_SIZE = 10;
    private static final int ALL_DOTS = 900;
    private static final int RAND_POS = 29;
    private static final int DELAY = 140;

    private final int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private int score;
    private boolean gameOver;
    private boolean inGame;
    private Timer timer;
    private char direction;
    private boolean leftDirection = false;
    private boolean rightDirection = true;
    private boolean upDirection = false;
    private boolean downDirection = false;
    private boolean headlessMode;

    public SnakeGame(boolean headlessMode) {
        this.headlessMode = headlessMode;
        initGame();
    }

    public static void main(String[] args) {
        boolean headless = (args.length > 0 && args[0].equals("headless"));
        EventQueue.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame(headless);
            frame.add(game);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE);
            frame.setLocationRelativeTo(null);
            frame.setVisible(!headless);
            if (headless) {
                game.selfTest();
            }
        });
    }

    private void initGame() {
        snake.clear();
        score = 0;
        gameOver = false;
        inGame = true;
        direction = 'R';

        snake.add(new Point(50, 50));
        locateFood();

        timer = new Timer(DELAY, this);
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (inGame) {
            checkCollision();
            moveSnake(String.valueOf(direction));
            if (!gameOver) {
                checkFoodCollision();
            }
        } else {
            timer.stop();
        }
        repaint();
    }

    public void startGame() {
        initGame();
    }

    public void updateGame() {
        moveSnake(String.valueOf(direction));
        checkCollision();
        checkFoodCollision();
    }

    public void renderGame() {
        repaint();
    }

    public void checkCollision() {
        // Check for head collision with body
        for (int z = snake.size() - 1; z > 0; z--) {
            if ((z > 4) && (snake.get(0).x == snake.get(z).x) && (snake.get(0).y == snake.get(z).y)) {
                gameOver = true;
            }
        }

        // Check for head collision with border
        if (snake.get(0).y >= BOARD_HEIGHT * DOT_SIZE) {
            gameOver = true;
        }
        if (snake.get(0).y < 0) {
            gameOver = true;
        }
        if (snake.get(0).x >= BOARD_WIDTH * DOT_SIZE) {
            gameOver = true;
        }
        if (snake.get(0).x < 0) {
            gameOver = true;
        }

        if (!gameOver) {
            return;
        }

        timer.stop();
    }

    public void moveSnake(String direction) {
        for (int z = snake.size() - 1; z > 0; z--) {
            snake.get(z).setLocation(snake.get(z - 1));
        }

        switch (direction) {
            case "L":
                snake.get(0).x -= DOT_SIZE;
                break;
            case "R":
                snake.get(0).x += DOT_SIZE;
                break;
            case "U":
                snake.get(0).y -= DOT_SIZE;
                break;
            case "D":
                snake.get(0).y += DOT_SIZE;
                break;
        }
    }

    public void placeFood() {
        locateFood();
    }

    private void checkFoodCollision() {
        if (snake.get(0).equals(food)) {
            score++;
            locateFood();
            snake.add(new Point());
        }
    }

    private void locateFood() {
        Random random = new Random();
        int randX = ((random.nextInt(RAND_POS) * DOT_SIZE));
        int randY = ((random.nextInt(RAND_POS) * DOT_SIZE));
        food = new Point(randX, randY);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (!inGame) {
            drawGameOver(g);
        } else {
            drawFood(g);
            drawSnake(g);
            Toolkit.getDefaultToolkit().sync();
        }
    }

    private void drawFood(Graphics g) {
        g.setColor(Color.RED);
        g.fillRect(food.x, food.y, DOT_SIZE, DOT_SIZE);
    }

    private void drawSnake(Graphics g) {
        for (Point point : snake) {
            g.setColor(Color.GREEN);
            g.fillRect(point.x, point.y, DOT_SIZE, DOT_SIZE);
        }
    }

    private void drawGameOver(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * DOT_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * DOT_SIZE / 2);
    }

    private class TAdapter extends KeyAdapter {

        @Override
        public void keyPressed(KeyEvent e) {

            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (!rightDirection)) {
                leftDirection = true;
                upDirection = false;
                downDirection = false;
                direction = 'L';
            }

            if ((key == KeyEvent.VK_RIGHT) && (!leftDirection)) {
                rightDirection = true;
                upDirection = false;
                downDirection = false;
                direction = 'R';
            }

            if ((key == KeyEvent.VK_UP) && (!downDirection)) {
                upDirection = true;
                rightDirection = false;
                leftDirection = false;
                direction = 'U';
            }

            if ((key == KeyEvent.VK_DOWN) && (!upDirection)) {
                downDirection = true;
                rightDirection = false;
                leftDirection = false;
                direction = 'D';
            }
        }
    }

    public boolean selfTest() {
        // Simple self-test: check if snake can move and grow when eating food
        initGame();
        snake.clear();
        snake.add(new Point(50, 50));
        food = new Point(60, 50); // Place food next to the snake

        moveSnake("R");
        checkFoodCollision(); // Snake should eat the food and grow
        if (snake.size() != 2 || score != 1) {
            return false;
        }

        // Move snake into wall to trigger game over
        for (int i = 0; i < BOARD_WIDTH; i++) {
            moveSnake("R");
            checkCollision();
            if (gameOver) {
                return true;
            }
        }
        return false;
    }
}