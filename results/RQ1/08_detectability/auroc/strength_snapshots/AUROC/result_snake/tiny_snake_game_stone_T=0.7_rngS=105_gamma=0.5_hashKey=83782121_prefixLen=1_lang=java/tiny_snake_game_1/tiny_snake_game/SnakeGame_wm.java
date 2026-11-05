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
    private static final int TILE_SIZE = 20;
    private static final int INITIAL_SNAKE_LENGTH = 3;
    private static final int DELAY = 150;

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private int score;
    private boolean gameOver;
    private char direction;
    private Timer timer;
    private boolean headlessMode;

    public SnakeGame(boolean headlessMode) {
        this.headlessMode = headlessMode;
        setPreferredSize(new Dimension(BOARD_WIDTH * TILE_SIZE, BOARD_HEIGHT * TILE_SIZE));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new TAdapter());
        initGame();
    }

    public static void main(String[] args) {
        boolean headlessMode = false;
        if (args.length > 0 && args[0].equalsIgnoreCase("headless")) {
            headlessMode = true;
        }

        if (headlessMode) {
            SnakeGame snakeGame = new SnakeGame(headlessMode);
            snakeGame.selfTest();
        } else {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame snakeGame = new SnakeGame(headlessMode);
            frame.add(snakeGame);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        }
    }

    private void startGame() {
        snake.clear();
        score = 0;
        gameOver = false;
        direction = 'R';

        for (int i = 0; i < INITIAL_SNAKE_LENGTH; i++) {
            snake.add(new Point(INITIAL_SNAKE_LENGTH - i - 1, 0));
        }

        placeFood();
        timer = new Timer(DELAY, this);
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

        if (!headlessMode) {
            repaint();
        }
    }

    private void updateGame() {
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

        snake.add(0, head);

        if (head.equals(food)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    private void renderGame(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.RED);
            g.fillOval(food.x * TILE_SIZE, food.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);

            for (Point point : snake) {
                g.setColor(Color.GREEN);
                g.fillRect(point.x * TILE_SIZE, point.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
            }

            g.setColor(Color.WHITE);
            g.setFont(new Font("Verdana", Font.BOLD, 30));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (BOARD_WIDTH * TILE_SIZE - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        } else {
            gameOverScreen(g);
        }
    }

    private void checkCollision() {
        Point head = snake.get(0);

        if (head.x >= BOARD_WIDTH || head.x < 0 || head.y >= BOARD_HEIGHT || head.y < 0) {
            gameOver = true;
        }

        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
            }
        }
    }

    private void moveSnake(String direction) {
        switch (direction) {
            case "UP":
                if (this.direction != 'D') this.direction = 'U';
                break;
            case "DOWN":
                if (this.direction != 'U') this.direction = 'D';
                break;
            case "LEFT":
                if (this.direction != 'R') this.direction = 'L';
                break;
            case "RIGHT":
                if (this.direction != 'L') this.direction = 'R';
                break;
        }
    }

    private void placeFood() {
        Random random = new Random();
        food = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        while (snake.contains(food)) {
            food = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        }
    }

    private void gameOverScreen(Graphics g) {
        String msg = "Game Over";
        g.setColor(Color.RED);
        g.setFont(new Font("Verdana", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString(msg, (BOARD_WIDTH * TILE_SIZE - metrics.stringWidth(msg)) / 2, BOARD_HEIGHT * TILE_SIZE / 2);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) || (key == KeyEvent.VK_A)) {
                moveSnake("LEFT");
            }

            if ((key == KeyEvent.VK_RIGHT) || (key == KeyEvent.VK_D)) {
                moveSnake("RIGHT");
            }

            if ((key == KeyEvent.VK_UP) || (key == KeyEvent.VK_W)) {
                moveSnake("UP");
            }

            if ((key == KeyEvent.VK_DOWN) || (key == KeyEvent.VK_S)) {
                moveSnake("DOWN");
            }
        }
    }

    public boolean selfTest() {
        startGame();
        moveSnake("RIGHT");
        updateGame();
        if (snake.get(0).x != 1 || snake.size() != INITIAL_SNAKE_LENGTH) {
            return false;
        }

        moveSnake("DOWN");
        updateGame();
        if (snake.get(0).y != 1 || snake.size() != INITIAL_SNAKE_LENGTH) {
            return false;
        }

        moveSnake("LEFT");
        updateGame();
        if (snake.get(0).x != 0 || snake.size() != INITIAL_SNAKE_LENGTH) {
            return false;
        }

        moveSnake("UP");
        updateGame();
        if (snake.get(0).y != 0 || snake.size() != INITIAL_SNAKE_LENGTH) {
            return false;
        }

        gameOver = true;
        return true;
    }

    private void initGame() {
        startGame();
    }
}