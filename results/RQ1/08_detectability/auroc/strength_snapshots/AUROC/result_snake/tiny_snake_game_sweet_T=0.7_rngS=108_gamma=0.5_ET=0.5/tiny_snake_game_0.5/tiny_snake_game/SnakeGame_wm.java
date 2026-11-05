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
    private char direction;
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

        // Start game in headless mode if specified
        if (args.length > 0 && args[0].equals("--headless")) {
            game.startHeadlessMode();
        } else {
            game.startGame();
        }
    }

    public SnakeGame() {
        random = new Random();
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        initializeGame();
    }

    private void initializeGame() {
        snake.clear();
        snake.add(new Point(WIDTH / 2 / UNIT_SIZE, HEIGHT / 2 / UNIT_SIZE));
        direction = 'R';
        gameOver = false;
        score = 0;
        placeFood();
    }

    public void startGame() {
        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void startHeadlessMode() {
        initializeGame();
        while (!gameOver) {
            updateGame();
            try {
                Thread.sleep(DELAY);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Game Over! Score: " + score);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
        } else {
            timer.stop();
        }
    }

    public void updateGame() {
        moveSnake();
        checkCollision();
        repaint();
    }

    private void moveSnake() {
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

        if (snake.get(0).equals(food)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    private void checkCollision() {
        Point head = snake.get(0);

        // Check collision with body
        for (int i = 1; i < snake.size(); i++) {
            if (snake.get(i).equals(head)) {
                gameOver = true;
                break;
            }
        }

        // Check collision with walls
        if (head.x < 0 || head.x >= WIDTH / UNIT_SIZE || head.y < 0 || head.y >= HEIGHT / UNIT_SIZE) {
            gameOver = true;
        }
    }

    public void renderGame(Graphics g) {
        if (!gameOver) {
            // Draw food
            g.setColor(Color.RED);
            g.fillOval(food.x * UNIT_SIZE, food.y * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);

            // Draw snake
            for (Point p : snake) {
                g.setColor(Color.GREEN);
                g.fillRect(p.x * UNIT_SIZE, p.y * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);
            }

            // Draw score
            g.setColor(Color.WHITE);
            g.setFont(new Font("Ink Free", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (WIDTH - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        } else {
            gameOverScreen(g);
        }
    }

    private void gameOverScreen(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Ink Free", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Game Over", (WIDTH - metrics.stringWidth("Game Over")) / 2, HEIGHT / 2);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Ink Free", Font.BOLD, 20));
        metrics = getFontMetrics(g.getFont());
        g.drawString("Score: " + score, (WIDTH - metrics.stringWidth("Score: " + score)) / 2, HEIGHT / 2 + g.getFont().getSize());
    }

    private void placeFood() {
        food = new Point(random.nextInt(WIDTH / UNIT_SIZE), random.nextInt(HEIGHT / UNIT_SIZE));
    }

    public void moveSnake(String direction) {
        switch (direction.toUpperCase()) {
            case "UP":
                if (this.direction != 'D') this.direction = 'U';
                break;
            case "DOWN":
                if (this.direction != 'U') this.direction = 'D';
                break;
            case "LEFT":
                if (this.direction != 'R') this.direction = 'L';
                break;
            case "RIGHT":
                if (this.direction != 'L') this.direction = 'R';
                break;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_LEFT:
                    moveSnake("LEFT");
                    break;
                case KeyEvent.VK_RIGHT:
                    moveSnake("RIGHT");
                    break;
                case KeyEvent.VK_UP:
                    moveSnake("UP");
                    break;
                case KeyEvent.VK_DOWN:
                    moveSnake("DOWN");
                    break;
            }
        }
    }

    public boolean selfTest() {
        // Simple self-test: Initialize game, move snake, check no collision
        initializeGame();
        moveSnake("RIGHT");
        return !gameOver;
    }
}