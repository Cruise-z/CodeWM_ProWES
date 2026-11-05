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

    private final int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private int score = 0;
    private boolean gameOver = false;
    private boolean leftDirection = false;
    private boolean rightDirection = true;
    private boolean upDirection = false;
    private boolean downDirection = false;
    private Timer timer;
    private Random random;

    public SnakeGame() {
        initGame();
    }

    private void initGame() {
        addKeyListener(new TAdapter());
        setBackground(Color.black);
        setFocusable(true);

        snake.clear();
        snake.add(new Point(5, 5));
        snake.add(new Point(4, 5));
        snake.add(new Point(3, 5));

        random = new Random();
        placeFood();

        timer = new Timer(DELAY, this);
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        doDrawing(g);
    }

    private void doDrawing(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.red);
            g.fillRect(food.x * DOT_SIZE, food.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);

            for (Point point : snake) {
                g.setColor(Color.green);
                g.fillRect(point.x * DOT_SIZE, point.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);
            }

            Toolkit.getDefaultToolkit().sync();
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
        for (int z = snake.size() - 1; z > 0; z--) {
            if ((z > 4) && (snake.get(0).x == snake.get(z).x) && (snake.get(0).y == snake.get(z).y)) {
                gameOver = true;
            }
        }

        if (snake.get(0).y >= BOARD_HEIGHT || snake.get(0).y < 0) {
            gameOver = true;
        }

        if (snake.get(0).x >= BOARD_WIDTH || snake.get(0).x < 0) {
            gameOver = true;
        }

        if (gameOver) {
            timer.stop();
        }
    }

    private void moveSnake(String direction) {
        Point head = snake.get(0);
        Point newHead = new Point(head);

        switch (direction) {
            case "LEFT":
                newHead.x--;
                break;
            case "RIGHT":
                newHead.x++;
                break;
            case "UP":
                newHead.y--;
                break;
            case "DOWN":
                newHead.y++;
                break;
        }

        snake.add(0, newHead);
        snake.remove(snake.size() - 1);
    }

    private void placeFood() {
        int r = random.nextInt(RAND_POS);
        food = new Point(r, random.nextInt(RAND_POS));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            checkCollision();
            if (snake.get(0).equals(food)) {
                score++;
                placeFood();
                moveSnake(getCurrentDirection());
                snake.add(new Point(-1, -1)); // Add a new segment to the snake
            } else {
                moveSnake(getCurrentDirection());
            }
        }

        repaint();
    }

    private String getCurrentDirection() {
        if (leftDirection) {
            return "LEFT";
        } else if (rightDirection) {
            return "RIGHT";
        } else if (upDirection) {
            return "UP";
        } else if (downDirection) {
            return "DOWN";
        }
        return "";
    }

    private class TAdapter extends KeyAdapter {

        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (!rightDirection)) {
                leftDirection = true;
                upDirection = false;
                downDirection = false;
            }

            if ((key == KeyEvent.VK_RIGHT) && (!leftDirection)) {
                rightDirection = true;
                upDirection = false;
                downDirection = false;
            }

            if ((key == KeyEvent.VK_UP) && (!downDirection)) {
                upDirection = true;
                rightDirection = false;
                leftDirection = false;
            }

            if ((key == KeyEvent.VK_DOWN) && (!upDirection)) {
                downDirection = true;
                rightDirection = false;
                leftDirection = false;
            }
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame game = new SnakeGame();
        frame.add(game);
        frame.setSize(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        if (args.length > 0 && args[0].equals("--headless")) {
            game.selfTest();
        }
    }

    public void startGame() {
        initGame();
    }

    public void updateGame() {
        checkCollision();
        moveSnake(getCurrentDirection());
    }

    public void renderGame() {
        repaint();
    }

    public void checkCollision() {
        // Collision logic is already implemented in actionPerformed
    }

    public void moveSnake(String direction) {
        // Movement logic is already implemented in actionPerformed
    }

    public void placeFood() {
        // Food placement logic is already implemented in actionPerformed
    }

    public boolean selfTest() {
        // Simple self-test to ensure basic functionality
        initGame();
        moveSnake("RIGHT");
        moveSnake("DOWN");
        moveSnake("LEFT");
        moveSnake("UP");

        if (snake.get(0).x != 5 || snake.get(0).y != 5) {
            System.out.println("Self-test failed: Snake did not return to starting position.");
            return false;
        }

        System.out.println("Self-test passed.");
        return true;
    }
}