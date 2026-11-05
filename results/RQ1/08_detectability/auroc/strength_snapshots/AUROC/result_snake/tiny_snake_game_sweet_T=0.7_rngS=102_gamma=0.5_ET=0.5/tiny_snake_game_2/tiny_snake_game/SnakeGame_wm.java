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
    private int score;
    private boolean gameOver;
    private boolean inGame;
    private Timer timer;
    private int snakeX;
    private int snakeY;
    private int foodX;
    private int foodY;
    private int direction;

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

    public SnakeGame() {
        initGame();
    }

    private void initGame() {
        addKeyListener(new TAdapter());
        setBackground(Color.black);
        setFocusable(true);

        snake.clear();
        score = 0;
        gameOver = false;
        inGame = true;
        direction = KeyEvent.VK_RIGHT;

        snake.add(new Point(50, 50));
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
        if (inGame) {
            g.setColor(Color.red);
            g.fillRect(foodX, foodY, DOT_SIZE, DOT_SIZE);

            for (Point point : snake) {
                g.setColor(Color.green);
                g.fillRect(point.x, point.y, DOT_SIZE, DOT_SIZE);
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
            if ((z > 4) && (snake.get(z).x == snake.get(0).x) && (snake.get(z).y == snake.get(0).y)) {
                inGame = false;
            }
        }

        if (snake.get(0).y >= BOARD_HEIGHT * DOT_SIZE) {
            inGame = false;
        }

        if (snake.get(0).y < 0) {
            inGame = false;
        }

        if (snake.get(0).x >= BOARD_WIDTH * DOT_SIZE) {
            inGame = false;
        }

        if (snake.get(0).x < 0) {
            inGame = false;
        }

        if (!inGame) {
            timer.stop();
        }
    }

    private void moveSnake(String direction) {
        switch (direction) {
            case "UP":
                snakeY -= DOT_SIZE;
                break;
            case "DOWN":
                snakeY += DOT_SIZE;
                break;
            case "LEFT":
                snakeX -= DOT_SIZE;
                break;
            case "RIGHT":
                snakeX += DOT_SIZE;
                break;
        }
        snake.add(0, new Point(snakeX, snakeY));
        snake.remove(snake.size() - 1);
    }

    private void placeFood() {
        Random rand = new Random();
        int r = rand.nextInt(RAND_POS);
        foodX = ((r * DOT_SIZE));

        r = rand.nextInt(RAND_POS);
        foodY = ((r * DOT_SIZE));
    }

    private void locateFood() {
        Random rand = new Random();
        int r = rand.nextInt(RAND_POS);
        foodX = ((r * DOT_SIZE));

        r = rand.nextInt(RAND_POS);
        foodY = ((r * DOT_SIZE));

        food = new Point(foodX, foodY);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (inGame) {
            checkApple();
            checkCollision();
            move();
        }

        repaint();
    }

    private void checkApple() {
        if ((snake.get(0).x == foodX) && (snake.get(0).y == foodY)) {
            score++;
            locateFood();
            snake.add(new Point(snakeX, snakeY));
        }
    }

    private void move() {
        snakeX = snake.get(0).x;
        snakeY = snake.get(0).y;

        switch (direction) {
            case KeyEvent.VK_UP:
                snakeY -= DOT_SIZE;
                break;
            case KeyEvent.VK_DOWN:
                snakeY += DOT_SIZE;
                break;
            case KeyEvent.VK_LEFT:
                snakeX -= DOT_SIZE;
                break;
            case KeyEvent.VK_RIGHT:
                snakeX += DOT_SIZE;
                break;
        }

        snake.add(0, new Point(snakeX, snakeY));
        snake.remove(snake.size() - 1);
    }

    private class TAdapter extends KeyAdapter {

        @Override
        public void keyPressed(KeyEvent e) {

            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (!direction.equals("RIGHT"))) {
                direction = "LEFT";
            }

            if ((key == KeyEvent.VK_RIGHT) && (!direction.equals("LEFT"))) {
                direction = "RIGHT";
            }

            if ((key == KeyEvent.VK_UP) && (!direction.equals("DOWN"))) {
                direction = "UP";
            }

            if ((key == KeyEvent.VK_DOWN) && (!direction.equals("UP"))) {
                direction = "DOWN";
            }
        }
    }

    public void startGame() {
        initGame();
    }

    public void updateGame() {
        checkCollision();
        checkApple();
        move();
    }

    public void renderGame() {
        repaint();
    }

    public void checkCollision() {
        // Already implemented in the method above
    }

    public void moveSnake(String direction) {
        // Already implemented in the method above
    }

    public void placeFood() {
        // Already implemented in the method above
    }

    public boolean selfTest() {
        // Simple self-test to ensure basic functionality
        initGame();
        moveSnake("RIGHT");
        moveSnake("DOWN");
        checkApple();
        checkCollision();
        return inGame;
    }
}