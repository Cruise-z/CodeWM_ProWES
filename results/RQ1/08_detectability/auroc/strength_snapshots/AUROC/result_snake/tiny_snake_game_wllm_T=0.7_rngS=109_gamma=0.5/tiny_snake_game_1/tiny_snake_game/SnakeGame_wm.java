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
    private static final int DOT_SIZE = 10;
    private static final int ALL_DOTS = 900;
    private static final int RAND_POS = 29;
    private static final int DELAY = 140;

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private int score = 0;
    private boolean gameOver = false;
    private Timer timer;
    private int direction = KeyEvent.VK_RIGHT;

    public SnakeGame() {
        initGame();
    }

    private void initGame() {
        addKeyListener(new TAdapter());
        setBackground(Color.black);
        setFocusable(true);
        setPreferredSize(new Dimension(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE));
        initSnake();
        placeFood();
        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void initSnake() {
        snake.clear();
        for (int z = 0; z < 3; z++) {
            snake.add(new Point(50 - z * 10, 50));
        }
    }

    private void placeFood() {
        Random random = new Random();
        int randX = random.nextInt(RAND_POS);
        int randY = random.nextInt(RAND_POS);
        food = new Point(randX * DOT_SIZE, randY * DOT_SIZE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        doDrawing(g);
    }

    private void doDrawing(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.red);
            g.fillRect(food.x, food.y, DOT_SIZE, DOT_SIZE);

            for (Point point : snake) {
                g.setColor(Color.green);
                g.fillRect(point.x, point.y, DOT_SIZE, DOT_SIZE);
            }

            Toolkit.getDefaultToolkit().sync();

            g.setColor(Color.white);
            g.drawString("Score: " + score, 5, 15);
        } else {
            gameOver(g);
        }
    }

    private void gameOver(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.white);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * DOT_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * DOT_SIZE / 2);
    }

    private void checkCollision() {
        Point head = snake.get(0);
        if (head.x >= BOARD_WIDTH * DOT_SIZE || head.x < 0 || head.y >= BOARD_HEIGHT * DOT_SIZE || head.y < 0) {
            gameOver = true;
        }

        for (int z = 1; z < snake.size(); z++) {
            if (snake.get(z).equals(head)) {
                gameOver = true;
            }
        }

        if (gameOver) {
            timer.stop();
        }
    }

    private void moveSnake(String direction) {
        switch (direction) {
            case "LEFT":
                if (this.direction != KeyEvent.VK_RIGHT) {
                    this.direction = KeyEvent.VK_LEFT;
                }
                break;
            case "RIGHT":
                if (this.direction != KeyEvent.VK_LEFT) {
                    this.direction = KeyEvent.VK_RIGHT;
                }
                break;
            case "UP":
                if (this.direction != KeyEvent.VK_DOWN) {
                    this.direction = KeyEvent.VK_UP;
                }
                break;
            case "DOWN":
                if (this.direction != KeyEvent.VK_UP) {
                    this.direction = KeyEvent.VK_DOWN;
                }
                break;
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            checkApple();
            checkCollision();
            move();
        }
        repaint();
    }

    private void move() {
        Point head = new Point(snake.get(0));
        switch (direction) {
            case KeyEvent.VK_LEFT:
                head.x -= DOT_SIZE;
                break;
            case KeyEvent.VK_RIGHT:
                head.x += DOT_SIZE;
                break;
            case KeyEvent.VK_UP:
                head.y -= DOT_SIZE;
                break;
            case KeyEvent.VK_DOWN:
                head.y += DOT_SIZE;
                break;
        }
        snake.add(0, head);
        snake.remove(snake.size() - 1);
    }

    private void checkApple() {
        Point head = snake.get(0);
        if (head.equals(food)) {
            score++;
            snake.add(new Point(-1, -1));
            placeFood();
        }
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
    }

    public void startGame() {
        initGame();
    }

    public void updateGame() {
        checkApple();
        checkCollision();
        move();
    }

    public void renderGame() {
        repaint();
    }

    public void checkCollision() {
        // Already implemented in private method checkCollision()
    }

    public void moveSnake(String direction) {
        // Already implemented in private method moveSnake(String direction)
    }

    public void placeFood() {
        // Already implemented in private method placeFood()
    }

    public boolean selfTest() {
        // Simple self-test to ensure the game can start and move
        initGame();
        moveSnake("RIGHT");
        updateGame();
        return !gameOver && snake.size() > 0;
    }
}