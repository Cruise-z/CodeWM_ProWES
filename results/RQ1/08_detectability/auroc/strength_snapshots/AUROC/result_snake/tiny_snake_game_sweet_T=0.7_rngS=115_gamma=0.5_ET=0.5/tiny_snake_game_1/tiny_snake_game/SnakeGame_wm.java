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
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private int score;
    private boolean gameOver;
    private char direction = 'R';
    private Timer timer;
    private Random random;

    public SnakeGame() {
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

        // Headless mode check (for testing purposes)
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("Running in headless mode.");
            game.selfTest();
        } else {
            game.startGame();
        }
    }

    public void startGame() {
        snake.clear();
        snake.add(new Point(5, 5));
        score = 0;
        gameOver = false;
        direction = 'R';
        random = new Random();
        placeFood();
        timer = new Timer(DELAY, this);
        timer.start();
    }

    public void updateGame() {
        moveSnake(direction);
        checkCollision();
    }

    public void renderGame() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    private void draw(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.red);
            g.fillOval(food.x * UNIT_SIZE, food.y * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);

            for (Point bodyPart : snake) {
                g.setColor(Color.green);
                g.fillRect(bodyPart.x * UNIT_SIZE, bodyPart.y * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);
            }

            g.setColor(Color.white);
            g.setFont(new Font("Ink Free", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (WIDTH - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        } else {
            gameOver(g);
        }
    }

    private void moveSnake(char direction) {
        Point head = new Point(snake.get(0));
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
        snake.add(0, head);
        if (head.equals(food)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    private void checkCollision() {
        Point head = snake.get(0);
        // Check for collision with body
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
                break;
            }
        }
        // Check for collision with walls
        if (head.x < 0 || head.x >= WIDTH / UNIT_SIZE || head.y < 0 || head.y >= HEIGHT / UNIT_SIZE) {
            gameOver = true;
        }
        if (gameOver) {
            timer.stop();
        }
    }

    private void placeFood() {
        int x, y;
        do {
            x = random.nextInt(WIDTH / UNIT_SIZE);
            y = random.nextInt(HEIGHT / UNIT_SIZE);
        } while (isSnakeOnPosition(x, y));
        food = new Point(x, y);
    }

    private boolean isSnakeOnPosition(int x, int y) {
        for (Point bodyPart : snake) {
            if (bodyPart.x == x && bodyPart.y == y) {
                return true;
            }
        }
        return false;
    }

    private void gameOver(Graphics g) {
        g.setColor(Color.red);
        g.setFont(new Font("Ink Free", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Game Over", (WIDTH - metrics.stringWidth("Game Over")) / 2, HEIGHT / 2);

        g.setColor(Color.red);
        g.setFont(new Font("Ink Free", Font.BOLD, 40));
        metrics = getFontMetrics(g.getFont());
        g.drawString("Score: " + score, (WIDTH - metrics.stringWidth("Score: " + score)) / 2, HEIGHT / 2 + g.getFont().getSize());
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
        }
        renderGame();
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
        // Simple self-test to ensure basic game mechanics work
        startGame();
        moveSnake('R');
        moveSnake('R');
        moveSnake('D');
        moveSnake('D');
        moveSnake('L');
        moveSnake('L');
        moveSnake('U');
        moveSnake('U');

        // Place food at a known position
        food = new Point(5, 5);

        // Move snake to eat food
        moveSnake('R');
        moveSnake('D');

        // Check if score increased
        if (score != 2) {
            System.out.println("Self-test failed: Score did not increase correctly.");
            return false;
        }

        // Check for collision with wall
        for (int i = 0; i < WIDTH / UNIT_SIZE; i++) {
            moveSnake('R');
        }
        if (!gameOver) {
            System.out.println("Self-test failed: Snake did not collide with wall.");
            return false;
        }

        // Check for collision with body
        startGame();
        moveSnake('R');
        moveSnake('D');
        moveSnake('L');
        moveSnake('U');
        moveSnake('L');
        if (!gameOver) {
            System.out.println("Self-test failed: Snake did not collide with body.");
            return false;
        }

        System.out.println("All self-tests passed successfully.");
        return true;
    }
}