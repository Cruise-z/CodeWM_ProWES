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
    private final int[][] gameBoard = new int[WIDTH / UNIT_SIZE][HEIGHT / UNIT_SIZE];
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private int score;
    private boolean gameOver;
    private char direction = 'R';
    private Timer timer;
    private Random random;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame game = new SnakeGame();
        frame.add(game);
        frame.setBackground(Color.black);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Headless mode check
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("Running in headless mode.");
            game.selfTest();
        } else {
            game.startGame();
        }
    }

    public SnakeGame() {
        random = new Random();
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.black);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        startGame();
    }

    public void startGame() {
        snake.clear();
        snake.add(new Point(WIDTH / 2 / UNIT_SIZE, HEIGHT / 2 / UNIT_SIZE));
        placeFood();
        score = 0;
        gameOver = false;
        timer = new Timer(DELAY, this);
        timer.start();
    }

    public void updateGame() {
        if (!gameOver) {
            moveSnake(direction);
            checkCollision();
        }
    }

    public void renderGame() {
        Graphics g = this.getGraphics();
        draw(g);
        g.dispose();
    }

    private void draw(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.red);
            g.fillRect(food.x * UNIT_SIZE, food.y * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);

            for (Point bodyPart : snake) {
                g.setColor(Color.green);
                g.fillRect(bodyPart.x * UNIT_SIZE, bodyPart.y * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);
            }

            g.setColor(Color.white);
            g.setFont(new Font("Ink Free", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (WIDTH - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        } else {
            gameOverScreen(g);
        }
    }

    private void gameOverScreen(Graphics g) {
        g.setColor(Color.red);
        g.setFont(new Font("Ink Free", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Game Over", (WIDTH - metrics.stringWidth("Game Over")) / 2, HEIGHT / 2);

        g.setColor(Color.white);
        g.setFont(new Font("Ink Free", Font.BOLD, 20));
        metrics = getFontMetrics(g.getFont());
        g.drawString("Score: " + score, (WIDTH - metrics.stringWidth("Score: " + score)) / 2, HEIGHT / 2 + g.getFont().getSize());
    }

    public void checkCollision() {
        // Check if head collides with body
        for (int i = 1; i < snake.size(); i++) {
            if ((snake.get(i).x == snake.get(0).x) && (snake.get(i).y == snake.get(0).y)) {
                gameOver = true;
            }
        }

        // Check if head touches left border
        if (snake.get(0).x < 0) {
            gameOver = true;
        }

        // Check if head touches right border
        if (snake.get(0).x >= (WIDTH / UNIT_SIZE)) {
            gameOver = true;
        }

        // Check if head touches top border
        if (snake.get(0).y < 0) {
            gameOver = true;
        }

        // Check if head touches bottom border
        if (snake.get(0).y >= (HEIGHT / UNIT_SIZE)) {
            gameOver = true;
        }

        if (gameOver) {
            timer.stop();
        }
    }

    public void moveSnake(char direction) {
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

    public void placeFood() {
        int x = random.nextInt(WIDTH / UNIT_SIZE);
        int y = random.nextInt(HEIGHT / UNIT_SIZE);
        food = new Point(x, y);

        // Ensure food does not spawn inside the snake
        while (snake.contains(food)) {
            x = random.nextInt(WIDTH / UNIT_SIZE);
            y = random.nextInt(HEIGHT / UNIT_SIZE);
            food = new Point(x, y);
        }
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
        // Basic self-test: Start game, place food, move snake, check collision
        startGame();
        placeFood();
        moveSnake('R');
        moveSnake('R');
        moveSnake('D');
        moveSnake('D');

        // Check if snake moved correctly
        if (snake.get(0).x != 2 || snake.get(0).y != 2) {
            return false;
        }

        // Check if food is placed correctly
        if (food == null || food.x < 0 || food.x >= WIDTH / UNIT_SIZE || food.y < 0 || food.y >= HEIGHT / UNIT_SIZE) {
            return false;
        }

        // Simulate a game over scenario
        snake.add(new Point(snake.get(0).x, snake.get(0).y));
        checkCollision();

        return gameOver;
    }
}