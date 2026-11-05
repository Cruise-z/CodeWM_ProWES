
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
    private static final int WIDTH = 400;
    private static final int HEIGHT = 400;
    private static final int UNIT_SIZE = 20;
    private static final int GAME_UNITS = (WIDTH * HEIGHT) / (UNIT_SIZE * UNIT_SIZE);
    private static final int DELAY = 150;

    private final int[][] gameBoard = new int[HEIGHT / UNIT_SIZE][WIDTH / UNIT_SIZE];
    private final List<Point> snake;
    private int appleX;
    private int appleY;
    private int score;
    private boolean gameOver;
    private Direction direction;
    private Random random;
    private Timer timer;
    private final JFrame frame = new JFrame();

    public SnakeGame() {
        snake = new ArrayList<>();
        random = new Random();
        initializeGame();
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            SnakeGame game = new SnakeGame();
            game.frame.setVisible(true);
        });
    }

    public void startGame() {
        snake.clear();
        score = 0;
        gameOver = false;
        direction = Direction.RIGHT;
        snake.add(new Point(0, 0));
        placeFood();
        timer.start();
    }

    public void updateGame() {
        moveSnake();
        checkCollision();
    }

    public void renderGame() {
        Graphics g = frame.getContentPane().getGraphics();
        drawBackground(g);
        drawApple(g);
        drawSnake(g);
        drawScore(g);

        if (gameOver) {
            gameOver(g);
        }
    }

    public void checkCollision() {
        // Check head collision with body
        for (int i = 1; i < snake.size(); i++) {
            if (snake.get(0).equals(snake.get(i))) {
                gameOver = true;
            }
        }
        // Check head collision with wall
        if (snake.get(0).x < 0 || snake.get(0).x >= frame.getWidth() || snake.get(0).y < 0 || snake.get(0).y >= frame.getHeight()) {
            gameOver = true;
        }
    }

    public void moveSnake() {
        for (int i = snake.size() - 1; i > 0; i--) {
            snake.set(i, new Point(snake.get(i - 1)));
        }
        switch (direction) {
            case RIGHT:
                snake.set(0, new Point(snake.get(0).x + UNIT_SIZE, snake.get(0).y));
                break;
            case LEFT:
                snake.set(0, new Point(snake.get(0).x - UNIT_SIZE, snake.get(0).y));
                break;
            case UP:
                snake.set(0, new Point(snake.get(0).x, snake.get(0).y - UNIT_SIZE));
                break;
            case DOWN:
                snake.set(0, new Point(snake.get(0).x, snake.get(0).y + UNIT_SIZE));
                break;
        }
        checkAppleEat();
    }

    public void placeFood() {
        appleX = (random.nextInt((frame.getWidth() / UNIT_SIZE)) * UNIT_SIZE);
        appleY = (random.nextInt((frame.getHeight() / UNIT_SIZE)) * UNIT_SIZE);
        for (Point s : snake) {
            if (s.x == appleX && s.y == appleY) {
                placeFood();
                return;
            }
        }
    }

    public boolean selfTest() {
        // Simple test to check the game mechanics: Place an apple and move the snake to eat it
        startGame();
        snake.set(0, new Point(appleX - UNIT_SIZE, appleY));
        moveSnake();
        return snake.size() == 2; // After moving, snake should grow
    }

    private enum Direction {
        RIGHT,
        LEFT,
        UP,
        DOWN
    }

    private void initializeGame() {
        frame.setBounds(250, 250, WIDTH, HEIGHT);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.addKeyListener(new MyKeyAdapter());
        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void drawBackground(Graphics g) {
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, WIDTH, HEIGHT);
    }

    private void drawApple(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(appleX, appleY, UNIT_SIZE, UNIT_SIZE);
    }

    private void drawSnake(Graphics g) {
        for (Point s : snake) {
            g.setColor(Color.BLUE);
            g.fillRect(s.x, s.y, UNIT_SIZE, UNIT_SIZE);
        }
    }

    private void drawScore(Graphics g) {
        String msg = "Score: " + score;
        Font small = new Font("Helvetica", Font.BOLD, 24);
        FontMetrics metr = getFontMetrics(small);
        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (WIDTH - metr.stringWidth(msg)) / 2, frame.getHeight() - 25);
    }

    private void gameOver(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 40);
        FontMetrics metr = getFontMetrics(small);
        g.setColor(Color.RED);
        g.setFont(small);
        g.drawString(msg, (WIDTH - metr.stringWidth(msg)) / 2, frame.getHeight() / 2);

        String restartMsg = "Press R to Restart";
        Font restartFont = new Font("Helvetica", Font.BOLD, 24);
        FontMetrics restartMetr = getFontMetrics(restartFont);
        g.setFont(restartFont);
        g.drawString(restartMsg, (WIDTH - restartMetr.stringWidth(restartMsg)) / 2, frame.getHeight() / 2 + 40);
        timer.stop();
    }

    private void checkAppleEat() {
        if (snake.get(0).x == appleX && snake.get(0).y == appleY) {
            snake.add(new Point());
            score += 10;
            placeFood();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
        } else if (e.getSource() == timer) {
            frame.repaint();
        }
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_LEFT:
                    if (direction != Direction.RIGHT) {
                        direction = Direction.LEFT;
                    }
                    break;
                case KeyEvent.VK_RIGHT:
                    if (direction != Direction.LEFT) {
                        direction = Direction.RIGHT;
                    }
                    break;
                case KeyEvent.VK_UP:
                    if (direction != Direction.DOWN) {
                        direction = Direction.UP;
                    }
                    break;
                case KeyEvent.VK_DOWN:
                    if (direction != Direction.UP) {
                        direction = Direction.DOWN;
                    }
                    break;
                case KeyEvent.VK_R:
                    if (gameOver) {
                        startGame();
                    }
                    break;
            }
        }
    }
}