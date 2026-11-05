import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Random;

public class SnakeGame extends JPanel implements ActionListener {
    private static final int BOARD_WIDTH = 30;
    private static final int BOARD_HEIGHT = 30;
    private static final int DELAY = 140;
    private static final int ALL_DOTS = 900;
    private static final int DOT_SIZE = 10;
    private static final int RANDOM_POS = 29;

    private final int[] x = new int[ALL_DOTS];
    private final int[] y = new int[ALL_DOTS];

    private int dots;
    private int foodX;
    private int foodY;

    private boolean leftDirection = false;
    private boolean rightDirection = true;
    private boolean upDirection = false;
    private boolean downDirection = false;
    private boolean inGame = true;
    private boolean gameOver = false;
    private int score = 0;

    private Timer timer;
    private final Random random;

    public SnakeGame() {
        initGame();
        random = new Random();
    }

    private void initGame() {
        addKeyListener(new TAdapter());
        setBackground(Color.black);
        setFocusable(true);
        setPreferredSize(new Dimension(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE));
        loadImages();
        initGameObjects();
    }

    private void loadImages() {
        // In this simple implementation, images are not used.
        // You can extend this by adding Image objects and loading them here.
    }

    private void initGameObjects() {
        dots = 3;

        for (int z = 0; z < dots; z++) {
            x[z] = 50 - z * 10;
            y[z] = 50;
        }

        locateFood();
        timer = new Timer(DELAY, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        doDrawing(g);
    }

    private void doDrawing(Graphics g) {
        if (inGame) {
            drawFood(g);
            drawSnake(g);
            Toolkit.getDefaultToolkit().sync();
        } else {
            gameOver(g);
        }
    }

    private void drawFood(Graphics g) {
        g.setColor(Color.yellow);
        g.fillOval(foodX, foodY, DOT_SIZE, DOT_SIZE);
    }

    private void drawSnake(Graphics g) {
        for (int z = 0; z < dots; z++) {
            if (z == 0) {
                g.setColor(Color.green);
            } else {
                g.setColor(new Color(45, 180, 0));
            }
            g.fillRect(x[z], y[z], DOT_SIZE, DOT_SIZE);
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
        for (int z = dots; z > 0; z--) {
            if ((z > 4) && (x[0] == x[z]) && (y[0] == y[z])) {
                inGame = false;
            }
        }

        if (y[0] >= BOARD_HEIGHT * DOT_SIZE) {
            inGame = false;
        }

        if (y[0] < 0) {
            inGame = false;
        }

        if (x[0] >= BOARD_WIDTH * DOT_SIZE) {
            inGame = false;
        }

        if (x[0] < 0) {
            inGame = false;
        }

        if (!inGame) {
            timer.stop();
            gameOver = true;
        }
    }

    private void moveSnake() {
        for (int z = dots; z > 0; z--) {
            x[z] = x[(z - 1)];
            y[z] = y[(z - 1)];
        }

        if (leftDirection) {
            x[0] -= DOT_SIZE;
        }

        if (rightDirection) {
            x[0] += DOT_SIZE;
        }

        if (upDirection) {
            y[0] -= DOT_SIZE;
        }

        if (downDirection) {
            y[0] += DOT_SIZE;
        }
    }

    private void locateFood() {
        int r = (int) (Math.random() * RANDOM_POS);
        foodX = ((r * DOT_SIZE));

        r = (int) (Math.random() * RANDOM_POS);
        foodY = ((r * DOT_SIZE));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (inGame) {
            checkCollision();
            checkFood();
            moveSnake();
        }

        repaint();
    }

    private void checkFood() {
        if ((x[0] == foodX) && (y[0] == foodY)) {
            dots++;
            score += 10;
            locateFood();
        }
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
        SnakeGame snakeGame = new SnakeGame();
        frame.add(snakeGame);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        snakeGame.selfTest();
    }

    public void startGame() {
        if (gameOver) {
            System.out.println("Game already over. Start a new game.");
            return;
        }
        inGame = true;
        timer.restart();
    }

    public void updateGame() {
        if (inGame) {
            checkCollision();
            checkFood();
            moveSnake();
        }
    }

    public void renderGame() {
        repaint();
    }

    public void checkCollision() {
        checkCollision();
    }

    public void moveSnake(String direction) {
        switch (direction.toLowerCase()) {
            case "left":
                leftDirection = true;
                rightDirection = false;
                break;
            case "right":
                rightDirection = true;
                leftDirection = false;
                break;
            case "up":
                upDirection = true;
                downDirection = false;
                break;
            case "down":
                downDirection = true;
                upDirection = false;
                break;
            default:
                throw new IllegalArgumentException("Invalid direction: " + direction);
        }
    }

    public void placeFood() {
        locateFood();
    }

    public boolean selfTest() {
        // Basic self-test to ensure the game logic works
        initGameObjects();
        checkCollision(); // Should not collide at start
        moveSnake("right");
        updateGame();
        checkFood(); // Should not find food yet
        placeFood();
        updateGame();
        checkFood(); // Should find food after placing it

        return !gameOver && dots > 3 && score > 0;
    }
}