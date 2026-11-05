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

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private final List<Point> snakeDots = new ArrayList<>();
    private int foodX;
    private int foodY;
    private int direction = RIGHT;
    private int score = 0;
    private boolean gameOver = false;
    private Timer timer;
    private Random random;

    public SnakeGame() {
        initGame();
    }

    private void initGame() {
        addKeyListener(new TAdapter());
        setBackground(Color.black);
        setFocusable(true);

        random = new Random();
        snakeDots.add(new Point(50, 50));
        locateFood();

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
            g.fillOval(foodX, foodY, DOT_SIZE, DOT_SIZE);

            for (Point dot : snakeDots) {
                g.setColor(Color.green);
                g.fillRect(dot.x, dot.y, DOT_SIZE, DOT_SIZE);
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
        for (int z = snakeDots.size() - 1; z > 0; z--) {
            if ((z > 4) && (snakeDots.get(z).equals(snakeDots.get(0)))) {
                gameOver = true;
            }
        }

        if (snakeDots.get(0).y >= BOARD_HEIGHT * DOT_SIZE) {
            gameOver = true;
        }

        if (snakeDots.get(0).y < 0) {
            gameOver = true;
        }

        if (snakeDots.get(0).x >= BOARD_WIDTH * DOT_SIZE) {
            gameOver = true;
        }

        if (snakeDots.get(0).x < 0) {
            gameOver = true;
        }

        if (gameOver) {
            timer.stop();
        }
    }

    private void moveSnake(String direction) {
        Point head = snakeDots.get(0);
        Point nextHead = new Point(head);

        switch (direction) {
            case "LEFT":
                nextHead.x -= DOT_SIZE;
                break;
            case "RIGHT":
                nextHead.x += DOT_SIZE;
                break;
            case "UP":
                nextHead.y -= DOT_SIZE;
                break;
            case "DOWN":
                nextHead.y += DOT_SIZE;
                break;
        }

        snakeDots.add(0, nextHead);
        snakeDots.remove(snakeDots.size() - 1);
    }

    private void placeFood() {
        int r = (int) (random.nextDouble() * RAND_POS);
        foodX = ((r * DOT_SIZE));

        r = (int) (random.nextDouble() * RAND_POS);
        foodY = ((r * DOT_SIZE));
    }

    private void locateFood() {
        int r = (int) (random.nextDouble() * RAND_POS);
        foodX = ((r * DOT_SIZE));

        r = (int) (random.nextDouble() * RAND_POS);
        foodY = ((r * DOT_SIZE));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            checkFood();
            checkCollision();
            moveSnake(getDirectionString(direction));
        }

        repaint();
    }

    private void checkFood() {
        Point head = snakeDots.get(0);
        if ((head.x == foodX) && (head.y == foodY)) {
            score++;
            snakeDots.add(new Point(-1, -1));
            locateFood();
        }
    }

    private String getDirectionString(int direction) {
        switch (direction) {
            case LEFT:
                return "LEFT";
            case RIGHT:
                return "RIGHT";
            case UP:
                return "UP";
            case DOWN:
                return "DOWN";
            default:
                return "RIGHT";
        }
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (direction != RIGHT)) {
                direction = LEFT;
            }

            if ((key == KeyEvent.VK_RIGHT) && (direction != LEFT)) {
                direction = RIGHT;
            }

            if ((key == KeyEvent.VK_UP) && (direction != DOWN)) {
                direction = UP;
            }

            if ((key == KeyEvent.VK_DOWN) && (direction != UP)) {
                direction = DOWN;
            }
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame game = new SnakeGame();

        frame.add(game);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Run self-test
        if (!game.selfTest()) {
            System.err.println("Self-test failed!");
        }
    }

    public void startGame() {
        initGame();
    }

    public void updateGame() {
        checkFood();
        checkCollision();
        moveSnake(getDirectionString(direction));
    }

    public void renderGame() {
        repaint();
    }

    public void checkCollision() {
        checkCollision();
    }

    public void moveSnake(String direction) {
        moveSnake(direction);
    }

    public void placeFood() {
        locateFood();
    }

    public boolean selfTest() {
        // Simple self-test to ensure basic functionality
        startGame();
        moveSnake("RIGHT");
        moveSnake("DOWN");
        moveSnake("LEFT");
        moveSnake("UP");
        return !gameOver && score == 0;
    }
}