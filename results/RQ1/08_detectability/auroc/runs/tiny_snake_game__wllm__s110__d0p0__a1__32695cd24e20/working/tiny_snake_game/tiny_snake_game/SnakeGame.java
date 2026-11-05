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
    private static final int DELAY = 150;
    private static final int DOT_SIZE = 10;
    private static final int ALL_DOTS = 900;
    private static final int RAND_POS = 29;
    private static final int LEFT = 0;
    private static final int RIGHT = 1;
    private static final int UP = 2;
    private static final int DOWN = 3;

    private final int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private int score;
    private boolean gameOver;
    private int direction;
    private List<Point> snake;
    private Point food;
    private Timer timer;
    private Random random;

    public SnakeGame() {
        initGame();
    }

    private void initGame() {
        setBackground(Color.black);
        setFocusable(true);
        setPreferredSize(new Dimension(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE));
        addKeyListener(new TAdapter());

        snake = new ArrayList<>();
        random = new Random();

        initSnake();
        placeFood();

        direction = RIGHT;
        gameOver = false;
        score = 0;

        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void initSnake() {
        snake.clear();
        for (int i = 4; i >= 0; i--) {
            snake.add(new Point(i, 0));
        }
    }

    private void placeFood() {
        int rX = random.nextInt(RAND_POS);
        int rY = random.nextInt(RAND_POS);
        food = new Point(rX, rY);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        doDrawing(g);
    }

    private void doDrawing(Graphics g) {
        if (!gameOver) {
            drawFood(g);
            drawSnake(g);
            Toolkit.getDefaultToolkit().sync();
        } else {
            gameOverMessage(g);
        }
    }

    private void drawFood(Graphics g) {
        g.setColor(Color.red);
        g.fillOval(food.x * DOT_SIZE, food.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);
    }

    private void drawSnake(Graphics g) {
        for (Point dot : snake) {
            g.setColor(Color.green);
            g.fillRect(dot.x * DOT_SIZE, dot.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);
        }
    }

    private void gameOverMessage(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.white);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * DOT_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * DOT_SIZE / 2);
    }

    private void checkCollision() {
        // Check if head collides with body
        for (int z = snake.size() - 1; z > 0; z--) {
            if ((z > 4) && (snake.get(z).equals(snake.get(0)))) {
                gameOver = true;
            }
        }

        // Check if head touches left border
        if (snake.get(0).x == -1) {
            gameOver = true;
        }

        // Check if head touches right border
        if (snake.get(0).x == BOARD_WIDTH) {
            gameOver = true;
        }

        // Check if head touches top border
        if (snake.get(0).y == -1) {
            gameOver = true;
        }

        // Check if head touches bottom border
        if (snake.get(0).y == BOARD_HEIGHT) {
            gameOver = true;
        }

        if (gameOver) {
            timer.stop();
        }
    }

    private void moveSnake(String direction) {
        switch (direction) {
            case "LEFT":
                if (this.direction != RIGHT) {
                    this.direction = LEFT;
                }
                break;
            case "RIGHT":
                if (this.direction != LEFT) {
                    this.direction = RIGHT;
                }
                break;
            case "UP":
                if (this.direction != DOWN) {
                    this.direction = UP;
                }
                break;
            case "DOWN":
                if (this.direction != UP) {
                    this.direction = DOWN;
                }
                break;
        }
    }

    private void updateGame() {
        checkCollision();
        checkFoodCollision();

        Point head = snake.get(0);
        Point newHead = new Point(head.x, head.y);

        switch (direction) {
            case LEFT:
                newHead.x--;
                break;
            case RIGHT:
                newHead.x++;
                break;
            case UP:
                newHead.y--;
                break;
            case DOWN:
                newHead.y++;
                break;
        }

        snake.add(0, newHead);
        snake.remove(snake.size() - 1);
    }

    private void checkFoodCollision() {
        if (snake.get(0).equals(food)) {
            score++;
            placeFood();
            snake.add(new Point(-1, -1)); // Add a new segment to the snake
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
        }
        repaint();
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

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame game = new SnakeGame();
        frame.add(game);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        if (!game.selfTest()) {
            System.out.println("Self-test failed!");
        }
    }

    public void startGame() {
        initGame();
    }

    public void renderGame() {
        repaint();
    }

    public void checkCollision() {
        // This method is already defined and used in updateGame()
    }

    public void moveSnake(String direction) {
        // This method is already defined and used in keyPressed()
    }

    public void placeFood() {
        // This method is already defined and used in initGame() and checkFoodCollision()
    }

    public boolean selfTest() {
        // Simple self-test: Initialize game and perform basic operations
        initGame();
        moveSnake("RIGHT");
        updateGame();
        moveSnake("DOWN");
        updateGame();
        return !gameOver;
    }
}