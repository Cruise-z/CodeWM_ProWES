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
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private char direction = 'R';
    private Timer timer;
    private Random random;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame game = new SnakeGame();
        frame.add(game);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Headless mode test
        game.selfTest();
    }

    public SnakeGame() {
        random = new Random();
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        startGame();
    }

    public void startGame() {
        snake.clear();
        score = 0;
        gameOver = false;
        snake.add(new Point(WIDTH / 2, HEIGHT / 2));
        placeFood();
        timer = new Timer(DELAY, this);
        timer.start();
    }

    public void updateGame() {
        if (!gameOver) {
            moveSnake(String.valueOf(direction));
            checkCollision();
        }
    }

    public void renderGame() {
        if (!gameOver) {
            Graphics g = getGraphics();
            draw(g);
            g.dispose();
        } else {
            gameOverScreen();
        }
    }

    private void draw(Graphics g) {
        if (food != null) {
            g.setColor(Color.RED);
            g.fillOval(food.x, food.y, UNIT_SIZE, UNIT_SIZE);
        }

        for (Point point : snake) {
            g.setColor(Color.GREEN);
            g.fillRect(point.x, point.y, UNIT_SIZE, UNIT_SIZE);
        }

        g.setColor(Color.WHITE);
        g.setFont(new Font("Ink Free", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Score: " + score, (WIDTH - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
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

        if (gameOver) {
            timer.stop();
        }
    }

    public void moveSnake(String direction) {
        Point head = new Point(snake.get(0));

        switch (direction) {
            case "U":
                head.y -= UNIT_SIZE;
                break;
            case "D":
                head.y += UNIT_SIZE;
                break;
            case "L":
                head.x -= UNIT_SIZE;
                break;
            case "R":
                head.x += UNIT_SIZE;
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

    public void placeFood() {
        int x, y;
        do {
            x = random.nextInt((int) (WIDTH / UNIT_SIZE)) * UNIT_SIZE;
            y = random.nextInt((int) (HEIGHT / UNIT_SIZE)) * UNIT_SIZE;
            food = new Point(x, y);
        } while (snake.contains(food));
    }

    public void selfTest() {
        // Simple self-test: Start game, move snake, check collision
        startGame();
        moveSnake("R");
        moveSnake("R");
        moveSnake("D");
        moveSnake("D");
        moveSnake("L");
        moveSnake("L");
        moveSnake("U");
        moveSnake("U");
        checkCollision();

        // Check if score is incremented correctly when eating food
        placeFood();
        moveSnake("R");
        if (score != 1) {
            System.out.println("Self-test failed: Score increment error.");
            return;
        }

        // Check if game over is triggered correctly
        snake.add(new Point(snake.get(0)));
        checkCollision();
        if (!gameOver) {
            System.out.println("Self-test failed: Game over trigger error.");
            return;
        }

        System.out.println("Self-test passed.");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
        }
        renderGame();
    }

    private void gameOverScreen() {
        Graphics g = getGraphics();
        g.setColor(Color.RED);
        g.setFont(new Font("Ink Free", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Game Over", (WIDTH - metrics.stringWidth("Game Over")) / 2, HEIGHT / 2);
        g.drawString("Score: " + score, (WIDTH - metrics.stringWidth("Score: " + score)) / 2, HEIGHT / 2 + g.getFont().getSize());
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