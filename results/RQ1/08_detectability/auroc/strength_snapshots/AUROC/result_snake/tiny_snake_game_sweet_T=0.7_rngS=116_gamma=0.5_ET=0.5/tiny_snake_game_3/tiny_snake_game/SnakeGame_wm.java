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

    private int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private int score;
    private boolean gameOver;
    private List<Point> snake;
    private List<Point> foodList;
    private Random random;
    private Timer timer;
    private Direction direction;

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
        snake = new ArrayList<>();
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        direction = Direction.RIGHT;
        score = 0;
        gameOver = false;
        foodList = new ArrayList<>();
        random = new Random();
        placeFood();

        JFrame frame = new JFrame("Snake Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().add(new GamePanel());
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        timer = new Timer(DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                renderGame();
                checkCollision();
                if (gameOver) {
                    timer.stop();
                }
            }
        });
        timer.start();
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

        if (head.equals(foodList.get(0))) {
            score++;
            foodList.remove(0);
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    public void renderGame() {
        // This method will be handled by the GamePanel's paintComponent method
    }

    public void checkCollision() {
        Point head = snake.get(0);
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
        }
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
                break;
            }
        }
    }

    public void moveSnake(String directionString) {
        switch (directionString) {
            case "UP":
                if (direction != Direction.DOWN) {
                    direction = Direction.UP;
                }
                break;
            case "DOWN":
                if (direction != Direction.UP) {
                    direction = Direction.DOWN;
                }
                break;
            case "LEFT":
                if (direction != Direction.RIGHT) {
                    direction = Direction.LEFT;
                }
                break;
            case "RIGHT":
                if (direction != Direction.LEFT) {
                    direction = Direction.RIGHT;
                }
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
        // Simple self-test to ensure basic functionality
        startGame();
        moveSnake("RIGHT");
        updateGame();
        moveSnake("DOWN");
        updateGame();
        return !gameOver && score == 0;
    }

    private class GamePanel extends JPanel {
        public GamePanel() {
            setPreferredSize(new Dimension(BOARD_WIDTH * 20, BOARD_HEIGHT * 20));
            setBackground(Color.BLACK);
            setFocusable(true);
            addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    super.keyPressed(e);
                    switch (e.getKeyCode()) {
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
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            draw(g);
        }

        private void draw(Graphics g) {
            if (!gameOver) {
                g.setColor(Color.RED);
                for (Point food : foodList) {
                    g.fillRect(food.x * 20, food.y * 20, 20, 20);
                }

                g.setColor(Color.GREEN);
                for (Point bodyPart : snake) {
                    g.fillRect(bodyPart.x * 20, bodyPart.y * 20, 20, 20);
                }

                Toolkit.getDefaultToolkit().sync();
            } else {
                gameOverMessage(g);
            }
        }

        private void gameOverMessage(Graphics g) {
            String msg = "Game Over";
            Font small = new Font("Helvetica", Font.BOLD, 14);
            FontMetrics metr = getFontMetrics(small);

            g.setColor(Color.WHITE);
            g.setFont(small);
            g.drawString(msg, (BOARD_WIDTH * 20 - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * 20 / 2);
        }
    }
}