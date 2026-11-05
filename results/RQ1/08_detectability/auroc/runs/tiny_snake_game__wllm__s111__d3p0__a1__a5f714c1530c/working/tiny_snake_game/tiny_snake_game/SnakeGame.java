import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SnakeGame implements ActionListener, KeyListener {
    private static final int WIDTH = 400;
    private static final int HEIGHT = 400;
    private static final int UNIT_SIZE = 20;
    private static final int GAME_UNITS = (WIDTH * HEIGHT) / (UNIT_SIZE * UNIT_SIZE);
    private static final int DELAY = 150;

    private final int[][] gameBoard = new int[HEIGHT / UNIT_SIZE][WIDTH / UNIT_SIZE];
    private final List<Point> snake = new ArrayList<>();
    private Point foodPosition;
    private int score;
    private boolean gameOver;
    private char direction;
    private boolean running;
    private final Timer timer;
    private final JFrame frame;
    private final JPanel panel;

    public SnakeGame() {
        score = 0;
        gameOver = false;
        direction = 'R';
        running = false;
        frame = new JFrame("Snake Game");
        panel = new JPanel();
        timer = new Timer(DELAY, this);
        initializeGame();
    }

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame();
        game.startGame();
    }

    public void startGame() {
        snake.clear();
        snake.add(new Point(WIDTH / 2, HEIGHT / 2));
        placeFood();
        running = true;
        timer.start();

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(WIDTH, HEIGHT);
        frame.setResizable(false);
        frame.setVisible(true);

        frame.add(panel);
        frame.addKeyListener(this);
    }

    public void updateGame() {
        moveSnake(String.valueOf(direction));
        checkCollision();
        if (!gameOver) {
            placeFood();
        }
    }

    public void renderGame() {
        Graphics g = panel.getGraphics();
        drawBackground(g);
        drawSnake(g);
        drawFood(g);
        drawScore(g);
        if (gameOver) {
            showGameOverMessage(g);
        }
        g.dispose();
    }

    public void checkCollision() {
        // Check for head collision with body
        for (int i = snake.size() - 2; i >= 0; i--) {
            if (snake.get(0).equals(snake.get(i))) {
                gameOver = true;
            }
        }
        // Check for head collision with wall
        if (snake.get(0).x < 0 || snake.get(0).x >= WIDTH || snake.get(0).y < 0 || snake.get(0).y >= HEIGHT) {
            gameOver = true;
        }
        // If game over, stop the timer
        if (gameOver) {
            timer.stop();
        }
    }

    public void moveSnake(String direction) {
        switch (direction) {
            case "U":
                snake.add(0, new Point(snake.get(0).x, snake.get(0).y - UNIT_SIZE));
                break;
            case "D":
                snake.add(0, new Point(snake.get(0).x, snake.get(0).y + UNIT_SIZE));
                break;
            case "L":
                snake.add(0, new Point(snake.get(0).x - UNIT_SIZE, snake.get(0).y));
                break;
            case "R":
                snake.add(0, new Point(snake.get(0).x + UNIT_SIZE, snake.get(0).y));
                break;
        }
        // Remove the tail of the snake
        snake.remove(snake.size() - 1);

        // Check for eating food
        if (snake.get(0).equals(foodPosition)) {
            score += 10;
            placeFood();
        }
    }

    public void placeFood() {
        Random random = new Random();
        do {
            foodPosition = new Point(
                    random.nextInt((int) (WIDTH / UNIT_SIZE)) * UNIT_SIZE,
                    random.nextInt((int) (HEIGHT / UNIT_SIZE)) * UNIT_SIZE
            );
        } while (snake.contains(foodPosition));
    }

    public boolean selfTest() {
        // Simple test to ensure the game can start and place food correctly
        startGame();
        return !gameOver && snake.size() == 1 && foodPosition != null;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            updateGame();
            renderGame();
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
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
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Not used but necessary to implement KeyListener
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used but necessary to implement KeyListener
    }

    private void initializeGame() {
        frame.setLayout(null);
        frame.setContentPane(panel);
        frame.getContentPane().setFocusable(true);
        frame.getContentPane().addKeyListener(this);
    }

    private void drawBackground(Graphics g) {
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, WIDTH, HEIGHT);
    }

    private void drawSnake(Graphics g) {
        for (Point point : snake) {
            g.setColor(Color.GREEN);
            g.fillRect(point.x, point.y, UNIT_SIZE, UNIT_SIZE);
        }
    }

    private void drawFood(Graphics g) {
        g.setColor(Color.RED);
        g.fillRect(foodPosition.x, foodPosition.y, UNIT_SIZE, UNIT_SIZE);
    }

    private void drawScore(Graphics g) {
        String message = "Score: " + score;
        Font font = new Font("Arial", Font.BOLD, 20);
        FontMetrics metrics = getFontMetrics(font);
        g.setColor(Color.WHITE);
        g.setFont(font);
        g.drawString(message, (WIDTH - metrics.stringWidth(message)) / 2, 20);
    }

    private void showGameOverMessage(Graphics g) {
        String message = "Game Over";
        Font font = new Font("Arial", Font.BOLD, 40);
        FontMetrics metrics = getFontMetrics(font);
        g.setColor(Color.RED);
        g.setFont(font);
        g.drawString(message, (WIDTH - metrics.stringWidth(message)) / 2, HEIGHT / 2);

        String message2 = "Score: " + score;
        Font font2 = new Font("Arial", Font.BOLD, 20);
        FontMetrics metrics2 = getFontMetrics(font2);
        g.setFont(font2);
        g.drawString(message2, (WIDTH - metrics2.stringWidth(message2)) / 2, (HEIGHT / 2) + 40);
    }
}