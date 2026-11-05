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
    private int score;
    private boolean gameOver;
    private int direction;
    private Timer timer;
    private boolean inHeadlessMode;

    public SnakeGame() {
        initGame();
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame();
            frame.add(game);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }

    private void initGame() {
        score = 0;
        gameOver = false;
        direction = RIGHT;
        snakeDots.clear();

        for (int z = 0; z < 3; z++) {
            snakeDots.add(new Point(50 - z * 10, 50));
        }

        locateFood();
        timer = new Timer(DELAY, this);
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (!gameOver) {
            draw(g);
        } else {
            gameOver(g);
        }
    }

    private void draw(Graphics g) {
        if (!inHeadlessMode) {
            g.setColor(Color.red);
            g.fillRect(foodX, foodY, DOT_SIZE, DOT_SIZE);

            for (Point dot : snakeDots) {
                g.setColor(Color.green);
                g.fillRect(dot.x, dot.y, DOT_SIZE, DOT_SIZE);
            }

            Toolkit.getDefaultToolkit().sync();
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
        Point head = snakeDots.get(0);

        // Check collision with body
        for (int z = 1; z < snakeDots.size(); z++) {
            if (head.equals(snakeDots.get(z))) {
                gameOver = true;
            }
        }

        // Check collision with walls
        if (head.x >= BOARD_WIDTH * DOT_SIZE) {
            gameOver = true;
        }
        if (head.x < 0) {
            gameOver = true;
        }
        if (head.y >= BOARD_HEIGHT * DOT_SIZE) {
            gameOver = true;
        }
        if (head.y < 0) {
            gameOver = true;
        }

        if (gameOver) {
            timer.stop();
        }
    }

    private void moveSnake(String direction) {
        Point head = new Point(snakeDots.get(0));

        switch (direction) {
            case "LEFT":
                head.x -= DOT_SIZE;
                break;
            case "RIGHT":
                head.x += DOT_SIZE;
                break;
            case "UP":
                head.y -= DOT_SIZE;
                break;
            case "DOWN":
                head.y += DOT_SIZE;
                break;
        }

        snakeDots.add(0, head);
        snakeDots.remove(snakeDots.size() - 1);
    }

    private void placeFood() {
        Random rand = new Random();
        int r = rand.nextInt(RAND_POS);
        foodX = ((r * DOT_SIZE));

        r = rand.nextInt(RAND_POS);
        foodY = ((r * DOT_SIZE));
    }

    private void locateFood() {
        int r = (int) (Math.random() * RAND_POS);
        foodX = ((r * DOT_SIZE));

        r = (int) (Math.random() * RAND_POS);
        foodY = ((r * DOT_SIZE));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            checkApple();
            checkCollision();
            moveSnake(getDirectionAsString(direction));
        }

        repaint();
    }

    private void checkApple() {
        Point head = snakeDots.get(0);
        if (head.x == foodX && head.y == foodY) {
            score++;
            snakeDots.add(new Point(-1, -1));
            locateFood();
        }
    }

    private void startGame() {
        initGame();
    }

    private void updateGame() {
        checkCollision();
        moveSnake(getDirectionAsString(direction));
    }

    private void renderGame() {
        repaint();
    }

    private void moveSnake() {
        moveSnake(getDirectionAsString(direction));
    }

    private void selfTest() {
        // Simple self-test to ensure basic functionality
        initGame();
        moveSnake("RIGHT");
        moveSnake("UP");
        checkCollision();
        checkApple();
        locateFood();
        System.out.println("Self-test completed.");
    }

    private String getDirectionAsString(int direction) {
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
                return "RIGHT"; // Default direction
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
}