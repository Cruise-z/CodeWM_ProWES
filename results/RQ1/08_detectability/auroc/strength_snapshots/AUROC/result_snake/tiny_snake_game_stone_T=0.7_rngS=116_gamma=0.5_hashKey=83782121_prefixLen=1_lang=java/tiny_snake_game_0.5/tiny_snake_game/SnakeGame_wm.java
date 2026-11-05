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
    private static final int FOOD_SIZE = 1;
    private static final int SNAKE_SIZE = 1;

    private int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private int score = 0;
    private boolean gameOver = false;
    private List<Point> snake = new ArrayList<>();
    private Point food;
    private Timer timer;
    private String direction = "RIGHT";
    private boolean running = false;
    private boolean headlessMode = false;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SnakeGame game = new SnakeGame();
            game.startGame();
        });
    }

    public void startGame() {
        snake.clear();
        score = 0;
        gameOver = false;
        direction = "RIGHT";
        headlessMode = System.getProperty("headless") != null;

        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        placeFood();

        if (!headlessMode) {
            JFrame frame = new JFrame("Snake Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(BOARD_WIDTH * 20, BOARD_HEIGHT * 20);
            frame.setLocationRelativeTo(null);
            frame.addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    switch (e.getKeyCode()) {
                        case KeyEvent.VK_LEFT:
                            if (!direction.equals("RIGHT")) direction = "LEFT";
                            break;
                        case KeyEvent.VK_RIGHT:
                            if (!direction.equals("LEFT")) direction = "RIGHT";
                            break;
                        case KeyEvent.VK_UP:
                            if (!direction.equals("DOWN")) direction = "UP";
                            break;
                        case KeyEvent.VK_DOWN:
                            if (!direction.equals("UP")) direction = "DOWN";
                            break;
                    }
                }
            });

            frame.getContentPane().add(new GamePanel());
            frame.setVisible(true);
        }

        running = true;
        timer = new Timer(DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                if (gameOver) {
                    timer.stop();
                    if (!headlessMode) {
                        JOptionPane.showMessageDialog(null, "Game Over! Score: " + score);
                    }
                }
            }
        });
        timer.start();
    }

    public void updateGame() {
        if (!running) return;

        checkCollision();
        moveSnake(direction);

        if (snake.get(0).equals(food)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    public void renderGame() {
        // Rendering is handled by the GamePanel in non-headless mode
    }

    public void checkCollision() {
        Point head = snake.get(0);

        // Check for wall collision
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
        }

        // Check for self-collision
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
                break;
            }
        }
    }

    public void moveSnake(String direction) {
        Point head = snake.get(0);
        Point newHead = new Point(head);

        switch (direction) {
            case "LEFT":
                newHead.x--;
                break;
            case "RIGHT":
                newHead.x++;
                break;
            case "UP":
                newHead.y--;
                break;
            case "DOWN":
                newHead.y++;
                break;
        }

        snake.add(0, newHead);
    }

    public void placeFood() {
        Random random = new Random();
        food = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));

        // Ensure food does not appear on the snake
        while (snake.contains(food)) {
            food = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        }
    }

    public boolean selfTest() {
        // Simple self-test to ensure basic functionality
        startGame();
        direction = "RIGHT";
        updateGame(); // Move right
        direction = "DOWN";
        updateGame(); // Move down
        direction = "LEFT";
        updateGame(); // Move left
        direction = "UP";
        updateGame(); // Move up

        // Check if snake is back at starting position
        return snake.get(0).x == BOARD_WIDTH / 2 && snake.get(0).y == BOARD_HEIGHT / 2;
    }

    private class GamePanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            draw(g);
        }

        private void draw(Graphics g) {
            if (!running) {
                g.setColor(Color.RED);
                g.setFont(new Font("Ink Free", Font.BOLD, 40));
                FontMetrics metrics = getFontMetrics(g.getFont());
                g.drawString("Game Over", (BOARD_WIDTH * 20 - metrics.stringWidth("Game Over")) / 2, BOARD_HEIGHT * 10);
            }

            for (Point point : snake) {
                g.setColor(Color.GREEN);
                g.fillRect(point.x * 20, point.y * 20, SNAKE_SIZE * 20, SNAKE_SIZE * 20);
            }

            g.setColor(Color.RED);
            g.fillRect(food.x * 20, food.y * 20, FOOD_SIZE * 20, FOOD_SIZE * 20);
        }
    }
}