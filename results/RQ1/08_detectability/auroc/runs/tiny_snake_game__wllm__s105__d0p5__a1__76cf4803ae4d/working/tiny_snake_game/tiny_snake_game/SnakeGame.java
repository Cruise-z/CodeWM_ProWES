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

    private static final int BOARD_WIDTH = 30;
    private static final int BOARD_HEIGHT = 30;
    private static final int DELAY = 100;
    private static final int FOOD_QUANTITY = 1;

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private final List<Point> snake = new ArrayList<>();
    private final List<Point> foodList = new ArrayList<>();
    private final Random random = new Random();
    private int score;
    private boolean gameOver;
    private char currentDirection;
    private Timer timer;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SnakeGame game = new SnakeGame();
            game.startGame();
        });
    }

    public void startGame() {
        snake.clear();
        foodList.clear();
        score = 0;
        gameOver = false;
        currentDirection = 'R';

        // Initialize snake
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));

        // Place initial food
        placeFood();

        // Create timer
        timer = new Timer(DELAY, this);
        timer.start();

        // Create window
        JFrame frame = new JFrame("Snake Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(BOARD_WIDTH * 20, BOARD_HEIGHT * 20);
        frame.setLayout(new BorderLayout());
        frame.addKeyListener(new TAdapter());
        frame.add(new BoardPanel(), BorderLayout.CENTER);
        frame.setResizable(false);
        frame.setVisible(true);

        // Headless mode setup (if needed)
        if (args.length > 0 && args[0].equals("--headless")) {
            frame.setVisible(false);
            while (!gameOver) {
                updateGame();
                try {
                    Thread.sleep(DELAY);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void updateGame() {
        if (gameOver) {
            timer.stop();
            return;
        }

        // Move snake
        Point head = new Point(snake.get(0));
        switch (currentDirection) {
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

        // Check collision
        checkCollision(head);

        // Add new head position
        snake.add(0, head);

        // Check for food consumption
        for (Point food : foodList) {
            if (head.equals(food)) {
                score++;
                foodList.remove(food);
                placeFood();
                break;
            }
        }

        // Remove tail if no food was consumed
        if (snake.size() > score + 1) {
            snake.remove(snake.size() - 1);
        }
    }

    public void renderGame() {
        // Rendering handled by BoardPanel
    }

    public void checkCollision(Point head) {
        // Check boundary collision
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
        }

        // Check self-collision
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
            }
        }
    }

    public void moveSnake(String direction) {
        switch (direction) {
            case "UP":
                if (currentDirection != 'D') currentDirection = 'U';
                break;
            case "DOWN":
                if (currentDirection != 'U') currentDirection = 'D';
                break;
            case "LEFT":
                if (currentDirection != 'R') currentDirection = 'L';
                break;
            case "RIGHT":
                if (currentDirection != 'L') currentDirection = 'R';
                break;
        }
    }

    public void placeFood() {
        while (foodList.size() < FOOD_QUANTITY) {
            Point food = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
            if (!snake.contains(food)) {
                foodList.add(food);
            }
        }
    }

    public boolean selfTest() {
        // Simple self-test: check initial state
        if (snake.isEmpty() || foodList.isEmpty() || score != 0 || gameOver) {
            return false;
        }

        // Test movement and collision detection
        moveSnake("RIGHT");
        updateGame();
        checkCollision(snake.get(0));

        return !gameOver;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (currentDirection != 'R')) {
                currentDirection = 'L';
            }

            if ((key == KeyEvent.VK_RIGHT) && (currentDirection != 'L')) {
                currentDirection = 'R';
            }

            if ((key == KeyEvent.VK_UP) && (currentDirection != 'D')) {
                currentDirection = 'U';
            }

            if ((key == KeyEvent.VK_DOWN) && (currentDirection != 'U')) {
                currentDirection = 'D';
            }
        }
    }

    private class BoardPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            draw(g);
        }

        private void draw(Graphics g) {
            if (gameOver) {
                drawGameOver(g);
            } else {
                drawFood(g);
                drawSnake(g);
                Toolkit.getDefaultToolkit().sync();
            }
        }

        private void drawFood(Graphics g) {
            g.setColor(Color.RED);
            for (Point food : foodList) {
                g.fillRect(food.x * 20, food.y * 20, 20, 20);
            }
        }

        private void drawSnake(Graphics g) {
            g.setColor(Color.GREEN);
            for (Point segment : snake) {
                g.fillRect(segment.x * 20, segment.y * 20, 20, 20);
            }
        }

        private void drawGameOver(Graphics g) {
            String msg = "Game Over";
            Font small = new Font("Helvetica", Font.BOLD, 14);
            FontMetrics metr = getFontMetrics(small);

            g.setColor(Color.WHITE);
            g.setFont(small);
            g.drawString(msg, (BOARD_WIDTH * 20 - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * 20 / 2);
        }
    }
}