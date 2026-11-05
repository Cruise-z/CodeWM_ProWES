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
    private static final int DELAY = 150;
    private static final int FOOD_QUANTITY = 1;
    private static final int INITIAL_SNAKE_LENGTH = 3;

    private final int[][] gameBoard;
    private final List<Point> snake;
    private final List<Point> foods;
    private int score;
    private boolean gameOver;
    private char direction;
    private Timer timer;
    private Random random;

    private boolean headlessMode;

    public SnakeGame(boolean headlessMode) {
        this.headlessMode = headlessMode;
        this.gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
        this.snake = new ArrayList<>();
        this.foods = new ArrayList<>();
        this.score = 0;
        this.gameOver = false;
        this.direction = 'R';
        this.random = new Random();

        initializeGame();
    }

    public static void main(String[] args) {
        boolean headlessMode = (args.length > 0 && args[0].equalsIgnoreCase("headless"));
        SwingUtilities.invokeLater(() -> {
            SnakeGame game = new SnakeGame(headlessMode);
            game.startGame();
        });
    }

    public void startGame() {
        if (!headlessMode) {
            JFrame frame = new JFrame("Snake Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.addKeyListener(new TAdapter());
            frame.setFocusable(true);
            frame.getContentPane().add(this);
            frame.setPreferredSize(new Dimension(BOARD_WIDTH * 15, BOARD_HEIGHT * 15));
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        }
        timer = new Timer(DELAY, new GameCycle());
        timer.start();
    }

    public void updateGame() {
        if (!gameOver) {
            moveSnake();
            checkCollision();
            placeFood();
        }
    }

    public void renderGame() {
        if (!headlessMode) {
            repaint();
        } else {
            System.out.println("Score: " + score);
            System.out.println("Snake: " + snake);
            System.out.println("Foods: " + foods);
        }
    }

    public void checkCollision() {
        // Check collision with walls
        Point head = snake.get(0);
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
        }

        // Check collision with itself
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
            }
        }
    }

    public void moveSnake(String direction) {
        switch (direction) {
            case "UP":
                this.direction = 'U';
                break;
            case "DOWN":
                this.direction = 'D';
                break;
            case "LEFT":
                this.direction = 'L';
                break;
            case "RIGHT":
                this.direction = 'R';
                break;
        }
    }

    public void placeFood() {
        if (foods.isEmpty()) {
            while (true) {
                int x = random.nextInt(BOARD_WIDTH);
                int y = random.nextInt(BOARD_HEIGHT);
                Point food = new Point(x, y);
                if (!snake.contains(food)) {
                    foods.add(food);
                    break;
                }
            }
        }
    }

    public boolean selfTest() {
        // Basic test to ensure the game can start and handle a few moves
        snake.clear();
        foods.clear();
        gameOver = false;
        score = 0;
        initializeGame();

        // Make a few moves
        moveSnake("RIGHT");
        updateGame();
        moveSnake("RIGHT");
        updateGame();
        moveSnake("DOWN");
        updateGame();

        return !gameOver && score == 0;
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    private void draw(Graphics g) {
        if (!gameOver) {
            // Draw foods
            for (Point food : foods) {
                g.setColor(Color.RED);
                g.fillRect(food.x * 15, food.y * 15, 15, 15);
            }

            // Draw snake
            for (Point point : snake) {
                g.setColor(Color.GREEN);
                g.fillRect(point.x * 15, point.y * 15, 15, 15);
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
        g.drawString(msg, (BOARD_WIDTH * 15 - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * 15 / 2);
    }

    private void initializeGame() {
        snake.clear();
        foods.clear();
        for (int i = 0; i < INITIAL_SNAKE_LENGTH; i++) {
            snake.add(new Point(3 - i, 0));
        }
        placeFood();
        direction = 'R';
        gameOver = false;
        score = 0;
    }

    private class GameCycle implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            updateGame();
            renderGame();
            if (gameOver) {
                timer.stop();
            }
        }
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (direction != 'R')) {
                moveSnake("LEFT");
            }

            if ((key == KeyEvent.VK_RIGHT) && (direction != 'L')) {
                moveSnake("RIGHT");
            }

            if ((key == KeyEvent.VK_UP) && (direction != 'D')) {
                moveSnake("UP");
            }

            if ((key == KeyEvent.VK_DOWN) && (direction != 'U')) {
                moveSnake("DOWN");
            }
        }
    }

    private void moveSnake() {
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

        // Check if snake eats food
        if (foods.contains(head)) {
            foods.remove(head);
            score += 10;
        } else {
            snake.remove(snake.size() - 1);
        }
    }
}