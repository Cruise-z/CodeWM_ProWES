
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
    private static final int WIDTH = 30;
    private static final int HEIGHT = 20;
    private static final int DOT_SIZE = 20;
    private static final int ALL_DOTS = 900;
    private static final int RAND_POS = 29;
    private static final int DELAY = 140;

    private final Timer timer;
    private final List<Point> snake;
    private final int[][] gameBoard;
    private int apple_x;
    private int apple_y;

    private int score;
    private boolean inGame;
    private boolean leftDirection = false;
    private boolean rightDirection = true;
    private boolean upDirection = false;
    private boolean downDirection = false;
    private boolean headlessMode = false;

    public SnakeGame(boolean headless) {
        this.headlessMode = headless;
        initGame();
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame(false);
            frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            frame.setSize(600, 400);
            frame.getContentPane().add(game.getPanel());
            frame.setVisible(true);

            if (game.selfTest()) {
                System.out.println("Self-test passed.");
            } else {
                System.out.println("Self-test failed.");
            }
        });
    }

    public void startGame() {
        initSnake();
        locateApple();
        inGame = true;
        timer.start();
    }

    public void initGame() {
        snake = new ArrayList<>();
        gameBoard = new int[HEIGHT][WIDTH];
        timer = new Timer(DELAY, new GameCycle());
        addKeyListener(new TAdapter());
        setFocusable(true);
    }

    public void initSnake() {
        snake.clear();
        snake.add(new Point(50, 50));
    }

    public void locateApple() {
        Random random = new Random();
        apple_x = ((random.nextInt(RAND_POS) * DOT_SIZE));
        apple_y = ((random.nextInt(RAND_POS) * DOT_SIZE));
    }

    public void updateGame() {
        checkApple();
        checkCollision();
        moveSnake();
    }

    public void renderGame() {
        if (!headlessMode) {
            repaint();
        }
    }

    public void checkApple() {
        if (snake.get(0).x == apple_x && snake.get(0).y == apple_y) {
            score += 10;
            locateApple();
            snake.add(new Point());
        }
    }

    public void checkCollision() {
        for (int z = snake.size() - 1; z > 0; z--) {
            if (snake.get(0).equals(snake.get(z))) {
                inGame = false;
            }
        }

        if (snake.get(0).y >= HEIGHT * DOT_SIZE) {
            inGame = false;
        }
        if (snake.get(0).y < 0) {
            inGame = false;
        }
        if (snake.get(0).x >= WIDTH * DOT_SIZE) {
            inGame = false;
        }
        if (snake.get(0).x < 0) {
            inGame = false;
        }
        if (!inGame) {
            timer.stop();
        }
    }

    public void moveSnake() {
        for (int z = snake.size() - 1; z > 0; z--) {
            snake.set(z, snake.get((z - 1)));
        }
        if (leftDirection) {
            snake.set(0, new Point(snake.get(0).x - DOT_SIZE, snake.get(0).y));
        }
        if (rightDirection) {
            snake.set(0, new Point(snake.get(0).x + DOT_SIZE, snake.get(0).y));
        }
        if (upDirection) {
            snake.set(0, new Point(snake.get(0).x, snake.get(0).y - DOT_SIZE));
        }
        if (downDirection) {
            snake.set(0, new Point(snake.get(0).x, snake.get(0).y + DOT_SIZE));
        }
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawObjects(g);
    }

    public void drawObjects(Graphics g) {

        if (inGame) {
            g.setColor(Color.RED);
            g.fillOval(apple_x, apple_y, DOT_SIZE, DOT_SIZE);

            for (Point point : snake) {
                g.setColor(Color.BLUE);
                g.fillRect(point.x, point.y, DOT_SIZE, DOT_SIZE);
            }
            Toolkit.getDefaultToolkit().sync();

        } else {

            gameOver(g);
        }
    }

    public void gameOver(Graphics g) {

        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.white);
        g.setFont(small);
        g.drawString(msg, (WIDTH * DOT_SIZE - metr.stringWidth(msg)) / 2, HEIGHT * DOT_SIZE / 2);
    }

    public void moveSnake(String direction) {
        switch (direction.toLowerCase()) {
            case "left":
                if (!rightDirection) {
                    leftDirection = true;
                    upDirection = false;
                    downDirection = false;
                }
                break;
            case "right":
                if (!leftDirection) {
                    rightDirection = true;
                    upDirection = false;
                    downDirection = false;
                }
                break;
            case "up":
                if (!downDirection) {
                    upDirection = true;
                    rightDirection = false;
                    leftDirection = false;
                }
                break;
            case "down":
                if (!upDirection) {
                    downDirection = true;
                    rightDirection = false;
                    leftDirection = false;
                }
                break;
            default:
                // Ignore unrecognized directions
                break;
        }
    }

    public void placeFood() {
        locateApple();
    }

    public boolean selfTest() {
        // Simple test to check game mechanics
        startGame();

        // Move right until collision
        for (int i = 0; i < 40; i++) {
            moveSnake("right");
            updateGame();
        }
        checkCollision();
        // Check if game over when colliding with wall
        if (!inGame) {
            return false;
        }

        // Move down and check for no collision
        moveSnake("down");
        updateGame();
        checkCollision();
        // Check if game continues
        return inGame;
    }

    public JComponent getPanel() {
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                SnakeGame.this.paintComponent(g);
            }
        };

        return panel;
    }

    class TAdapter extends KeyAdapter {

        @Override
        public void keyPressed(KeyEvent e) {

            int key = e.getKeyCode();

            if (key == KeyEvent.VK_LEFT) {
                moveSnake("left");
            }
            if (key == KeyEvent.VK_RIGHT) {
                moveSnake("right");
            }
            if (key == KeyEvent.VK_UP) {
                moveSnake("up");
            }
            if (key == KeyEvent.VK_DOWN) {
                moveSnake("down");
            }
        }
    }

    class GameCycle implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (inGame) {

                updateGame();
            }
            renderGame();
        }
    }
}