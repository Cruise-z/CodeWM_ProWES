import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SnakeGame implements ActionListener {
    private static final int WIDTH = 30;
    private static final int HEIGHT = 20;
    private static final int DOT_SIZE = 20;
    private static final int ALL_DOTS = WIDTH * HEIGHT;
    private static final int RAND_POS = 29;
    private static final int DELAY = 140;

    private final int[][] gameBoard = new int[HEIGHT][WIDTH];
    private final List<Point> snakeDots = new ArrayList<>();
    private int apple_x;
    private int apple_y;

    private int dots;
    private boolean leftDirection = false;
    private boolean rightDirection = true;
    private boolean upDirection = false;
    private boolean downDirection = false;
    private boolean inGame = true;
    private boolean headless = false;

    private Timer timer;
    private Random random;
    private int score;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame();

            if (args.length > 0 && "--headless".equals(args[0])) {
                game.headless = true;
            }

            if (!game.headless) {
                frame.setBounds(50, 50, 600, 450);
                frame.setResizable(false);
                frame.add(game);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setVisible(true);
            }
            game.initGame();
        });
    }

    public SnakeGame() {
        initGame();
    }

    public void initGame() {
        random = new Random();
        snakeDots.clear();
        score = 0;
        inGame = true;
        dots = 3;

        for (int z = 0; z < dots; z++) {
            snakeDots.add(new Point(50 - z * DOT_SIZE, 50));
        }

        locateApple();

        timer = new Timer(DELAY, this);
        timer.start();

        addKeyListener(new TAdapter());
        setFocusable(true);
    }

    public void startGame() {
        inGame = true;
    }

    public void updateGame() {
        checkApple();
        checkCollision();
        moveSnake();
    }

    public void renderGame() {
        if (headless) {
            return;
        }
        Graphics g = this.getGraphics();
        draw(g);
    }

    public void checkCollision() {
        for (int z = dots; z > 0; z--) {
            if ((z > 4) && (snakeDots.get(0).x == snakeDots.get(z).x) && (snakeDots.get(0).y == snakeDots.get(z).y)) {
                inGame = false;
            }
        }
        if (snakeDots.get(0).y >= HEIGHT * DOT_SIZE) {
            inGame = false;
        }
        if (snakeDots.get(0).y < 0) {
            inGame = false;
        }
        if (snakeDots.get(0).x >= WIDTH * DOT_SIZE) {
            inGame = false;
        }
        if (snakeDots.get(0).x < 0) {
            inGame = false;
        }
        if (!inGame) {
            timer.stop();
        }
    }

    public void moveSnake() {
        for (int z = dots; z > 0; z--) {
            snakeDots.set(z, snakeDots.get((z - 1)));
        }
        if (leftDirection) {
            snakeDots.set(0, new Point(snakeDots.get(0).x - DOT_SIZE, snakeDots.get(0).y));
        }
        if (rightDirection) {
            snakeDots.set(0, new Point(snakeDots.get(0).x + DOT_SIZE, snakeDots.get(0).y));
        }
        if (upDirection) {
            snakeDots.set(0, new Point(snakeDots.get(0).x, snakeDots.get(0).y - DOT_SIZE));
        }
        if (downDirection) {
            snakeDots.set(0, new Point(snakeDots.get(0).x, snakeDots.get(0).y + DOT_SIZE));
        }
    }

    public void placeFood() {
        locateApple();
    }

    public void checkApple() {
        if (snakeDots.get(0).x == apple_x && snakeDots.get(0).y == apple_y) {
            dots++;
            locateApple();
            score += 10;
        }
    }

    public void selfTest() {
        // Simple test to verify game mechanics.
        initGame();
        moveSnake();
        checkCollision();
        checkApple();
        System.out.println("Self-test completed.");
    }

    private void draw(Graphics g) {
        if (inGame) {
            g.setColor(Color.RED);
            g.fillOval(apple_x, apple_y, DOT_SIZE, DOT_SIZE);

            for (Point dot : snakeDots) {
                g.setColor(Color.BLUE);
                g.fillRect(dot.x, dot.y, DOT_SIZE, DOT_SIZE);
            }
            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            FontMetrics fm = getFontMetrics(g.getFont());
            g.drawString(String.format("Score: %d", score), (WIDTH * DOT_SIZE - fm.stringWidth(String.format("Score: %d", score))) / 2, DOT_SIZE / 2);

            Toolkit.getDefaultToolkit().sync();
        } else {
            gameOver(g);
        }
    }

    private void gameOver(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 20);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.BLACK);
        g.setFont(small);
        g.drawString(msg, (WIDTH * DOT_SIZE - metr.stringWidth(msg)) / 2, HEIGHT * DOT_SIZE / 2);

        String scoreMsg = String.format("Score: %d", score);
        Font scoreFont = new Font("Arial", Font.BOLD, 20);
        FontMetrics scoreMetrics = getFontMetrics(scoreFont);
        g.setFont(scoreFont);
        g.drawString(scoreMsg, (WIDTH * DOT_SIZE - scoreMetrics.stringWidth(scoreMsg)) / 2, (HEIGHT * DOT_SIZE / 2) + DOT_SIZE);
    }

    private void locateApple() {
        int r = (int) (Math.random() * RAND_POS);
        apple_x = (r * DOT_SIZE);

        r = (int) (Math.random() * RAND_POS);
        apple_y = (r * DOT_SIZE);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (inGame) {
            checkApple();
            checkCollision();
            moveSnake();
        }
        repaint();
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {

            int key = e.getKeyCode();

            if (key == KeyEvent.VK_LEFT && (!rightDirection)) {
                leftDirection = true;
                upDirection = false;
                downDirection = false;
            }
            if (key == KeyEvent.VK_RIGHT && (!leftDirection)) {
                rightDirection = true;
                upDirection = false;
                downDirection = false;
            }
            if (key == KeyEvent.VK_UP && (!downDirection)) {
                upDirection = true;
                rightDirection = false;
                leftDirection = false;
            }
            if (key == KeyEvent.VK_DOWN && (!upDirection)) {
                downDirection = true;
                rightDirection = false;
                leftDirection = false;
            }
        }
    }
}