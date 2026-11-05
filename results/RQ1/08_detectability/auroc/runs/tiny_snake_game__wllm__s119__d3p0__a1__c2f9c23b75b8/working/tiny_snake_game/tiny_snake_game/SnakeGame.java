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
    private static final int WIDTH = 400;
    private static final int HEIGHT = 400;
    private static final int UNIT_SIZE = 20;
    private static final int GAME_UNITS = (WIDTH * HEIGHT) / (UNIT_SIZE * UNIT_SIZE);
    private static final int DELAY = 150;

    private final int[][] gameBoard = new int[HEIGHT / UNIT_SIZE][WIDTH / UNIT_SIZE];
    private int score;
    private boolean gameOver = false;

    private final List<Point> snake = new ArrayList<>();
    private Point foodPosition;
    private char direction = 'R';

    private final Timer timer;
    private final Random random;

    public SnakeGame() {
        this.random = new Random();
        this.setFocusable(true);
        this.addKeyListener(new MyKeyAdapter());
        this.setBackground(Color.BLACK);
        this.setPreferredSize(new Dimension(WIDTH, HEIGHT));
        this.setBorder(BorderFactory.createLineBorder(Color.BLUE));

        this.snake.add(new Point(UNIT_SIZE * 4, UNIT_SIZE * 4)); // Initial position of the snake
        this.foodPosition = new Point(random.nextInt(gameBoard[0].length) * UNIT_SIZE,
                                    random.nextInt(gameBoard.length) * UNIT_SIZE);

        this.timer = new Timer(DELAY, this);
        this.timer.start();

        startGame();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame game = new SnakeGame();

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(WIDTH, HEIGHT);
        frame.setLayout(null);
        frame.add(game);
        frame.setLocationRelativeTo(null); // Center the window on screen
        frame.setVisible(true);

        // Headless mode test
        System.out.println("Self-test result: " + game.selfTest());
    }

    public void startGame() {
        score = 0;
        gameOver = false;
        snake.clear();
        snake.add(new Point(UNIT_SIZE * 4, UNIT_SIZE * 4)); // Reset initial snake position
        direction = 'R';
        timer.start();
        placeFood();
    }

    public void updateGame() {
        moveSnake(String.valueOf(direction));
        checkCollision();
    }

    public void renderGame(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.RED);
            g.fillRect(foodPosition.x, foodPosition.y, UNIT_SIZE, UNIT_SIZE);

            for (Point bodyPart : snake) {
                if (bodyPart.equals(snake.get(0))) {
                    g.setColor(Color.GREEN);
                } else {
                    g.setColor(new Color(45, 180, 0));
                }
                g.fillRect(bodyPart.x, bodyPart.y, UNIT_SIZE, UNIT_SIZE);
            }

            g.setColor(Color.ORANGE);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString(String.format("Score: %d", score),
                         (WIDTH - metrics.stringWidth(String.format("Score: %d", score))) / 2,
                         g.getFont().getSize());
        } else {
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
        if (snake.get(0).x < 0 || snake.get(0).x >= WIDTH ||
            snake.get(0).y < 0 || snake.get(0).y >= HEIGHT) {
            gameOver = true;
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
            default:
                throw new IllegalArgumentException("Invalid direction");
        }

        // Check if snake ate food
        if (snake.get(0).equals(foodPosition)) {
            score += 10;
            placeFood();
        } else {
            snake.remove(snake.size() - 1); // Move tail
        }
    }

    public void placeFood() {
        do {
            foodPosition.x = random.nextInt(gameBoard[0].length) * UNIT_SIZE;
            foodPosition.y = random.nextInt(gameBoard.length) * UNIT_SIZE;
        } while (snake.contains(foodPosition));
    }

    public boolean selfTest() {
        // Simple test to ensure basic game mechanics work
        startGame();

        // Place food in a predictable location
        foodPosition.x = snake.get(0).x;
        foodPosition.y = snake.get(0).y - UNIT_SIZE;

        // Move snake to eat the food
        moveSnake("U");

        // Check if score increased
        return score == 10;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
        }
        repaint();
    }

    public void gameOver(Graphics g) {
        timer.stop();
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Game Over",
                     (WIDTH - metrics.stringWidth("Game Over")) / 2,
                     HEIGHT / 2);

        g.setFont(new Font("Arial", Font.BOLD, 20));
        metrics = getFontMetrics(g.getFont());
        g.drawString(String.format("Score: %d", score),
                     (WIDTH - metrics.stringWidth(String.format("Score: %d", score))) / 2,
                     HEIGHT / 2 + g.getFont().getSize());
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_UP:
                    if (direction != 'D') direction = 'U';
                    break;
                case KeyEvent.VK_DOWN:
                    if (direction != 'U') direction = 'D';
                    break;
                case KeyEvent.VK_LEFT:
                    if (direction != 'R') direction = 'L';
                    break;
                case KeyEvent.VK_RIGHT:
                    if (direction != 'L') direction = 'R';
                    break;
            }
        }
    }
}