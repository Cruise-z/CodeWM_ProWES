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
    private static final int FOOD_SIZE = 10;
    private static final int INITIAL_SNAKE_SIZE = 3;

    private int[][] gameBoard;
    private int score;
    private boolean gameOver;
    private List<Point> snake;
    private Point food;
    private Timer timer;
    private Direction direction;
    private boolean runningHeadless;

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame();
        game.main(args);
    }

    public void main(String[] args) {
        if (args.length > 0 && args[0].equals("headless")) {
            runningHeadless = true;
            selfTest();
        } else {
            runningHeadless = false;
            startGame();
        }
    }

    public void startGame() {
        gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
        snake = new ArrayList<>();
        score = 0;
        gameOver = false;
        direction = Direction.RIGHT;

        // Initialize snake
        for (int i = 0; i < INITIAL_SNAKE_SIZE; i++) {
            snake.add(new Point(BOARD_WIDTH / 2 - i, BOARD_HEIGHT / 2));
        }

        placeFood();

        if (!runningHeadless) {
            JFrame frame = new JFrame("Snake Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());
            frame.addKeyListener(new TAdapter());
            frame.add(new GamePanel(), BorderLayout.CENTER);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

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
    }

    public void updateGame() {
        if (!gameOver) {
            Point head = new Point(snake.get(0));
            switch (direction) {
                case UP:
                    head.y--;
                    break;
                case DOWN:
                    head.y++;
                    break;
                case LEFT:
                    head.x--;
                    break;
                case RIGHT:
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
    }

    public void renderGame() {
        if (!runningHeadless) {
            GamePanel panel = (GamePanel) ((JFrame) SwingUtilities.getWindowAncestor(timer)).getContentPane().getComponent(0);
            panel.repaint();
        }
    }

    public void checkCollision() {
        Point head = snake.get(0);

        // Check for wall collision
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
        }

        // Check for self-collision
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
            }
        }

        if (gameOver) {
            timer.stop();
        }
    }

    public void moveSnake(String direction) {
        switch (direction) {
            case "UP":
                if (this.direction != Direction.DOWN) this.direction = Direction.UP;
                break;
            case "DOWN":
                if (this.direction != Direction.UP) this.direction = Direction.DOWN;
                break;
            case "LEFT":
                if (this.direction != Direction.RIGHT) this.direction = Direction.LEFT;
                break;
            case "RIGHT":
                if (this.direction != Direction.LEFT) this.direction = Direction.RIGHT;
                break;
        }
    }

    public void placeFood() {
        Random random = new Random();
        food = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        while (snake.contains(food)) {
            food = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        }
    }

    public boolean selfTest() {
        // Simple self-test to ensure game logic works
        startGame();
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

    private class GamePanel extends JPanel {
        public GamePanel() {
            setBackground(Color.BLACK);
            setPreferredSize(new Dimension(BOARD_WIDTH * FOOD_SIZE, BOARD_HEIGHT * FOOD_SIZE));
            setFocusable(true);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            draw(g);
        }

        private void draw(Graphics g) {
            if (!gameOver) {
                // Draw food
                g.setColor(Color.RED);
                g.fillRect(food.x * FOOD_SIZE, food.y * FOOD_SIZE, FOOD_SIZE, FOOD_SIZE);

                // Draw snake
                for (Point point : snake) {
                    g.setColor(Color.GREEN);
                    g.fillRect(point.x * FOOD_SIZE, point.y * FOOD_SIZE, FOOD_SIZE, FOOD_SIZE);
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
            g.drawString(msg, (BOARD_WIDTH * FOOD_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * FOOD_SIZE / 2);
        }
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (direction != Direction.RIGHT)) {
                direction = Direction.LEFT;
            }

            if ((key == KeyEvent.VK_RIGHT) && (direction != Direction.LEFT)) {
                direction = Direction.RIGHT;
            }

            if ((key == KeyEvent.VK_UP) && (direction != Direction.DOWN)) {
                direction = Direction.UP;
            }

            if ((key == KeyEvent.VK_DOWN) && (direction != Direction.UP)) {
                direction = Direction.DOWN;
            }
        }
    }
}