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
    private static final int WIDTH = 300;
    private static final int HEIGHT = 300;
    private static final int UNIT_SIZE = 10;
    private static final int GAME_UNITS = (WIDTH * HEIGHT) / (UNIT_SIZE * UNIT_SIZE);
    private static final int DELAY = 150;

    private final int[][] gameBoard = new int[HEIGHT / UNIT_SIZE][WIDTH / UNIT_SIZE];
    private int score;
    private boolean gameOver;
    private Timer timer;
    private final List<Point> snakeParts;
    private Point food;
    private char direction;
    private boolean running;
    private Random random;

    public SnakeGame() {
        snakeParts = new ArrayList<>();
        random = new Random();
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.black);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        initGame();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame game = new SnakeGame();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        game.startGame();
    }

    public void startGame() {
        snakeParts.clear();
        score = 0;
        gameOver = false;
        running = true;
        direction = 'R';
        spawnSnake();
        placeFood();
        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void spawnSnake() {
        snakeParts.add(new Point(WIDTH / 2 / UNIT_SIZE, HEIGHT / 2 / UNIT_SIZE));
    }

    public void updateGame() {
        if (running) {
            moveSnake();
            checkCollision();
        }
    }

    public void renderGame() {
        if (running) {
            Graphics g = this.getGraphics();
            draw(g);
            g.dispose();
        } else {
            gameOver(g);
        }
    }

    private void draw(Graphics g) {
        if (food != null) {
            g.setColor(Color.red);
            g.fillOval(food.x * UNIT_SIZE, food.y * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);
        }

        for (Point part : snakeParts) {
            g.setColor(Color.green);
            g.fillRect(part.x * UNIT_SIZE, part.y * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);
        }

        g.setColor(Color.red);
        g.setFont(new Font("Ink Free", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Score: " + score, (WIDTH - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
    }

    private void moveSnake() {
        Point head = new Point(snakeParts.get(0));
        switch (direction) {
            case 'U':
                head.y--;
                break;
            case 'D':
                head.y++;
                break;
            case 'L':
                head.x--;
                break;
            case 'R':
                head.x++;
                break;
        }
        snakeParts.add(0, head);

        if (head.equals(food)) {
            score++;
            placeFood();
        } else {
            snakeParts.remove(snakeParts.size() - 1);
        }
    }

    private void checkCollision() {
        Point head = snakeParts.get(0);
        // Check for collision with walls
        if (head.x < 0 || head.x >= WIDTH / UNIT_SIZE || head.y < 0 || head.y >= HEIGHT / UNIT_SIZE) {
            running = false;
        }
        // Check for collision with itself
        for (int i = 1; i < snakeParts.size(); i++) {
            if (head.equals(snakeParts.get(i))) {
                running = false;
                break;
            }
        }
        if (!running) {
            timer.stop();
        }
    }

    public void placeFood() {
        int x, y;
        do {
            x = random.nextInt(WIDTH / UNIT_SIZE);
            y = random.nextInt(HEIGHT / UNIT_SIZE);
        } while (isSnakeOnPosition(x, y));
        food = new Point(x, y);
    }

    private boolean isSnakeOnPosition(int x, int y) {
        for (Point part : snakeParts) {
            if (part.x == x && part.y == y) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            updateGame();
        }
        renderGame();
    }

    private void gameOver(Graphics g) {
        g.setColor(Color.red);
        g.setFont(new Font("Ink Free", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Game Over", (WIDTH - metrics.stringWidth("Game Over")) / 2, HEIGHT / 2);
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_LEFT:
                    if (direction != 'R') {
                        direction = 'L';
                    }
                    break;
                case KeyEvent.VK_RIGHT:
                    if (direction != 'L') {
                        direction = 'R';
                    }
                    break;
                case KeyEvent.VK_UP:
                    if (direction != 'D') {
                        direction = 'U';
                    }
                    break;
                case KeyEvent.VK_DOWN:
                    if (direction != 'U') {
                        direction = 'D';
                    }
                    break;
            }
        }
    }

    public boolean selfTest() {
        // Simple self-test to ensure basic functionality
        startGame();
        if (!running) {
            return false;
        }
        moveSnake();
        checkCollision();
        if (gameOver) {
            return false;
        }
        placeFood();
        if (food == null) {
            return false;
        }
        return true;
    }
}