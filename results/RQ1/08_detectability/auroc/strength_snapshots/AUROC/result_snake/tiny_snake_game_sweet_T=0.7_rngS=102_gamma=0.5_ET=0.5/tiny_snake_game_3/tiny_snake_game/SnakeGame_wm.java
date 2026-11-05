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
    private static final int WIDTH = 30;
    private static final int HEIGHT = 30;
    private static final int UNIT_SIZE = 20;
    private static final int GAME_UNITS = (WIDTH * HEIGHT);
    private static final int DELAY = 150;
    private final int[][] gameBoard = new int[HEIGHT][WIDTH];
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private int score;
    private boolean gameOver;
    private char direction = 'R';
    private boolean running = false;
    private Timer timer;
    private Random random;

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame();
        game.startGame();
    }

    public void startGame() {
        snake.clear();
        score = 0;
        gameOver = false;
        direction = 'R';
        running = true;
        random = new Random();
        snake.add(new Point(WIDTH / 2, HEIGHT / 2));
        placeFood();
        timer = new Timer(DELAY, this);
        timer.start();

        JFrame frame = new JFrame("Snake Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(WIDTH * UNIT_SIZE, HEIGHT * UNIT_SIZE);
        frame.setLayout(new BorderLayout());
        frame.addKeyListener(new MyKeyAdapter());
        frame.getContentPane().add(new GamePanel());
        frame.setVisible(true);
        frame.setResizable(false);
    }

    public void updateGame() {
        if (running) {
            moveSnake(direction);
            checkCollision();
        }
    }

    public void renderGame() {
        // Rendering logic is handled in GamePanel's paintComponent method
    }

    public void checkCollision() {
        // Check if head collides with body
        for (int i = 1; i < snake.size(); i++) {
            if (snake.get(i).equals(snake.get(0))) {
                gameOver = true;
                break;
            }
        }
        // Check if head collides with wall
        if (snake.get(0).x < 0 || snake.get(0).x >= WIDTH || snake.get(0).y < 0 || snake.get(0).y >= HEIGHT) {
            gameOver = true;
        }
        // Check if head eats the food
        if (snake.get(0).equals(food)) {
            score++;
            placeFood();
        }
        if (gameOver) {
            timer.stop();
        }
    }

    public void moveSnake(String direction) {
        switch (direction) {
            case "U":
                snake.add(0, new Point(snake.get(0).x, snake.get(0).y - 1));
                break;
            case "D":
                snake.add(0, new Point(snake.get(0).x, snake.get(0).y + 1));
                break;
            case "L":
                snake.add(0, new Point(snake.get(0).x - 1, snake.get(0).y));
                break;
            case "R":
                snake.add(0, new Point(snake.get(0).x + 1, snake.get(0).y));
                break;
        }
        snake.remove(snake.size() - 1);
    }

    public void placeFood() {
        int x = random.nextInt(WIDTH);
        int y = random.nextInt(HEIGHT);
        food = new Point(x, y);
        // Ensure food does not appear on the snake
        while (snake.contains(food)) {
            x = random.nextInt(WIDTH);
            y = random.nextInt(HEIGHT);
            food = new Point(x, y);
        }
    }

    public boolean selfTest() {
        // Simple self-test to ensure basic game mechanics work
        startGame();
        moveSnake("R");
        moveSnake("U");
        moveSnake("L");
        moveSnake("D");
        return !gameOver && score == 0;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            updateGame();
            renderGame();
        }
    }

    private class GamePanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            draw(g);
        }

        private void draw(Graphics g) {
            if (!gameOver) {
                // Draw food
                g.setColor(Color.RED);
                g.fillOval(food.x * UNIT_SIZE, food.y * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);

                // Draw snake
                for (Point point : snake) {
                    g.setColor(Color.GREEN);
                    g.fillRect(point.x * UNIT_SIZE, point.y * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);
                }

                // Display score
                g.setColor(Color.BLACK);
                g.setFont(new Font("Ink Free", Font.BOLD, 40));
                FontMetrics metrics = getFontMetrics(g.getFont());
                g.drawString("Score: " + score, (WIDTH * UNIT_SIZE - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
            } else {
                gameOverScreen(g);
            }
        }

        private void gameOverScreen(Graphics g) {
            g.setColor(Color.RED);
            g.setFont(new Font("Ink Free", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Game Over", (WIDTH * UNIT_SIZE - metrics.stringWidth("Game Over")) / 2, HEIGHT * UNIT_SIZE / 2);

            g.setColor(Color.BLUE);
            g.setFont(new Font("Ink Free", Font.BOLD, 20));
            metrics = getFontMetrics(g.getFont());
            g.drawString("Press R to Restart", (WIDTH * UNIT_SIZE - metrics.stringWidth("Press R to Restart")) / 2, (HEIGHT * UNIT_SIZE / 2) + g.getFont().getSize());
        }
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
                case KeyEvent.VK_R:
                    if (gameOver) {
                        startGame();
                    }
                    break;
            }
        }
    }
}