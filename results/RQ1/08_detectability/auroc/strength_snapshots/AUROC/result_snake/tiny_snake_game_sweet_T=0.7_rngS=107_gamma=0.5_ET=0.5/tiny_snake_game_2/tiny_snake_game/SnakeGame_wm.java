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
    private static final int FOOD_CHAR = 0x1F34E; // 🍎 Unicode character for food
    private static final int SNAKE_CHAR = 0x1F40D; // 🐍 Unicode character for snake

    private int[][] gameBoard;
    private int score;
    private boolean gameOver;
    private List<Point> snake;
    private Point food;
    private char direction;
    private Timer timer;
    private Random random;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame();
            frame.add(game);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            game.startGame();
        });
    }

    public SnakeGame() {
        this.gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
        this.score = 0;
        this.gameOver = false;
        this.snake = new ArrayList<>();
        this.food = new Point();
        this.direction = 'R';
        this.random = new Random();
        initializeGame();
    }

    private void initializeGame() {
        snake.clear();
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        placeFood();
        addKeyListener(new TAdapter());
        setFocusable(true);
        setBackground(Color.BLACK);
        setPreferredSize(new Dimension(BOARD_WIDTH * 20, BOARD_HEIGHT * 20));
        timer = new Timer(DELAY, new GameCycle());
        timer.start();
    }

    public void startGame() {
        initializeGame();
    }

    public void updateGame() {
        if (!gameOver) {
            moveSnake(direction);
            checkCollision();
        }
    }

    public void renderGame() {
        repaint();
    }

    private void checkCollision() {
        Point head = snake.get(0);
        if (head.x < 0 || head.y < 0 || head.x >= BOARD_WIDTH || head.y >= BOARD_HEIGHT || snake.contains(head)) {
            gameOver = true;
            timer.stop();
        }
    }

    public void moveSnake(String direction) {
        Point head = new Point(snake.get(0));
        switch (direction) {
            case "UP":
                head.y--;
                break;
            case "DOWN":
                head.y++;
                break;
            case "LEFT":
                head.x--;
                break;
            case "RIGHT":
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

    public void placeFood() {
        do {
            food.setLocation(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        } while (snake.contains(food));
    }

    public boolean selfTest() {
        // Simple self-test to ensure basic functionality
        initializeGame();
        moveSnake("RIGHT");
        moveSnake("UP");
        moveSnake("LEFT");
        moveSnake("DOWN");
        return !gameOver && score == 0;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    private void draw(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString(String.valueOf((char) FOOD_CHAR), food.x * 20, food.y * 20 + 20);

            for (Point point : snake) {
                g.setColor(Color.GREEN);
                g.setFont(new Font("Arial", Font.BOLD, 20));
                g.drawString(String.valueOf((char) SNAKE_CHAR), point.x * 20, point.y * 20 + 20);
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
        g.drawString(msg, (BOARD_WIDTH * 20 - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * 20 / 2);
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

    private class GameCycle implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (!gameOver) {
                updateGame();
            }
            renderGame();
        }
    }
}