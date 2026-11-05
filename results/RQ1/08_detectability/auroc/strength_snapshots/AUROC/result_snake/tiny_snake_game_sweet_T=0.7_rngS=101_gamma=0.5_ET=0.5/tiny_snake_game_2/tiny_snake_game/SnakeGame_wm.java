import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SnakeGame {
    private static final int BOARD_WIDTH = 30;
    private static final int BOARD_HEIGHT = 30;
    private static final int INITIAL_SNAKE_LENGTH = 3;
    private static final int DELAY = 150;

    private int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private int score = 0;
    private boolean gameOver = false;
    private List<Point> snake = new ArrayList<>();
    private Point food;
    private Direction direction = Direction.RIGHT;
    private Timer timer;
    private Random random = new Random();
    private boolean headlessMode = false;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SnakeGame game = new SnakeGame();
            game.mainMenu(args);
        });
    }

    private void mainMenu(String[] args) {
        if (args.length > 0 && args[0].equals("--headless")) {
            headlessMode = true;
            startGame();
        } else {
            JFrame frame = new JFrame("Snake Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(BOARD_WIDTH * 20, BOARD_HEIGHT * 20);
            frame.addKeyListener(new TAdapter());
            frame.getContentPane().add(this);
            frame.setVisible(true);
            startGame();
        }
    }

    public void startGame() {
        snake.clear();
        score = 0;
        gameOver = false;
        direction = Direction.RIGHT;
        for (int i = 0; i < INITIAL_SNAKE_LENGTH; i++) {
            snake.add(new Point(i, 0));
        }
        placeFood();
        if (!headlessMode) {
            timer = new Timer(DELAY, new GameCycle());
            timer.start();
        } else {
            while (!gameOver) {
                updateGame();
                checkCollision();
            }
        }
    }

    public void updateGame() {
        Point head = new Point(snake.get(0));
        switch (direction) {
            case UP:
                head.y--;
                break;
            case DOWN:
                head.y++;
                break;
            case LEFT:
                head.x--;
                break;
            case RIGHT:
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

    public void renderGame() {
        if (headlessMode) return;

        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (!gameOver) {
            g.setColor(Color.RED);
            g.fillRect(food.x * 20, food.y * 20, 20, 20);

            for (Point segment : snake) {
                g.setColor(Color.GREEN);
                g.fillRect(segment.x * 20, segment.y * 20, 20, 20);
            }

            g.setColor(Color.BLACK);
            g.drawString("Score: " + score, 10, 20);
        } else {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Game Over", (BOARD_WIDTH * 20 - metrics.stringWidth("Game Over")) / 2, BOARD_HEIGHT * 20 / 2);
        }
    }

    public void checkCollision() {
        Point head = snake.get(0);

        // Check for collision with walls
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
        }

        // Check for collision with itself
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
            }
        }

        if (gameOver && timer != null) {
            timer.stop();
        }
    }

    public void moveSnake(String directionString) {
        switch (directionString.toLowerCase()) {
            case "up":
                if (direction != Direction.DOWN) direction = Direction.UP;
                break;
            case "down":
                if (direction != Direction.UP) direction = Direction.DOWN;
                break;
            case "left":
                if (direction != Direction.RIGHT) direction = Direction.LEFT;
                break;
            case "right":
                if (direction != Direction.LEFT) direction = Direction.RIGHT;
                break;
        }
    }

    public void placeFood() {
        do {
            food = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        } while (snake.contains(food));
    }

    public boolean selfTest() {
        // Simple test to ensure the game can start and handle basic movements
        startGame();
        moveSnake("RIGHT");
        updateGame();
        moveSnake("DOWN");
        updateGame();
        moveSnake("LEFT");
        updateGame();
        moveSnake("UP");
        updateGame();

        // Check if the snake moved correctly
        return snake.size() == INITIAL_SNAKE_LENGTH + 4;
    }

    private enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (direction != Direction.RIGHT)) {
                direction = Direction.LEFT;
            }

            if ((key == KeyEvent.VK_RIGHT) && (direction != Direction.LEFT)) {
                direction = Direction.RIGHT;
            }

            if ((key == KeyEvent.VK_UP) && (direction != Direction.DOWN)) {
                direction = Direction.UP;
            }

            if ((key == KeyEvent.VK_DOWN) && (direction != Direction.UP)) {
                direction = Direction.DOWN;
            }
        }
    }

    private class GameCycle implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (!gameOver) {
                updateGame();
                checkCollision();
            }
            renderGame();
        }
    }
}