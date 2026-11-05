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
    private static final int DELAY = 150;
    private static final int FOOD_CHAR = 0;
    private static final int SNAKE_CHAR = 1;

    private final int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private final List<Point> snake = new ArrayList<>();
    private Point foodPosition;
    private int score;
    private boolean gameOver;
    private char currentDirection = 'R'; // R, L, U, D for right, left, up, down

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame();
            frame.add(game);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400, 400);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            game.startGame();
        });
    }

    public void startGame() {
        snake.clear();
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        score = 0;
        gameOver = false;
        placeFood();

        Timer timer = new Timer(DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!gameOver) {
                    updateGame();
                    renderGame();
                } else {
                    ((Timer) e.getSource()).stop();
                }
            }
        });
        timer.start();

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_LEFT:
                        if (currentDirection != 'R') currentDirection = 'L';
                        break;
                    case KeyEvent.VK_RIGHT:
                        if (currentDirection != 'L') currentDirection = 'R';
                        break;
                    case KeyEvent.VK_UP:
                        if (currentDirection != 'D') currentDirection = 'U';
                        break;
                    case KeyEvent.VK_DOWN:
                        if (currentDirection != 'U') currentDirection = 'D';
                        break;
                }
            }
        });
        setFocusable(true);
    }

    public void updateGame() {
        moveSnake(currentDirection);
        checkCollision();
    }

    public void renderGame() {
        repaint();
    }

    public void checkCollision() {
        Point head = snake.get(0);
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
            return;
        }
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
                return;
            }
        }
        if (head.equals(foodPosition)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    public void moveSnake(String direction) {
        Point head = snake.get(0);
        Point newHead = new Point(head.x, head.y);

        switch (direction) {
            case "L":
                newHead.x--;
                break;
            case "R":
                newHead.x++;
                break;
            case "U":
                newHead.y--;
                break;
            case "D":
                newHead.y++;
                break;
        }

        snake.add(0, newHead);
    }

    public void placeFood() {
        Random random = new Random();
        do {
            foodPosition = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        } while (snake.contains(foodPosition));
    }

    public boolean selfTest() {
        // Simple test to ensure basic game mechanics work
        snake.clear();
        snake.add(new Point(5, 5));
        currentDirection = "R";
        moveSnake(currentDirection);
        checkCollision(); // Should not collide with anything
        if (snake.size() != 2 || !snake.get(0).equals(new Point(6, 5))) {
            return false;
        }
        moveSnake(currentDirection);
        checkCollision(); // Still no collision
        if (snake.size() != 3 || !snake.get(0).equals(new Point(7, 5))) {
            return false;
        }
        foodPosition = new Point(8, 5);
        moveSnake(currentDirection);
        checkCollision(); // Snake eats food, grows, score increases
        if (snake.size() != 4 || score != 1) {
            return false;
        }
        currentDirection = "U";
        moveSnake(currentDirection);
        moveSnake(currentDirection);
        moveSnake(currentDirection);
        moveSnake(currentDirection);
        checkCollision(); // Snake hits wall, game over
        return gameOver;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    private void draw(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.RED);
            g.fillRect(foodPosition.x * 20, foodPosition.y * 20, 20, 20);

            for (Point point : snake) {
                g.setColor(Color.GREEN);
                g.fillRect(point.x * 20, point.y * 20, 20, 20);
            }

            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("Score: " + score, 10, 20);
        } else {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("Game Over", (getWidth() - 200) / 2, getHeight() / 2);
        }
    }
}