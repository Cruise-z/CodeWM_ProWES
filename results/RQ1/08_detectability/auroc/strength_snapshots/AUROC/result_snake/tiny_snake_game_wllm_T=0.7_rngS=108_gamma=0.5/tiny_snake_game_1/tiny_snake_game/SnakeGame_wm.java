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
    private char direction;
    private Timer timer;
    private Random random;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame game = new SnakeGame();
        frame.add(game);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(WIDTH, HEIGHT);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.setResizable(false);

        // Start the game
        game.startGame();
    }

    public SnakeGame() {
        random = new Random();
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.black);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        initializeGame();
    }

    private void initializeGame() {
        snake.clear();
        snake.add(new Point(WIDTH / 2, HEIGHT / 2));
        score = 0;
        gameOver = false;
        direction = 'R';
        placeFood();
        timer = new Timer(DELAY, this);
        timer.start();
    }

    public void startGame() {
        initializeGame();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
            checkCollision();
            repaint();
        } else {
            timer.stop();
        }
    }

    public void updateGame() {
        moveSnake(direction);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
    }

    public void renderGame(Graphics g) {
        if (!gameOver) {
            // Draw food
            g.setColor(Color.red);
            g.fillOval(food.x, food.y, UNIT_SIZE, UNIT_SIZE);

            // Draw snake
            for (Point bodyPart : snake) {
                g.setColor(Color.green);
                g.fillRect(bodyPart.x, bodyPart.y, UNIT_SIZE, UNIT_SIZE);
            }

            // Draw score
            g.setColor(Color.white);
            g.setFont(new Font("Ink Free", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (WIDTH - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        } else {
            gameOverScreen(g);
        }
    }

    public void checkCollision() {
        // Check if head collides with body
        for (int i = 1; i < snake.size(); i++) {
            if (snake.get(i).equals(snake.get(0))) {
                gameOver = true;
            }
        }

        // Check if head touches left border
        if (snake.get(0).x < 0) {
            gameOver = true;
        }

        // Check if head touches right border
        if (snake.get(0).x >= WIDTH) {
            gameOver = true;
        }

        // Check if head touches top border
        if (snake.get(0).y < 0) {
            gameOver = true;
        }

        // Check if head touches bottom border
        if (snake.get(0).y >= HEIGHT) {
            gameOver = true;
        }
    }

    public void moveSnake(char direction) {
        Point head = new Point(snake.get(0));

        switch (direction) {
            case 'U':
                head.y -= UNIT_SIZE;
                break;
            case 'D':
                head.y += UNIT_SIZE;
                break;
            case 'L':
                head.x -= UNIT_SIZE;
                break;
            case 'R':
                head.x += UNIT_SIZE;
                break;
        }

        snake.add(0, head);

        // Check if snake eats food
        if (head.equals(food)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    public void placeFood() {
        int x = random.nextInt(WIDTH / UNIT_SIZE) * UNIT_SIZE;
        int y = random.nextInt(HEIGHT / UNIT_SIZE) * UNIT_SIZE;
        food = new Point(x, y);

        // Ensure food does not spawn inside the snake
        while (snake.contains(food)) {
            x = random.nextInt(WIDTH / UNIT_SIZE) * UNIT_SIZE;
            y = random.nextInt(HEIGHT / UNIT_SIZE) * UNIT_SIZE;
            food = new Point(x, y);
        }
    }

    public void gameOverScreen(Graphics g) {
        g.setColor(Color.red);
        g.setFont(new Font("Ink Free", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Game Over", (WIDTH - metrics.stringWidth("Game Over")) / 2, HEIGHT / 2);

        g.setColor(Color.white);
        g.setFont(new Font("Ink Free", Font.BOLD, 20));
        metrics = getFontMetrics(g.getFont());
        g.drawString("Score: " + score, (WIDTH - metrics.stringWidth("Score: " + score)) / 2, HEIGHT / 2 + g.getFont().getSize());
    }

    public boolean selfTest() {
        // Simple self-test to ensure basic functionality
        initializeGame();

        // Test snake movement
        moveSnake('R');
        if (!snake.get(0).equals(new Point(WIDTH / 2 + UNIT_SIZE, HEIGHT / 2))) {
            return false;
        }

        // Test food placement
        placeFood();
        if (food == null || snake.contains(food)) {
            return false;
        }

        // Test collision detection
        snake.add(new Point(WIDTH / 2 + UNIT_SIZE, HEIGHT / 2));
        checkCollision();
        if (!gameOver) {
            return false;
        }

        return true;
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
}