import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SnakeGame implements ActionListener, KeyListener {
    private static final int WIDTH = 20;
    private static final int HEIGHT = 20;
    private static final int DOT_SIZE = 20;
    private static final int ALL_DOTS = 900;
    private static final int RAND_POS = 29;
    private static final int DELAY = 140;

    private final int[][] gameBoard = new int[HEIGHT][WIDTH];
    private int score = 0;
    private boolean gameOver = false;
    private boolean inMenu = true;
    private boolean isHeadless = false;

    private final List<Point> snakeDots = new ArrayList<>();
    private final Timer timer = new Timer(DELAY, this);
    private final Random random = new Random();

    private int apple_x;
    private int apple_y;

    private enum Direction { UP, DOWN, LEFT, RIGHT }
    private Direction direction = Direction.RIGHT;

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame();
        for (String arg : args) {
            if ("-headless".equals(arg)) {
                game.isHeadless = true;
            }
        }
        game.initGame();
    }

    public void startGame() {
        snakeDots.add(new Point(WIDTH / 2, HEIGHT / 2));

        locateApple();

        timer.start();
    }

    public void initGame() {
        JFrame frame = null;

        if (!isHeadless) {
            frame = new JFrame("Snake Game");
            frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            frame.setSize(400, 450);
            frame.setResizable(false);
            frame.getContentPane().add(this);
            frame.setVisible(true);

            frame.addKeyListener(this);
        }

        startGame();

        if (isHeadless) {
            headlessGameLoop();
        }
    }

    public void updateGame() {
        checkApple();
        checkCollision();
        moveSnake();
    }

    public void renderGame(Graphics g) {
        if (!gameOver && !inMenu) {
            g.setColor(Color.RED);
            g.fillOval(apple_x, apple_y, DOT_SIZE, DOT_SIZE);

            for (Point dot : snakeDots) {
                g.setColor(Color.BLUE);
                g.fillRect(dot.x * DOT_SIZE, dot.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);
            }
        } else if (inMenu) {
            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 24));
            g.drawString("Press any key to start", WIDTH * DOT_SIZE / 2 - 150, HEIGHT * DOT_SIZE / 2);
        } else {
            gameOver(g);
        }
    }

    public void checkCollision() {
        for (int z = snakeDots.size() - 1; z > 0; z--) {
            if ((z > 4) && (snakeDots.get(0).x == snakeDots.get(z).x)
                    && (snakeDots.get(0).y == snakeDots.get(z).y)) {
                gameOver = true;
            }
        }

        if (snakeDots.get(0).y >= HEIGHT) {
            gameOver = true;
        }
        if (snakeDots.get(0).y < 0) {
            gameOver = true;
        }
        if (snakeDots.get(0).x >= WIDTH) {
            gameOver = true;
        }
        if (snakeDots.get(0).x < 0) {
            gameOver = true;
        }
    }

    public void moveSnake() {
        for (int z = snakeDots.size() - 1; z > 0; z--) {
            snakeDots.set(z, snakeDots.get(z - 1));
        }

        switch (direction) {
            case RIGHT -> snakeDots.set(0, new Point(snakeDots.get(0).x + 1, snakeDots.get(0).y));
            case LEFT -> snakeDots.set(0, new Point(snakeDots.get(0).x - 1, snakeDots.get(0).y));
            case UP -> snakeDots.set(0, new Point(snakeDots.get(0).x, snakeDots.get(0).y - 1));
            case DOWN -> snakeDots.set(0, new Point(snakeDots.get(0).x, snakeDots.get(0).y + 1));
        }
    }

    public void placeFood() {
        apple_x = ((random.nextInt(RAND_POS) + 2) * DOT_SIZE);
        apple_y = ((random.nextInt(RAND_POS) + 2) * DOT_SIZE);
    }

    public void checkApple() {
        if (snakeDots.get(0).x == apple_x / DOT_SIZE &&
            snakeDots.get(0).y == apple_y / DOT_SIZE) {

            snakeDots.add(new Point());
            score += 1;
            locateApple();
        }
    }

    public void locateApple() {
        apple_x = ((random.nextInt(RAND_POS) + 2) * DOT_SIZE);
        apple_y = ((random.nextInt(RAND_POS) + 2) * DOT_SIZE);

        for (Point dot : snakeDots) {
            if (dot.x == apple_x / DOT_SIZE && dot.y == apple_y / DOT_SIZE) {
                locateApple();
            }
        }
    }

    public void gameOver(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Arial", Font.BOLD, 24);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.BLACK);
        g.setFont(small);
        g.drawString(msg, (WIDTH * DOT_SIZE - metr.stringWidth(msg)) / 2, HEIGHT * DOT_SIZE / 2);
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        doDrawing(g);
    }

    public void doDrawing(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;

        for (int y = 0; y < HEIGHT * DOT_SIZE; y += DOT_SIZE) {
            for (int x = 0; x < WIDTH * DOT_SIZE; x += DOT_SIZE) {
                if (x % (DOT_SIZE * 2) == 0) {
                    if (y % (DOT_SIZE * 2) == 0) g2d.setColor(Color.LIGHT_GRAY);
                    else g2d.setColor(Color.GRAY);
                } else if (y % (DOT_SIZE * 2) == 0) g2d.setColor(Color.GRAY);
                else g2d.setColor(Color.LIGHT_GRAY);
                g2d.fillRect(x, y, DOT_SIZE, DOT_SIZE);
            }
        }
        renderGame(g);
    }

    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
        }
        repaint();
    }

    public void keyPressed(KeyEvent e) {
        inMenu = false;
        int key = e.getKeyCode();

        switch (key) {
            case KeyEvent.VK_UP -> {
                if (direction != Direction.DOWN) {
                    direction = Direction.UP;
                }
            }
            case KeyEvent.VK_DOWN -> {
                if (direction != Direction.UP) {
                    direction = Direction.DOWN;
                }
            }
            case KeyEvent.VK_LEFT -> {
                if (direction != Direction.RIGHT) {
                    direction = Direction.LEFT;
                }
            }
            case KeyEvent.VK_RIGHT -> {
                if (direction != Direction.LEFT) {
                    direction = Direction.RIGHT;
                }
            }
        }
    }

    public void keyReleased(KeyEvent e) {}

    public void keyTyped(KeyEvent e) {}

    public boolean selfTest() {
        // Simple test to ensure the game mechanics work correctly
        startGame();

        // Move right until an apple is eaten
        direction = Direction.RIGHT;
        for (int i = 0; i < WIDTH; i++) {
            actionPerform(new ActionEvent(this, ActionEvent.ACTION_PERFORMED, "test"));
        }
        if (snakeDots.size() != 2 || score != 1) return false;

        // Move down and check for collision with the wall
        direction = Direction.DOWN;
        for (int i = 0; i < HEIGHT + 2; i++) {
            actionPerform(new ActionEvent(this, ActionEvent.ACTION_PERFORMED, "test"));
        }
        return gameOver;
    }

    public void headlessGameLoop() {
        while (!gameOver) {
            try {
                Thread.sleep(DELAY);
            } catch (InterruptedException ignored) {}
            actionPerformed(null);
        }
        System.out.println("Game Over. Final Score: " + score);
    }
}