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
    private static final int DELAY = 150;
    private static final int FOOD_QUANTITY = 1;

    private int[][] gameBoard;
    private int score;
    private boolean gameOver;
    private List<Point> snake;
    private List<Point> foodList;
    private Random random;
    private Timer timer;
    private Direction direction;
    private boolean running;

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SnakeGame game = new SnakeGame();
            game.startGame();
        });
    }

    public void startGame() {
        gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
        score = 0;
        gameOver = false;
        snake = new ArrayList<>();
        foodList = new ArrayList<>();
        random = new Random();
        direction = Direction.RIGHT;
        running = true;

        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        placeFood();

        JFrame frame = new JFrame("Snake Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().add(this);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        addKeyListener(new TAdapter());
        setFocusable(true);
        setPreferredSize(new Dimension(BOARD_WIDTH * 15, BOARD_HEIGHT * 15));

        timer = new Timer(DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                renderGame();
                checkCollision();
            }
        });
        timer.start();
    }

    public void updateGame() {
        if (!running) {
            timer.stop();
            return;
        }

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

        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            running = false;
            return;
        }

        for (Point bodyPart : snake) {
            if (bodyPart.equals(head)) {
                running = false;
                return;
            }
        }

        snake.add(0, head);

        for (Iterator<Point> iterator = foodList.iterator(); iterator.hasNext();) {
            Point food = iterator.next();
            if (food.equals(head)) {
                score++;
                iterator.remove();
                placeFood();
            } else {
                snake.remove(snake.size() - 1);
            }
        }
    }

    public void renderGame() {
        repaint();
    }

    public void checkCollision() {
        if (!running) {
            gameOver = true;
            timer.stop();
        }
    }

    public void moveSnake(String direction) {
        switch (direction) {
            case "UP":
                if (this.direction != Direction.DOWN) this.direction = Direction.UP;
                break;
            case "DOWN":
                if (this.direction != Direction.UP) this.direction = Direction.DOWN;
                break;
            case "LEFT":
                if (this.direction != Direction.RIGHT) this.direction = Direction.LEFT;
                break;
            case "RIGHT":
                if (this.direction != Direction.LEFT) this.direction = Direction.RIGHT;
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
        // Basic self-test to ensure the game can start and run
        startGame();
        if (gameOver || !running) {
            return false;
        }
        moveSnake("RIGHT");
        updateGame();
        if (gameOver || !running) {
            return false;
        }
        return true;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (!gameOver) {
            for (Point food : foodList) {
                g.setColor(Color.RED);
                g.fillRect(food.x * 15, food.y * 15, 15, 15);
            }

            for (Point bodyPart : snake) {
                g.setColor(Color.GREEN);
                g.fillRect(bodyPart.x * 15, bodyPart.y * 15, 15, 15);
            }

            g.setColor(Color.BLACK);
            g.drawString("Score: " + score, 5, 15);
        } else {
            g.setColor(Color.RED);
            g.setFont(new Font("Ink Free", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Game Over", (getWidth() - metrics.stringWidth("Game Over")) / 2, getHeight() / 2);
        }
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
}