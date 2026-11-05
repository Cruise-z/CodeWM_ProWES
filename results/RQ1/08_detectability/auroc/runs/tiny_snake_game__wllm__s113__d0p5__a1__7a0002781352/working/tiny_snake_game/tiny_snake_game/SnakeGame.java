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
    private static final int BOARD_WIDTH = 20;
    private static final int BOARD_HEIGHT = 20;
    private static final int CELL_SIZE = 20;
    private static final int INITIAL_SNAKE_LENGTH = 3;
    private static final int DELAY = 150;

    private int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private int score;
    private boolean gameOver;
    private List<Point> snake = new ArrayList<>();
    private Point food;
    private Timer timer;
    private int directionX = 0;
    private int directionY = -1;
    private Random random = new Random();

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame();
            frame.add(game);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(BOARD_WIDTH * CELL_SIZE, BOARD_HEIGHT * CELL_SIZE);
            frame.setVisible(true);
            game.startGame();
        });
    }

    public void startGame() {
        snake.clear();
        score = 0;
        gameOver = false;
        directionX = 0;
        directionY = -1;

        // Initialize snake
        for (int i = 0; i < INITIAL_SNAKE_LENGTH; i++) {
            snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2 + i));
        }

        // Place initial food
        placeFood();

        // Start the game loop
        timer = new Timer(DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                if (!gameOver) {
                    renderGame();
                } else {
                    timer.stop();
                }
            }
        });
        timer.start();

        // Add key listener
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                changeDirection(e.getKeyCode());
            }
        });
        setFocusable(true);
    }

    private void updateGame() {
        // Move the snake
        Point head = new Point(snake.get(0).x + directionX, snake.get(0).y + directionY);

        // Check for collisions
        checkCollision(head);

        // Add new head and remove tail if not eating food
        snake.add(0, head);
        if (head.equals(food)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    private void renderGame() {
        repaint();
    }

    private void checkCollision(Point head) {
        // Check for wall collision
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
            return;
        }

        // Check for self-collision
        for (Point bodyPart : snake.subList(1, snake.size())) {
            if (head.equals(bodyPart)) {
                gameOver = true;
                return;
            }
        }
    }

    private void moveSnake(String direction) {
        switch (direction) {
            case "UP":
                if (directionY == 0) {
                    directionX = 0;
                    directionY = -1;
                }
                break;
            case "DOWN":
                if (directionY == 0) {
                    directionX = 0;
                    directionY = 1;
                }
                break;
            case "LEFT":
                if (directionX == 0) {
                    directionX = -1;
                    directionY = 0;
                }
                break;
            case "RIGHT":
                if (directionX == 0) {
                    directionX = 1;
                    directionY = 0;
                }
                break;
        }
    }

    private void placeFood() {
        do {
            food = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        } while (snake.contains(food));
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    private void draw(Graphics g) {
        if (!gameOver) {
            // Draw food
            g.setColor(Color.RED);
            g.fillRect(food.x * CELL_SIZE, food.y * CELL_SIZE, CELL_SIZE, CELL_SIZE);

            // Draw snake
            for (Point bodyPart : snake) {
                g.setColor(Color.GREEN);
                g.fillRect(bodyPart.x * CELL_SIZE, bodyPart.y * CELL_SIZE, CELL_SIZE, CELL_SIZE);
            }

            // Draw score
            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 14));
            g.drawString("Score: " + score, 10, 20);
        } else {
            // Draw game over message
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("Game Over", (BOARD_WIDTH * CELL_SIZE - g.getFontMetrics().stringWidth("Game Over")) / 2, BOARD_HEIGHT * CELL_SIZE / 2);
        }
    }

    private void changeDirection(int keyCode) {
        switch (keyCode) {
            case KeyEvent.VK_UP:
                moveSnake("UP");
                break;
            case KeyEvent.VK_DOWN:
                moveSnake("DOWN");
                break;
            case KeyEvent.VK_LEFT:
                moveSnake("LEFT");
                break;
            case KeyEvent.VK_RIGHT:
                moveSnake("RIGHT");
                break;
        }
    }

    public boolean selfTest() {
        // Simple test to ensure basic game mechanics work
        startGame();
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        moveSnake("DOWN");
        moveSnake("DOWN");
        moveSnake("LEFT");
        moveSnake("LEFT");
        moveSnake("UP");

        // Expecting snake to grow by one after eating food
        placeFood();
        moveSnake("UP");

        return snake.size() == INITIAL_SNAKE_LENGTH + 1;
    }
}