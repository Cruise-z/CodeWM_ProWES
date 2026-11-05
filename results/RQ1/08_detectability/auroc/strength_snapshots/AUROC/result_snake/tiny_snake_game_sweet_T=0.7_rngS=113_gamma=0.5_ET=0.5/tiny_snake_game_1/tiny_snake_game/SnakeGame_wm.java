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
    private static final int CELL_SIZE = 20;
    private static final int INITIAL_SNAKE_LENGTH = 3;
    private static final int DELAY = 150;

    private int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private int score;
    private boolean gameOver;
    private List<Point> snake = new ArrayList<>();
    private Point food;
    private Direction direction;
    private Timer timer;
    private Random random;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SnakeGame game = new SnakeGame();
            game.startGame();
        });
    }

    public void startGame() {
        initializeGame();
        createAndShowGUI();
        selfTest();
    }

    private void initializeGame() {
        score = 0;
        gameOver = false;
        snake.clear();
        direction = Direction.RIGHT;
        random = new Random();

        // Initialize snake position
        for (int i = 0; i < INITIAL_SNAKE_LENGTH; i++) {
            snake.add(new Point(BOARD_WIDTH / 2 - i, BOARD_HEIGHT / 2));
        }

        placeFood();
        timer = new Timer(DELAY, new GameCycle());
        timer.start();
    }

    private void createAndShowGUI() {
        JFrame frame = new JFrame("Snake Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.addKeyListener(new TAdapter());
        frame.getContentPane().add(new BoardPanel());
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void updateGame() {
        if (!gameOver) {
            moveSnake();
            checkCollision();
        }
    }

    private void renderGame() {
        // Rendering is handled by the BoardPanel's paintComponent method
    }

    private void checkCollision() {
        // Check for collision with the wall
        Point head = snake.get(0);
        if (head.x < 0 || head.y < 0 || head.x >= BOARD_WIDTH || head.y >= BOARD_HEIGHT) {
            gameOver = true;
        }

        // Check for collision with itself
        for (int i = 1; i < snake.size(); i++) {
            if (snake.get(i).equals(head)) {
                gameOver = true;
            }
        }

        // Check for collision with food
        if (head.equals(food)) {
            score++;
            placeFood();
        }
    }

    private void moveSnake() {
        Point head = snake.get(0);
        Point newHead = new Point(head);

        switch (direction) {
            case UP:
                newHead.y--;
                break;
            case DOWN:
                newHead.y++;
                break;
            case LEFT:
                newHead.x--;
                break;
            case RIGHT:
                newHead.x++;
                break;
        }

        snake.add(0, newHead);
        snake.remove(snake.size() - 1);
    }

    private void placeFood() {
        do {
            food = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        } while (snake.contains(food));
    }

    private boolean selfTest() {
        // Simple self-test to ensure basic functionality
        initializeGame();
        moveSnake();
        checkCollision();
        return !gameOver && score == 0;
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
            updateGame();
            renderGame();
            if (gameOver) {
                timer.stop();
            }
        }
    }

    private class BoardPanel extends JPanel {
        public BoardPanel() {
            setBackground(Color.BLACK);
            setPreferredSize(new Dimension(BOARD_WIDTH * CELL_SIZE, BOARD_HEIGHT * CELL_SIZE));
            setFocusable(true);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            draw(g);
        }

        private void draw(Graphics g) {
            if (!gameOver) {
                // Draw food
                g.setColor(Color.RED);
                g.fillRect(food.x * CELL_SIZE, food.y * CELL_SIZE, CELL_SIZE, CELL_SIZE);

                // Draw snake
                g.setColor(Color.GREEN);
                for (Point point : snake) {
                    g.fillRect(point.x * CELL_SIZE, point.y * CELL_SIZE, CELL_SIZE, CELL_SIZE);
                }

                // Draw score
                g.setColor(Color.WHITE);
                g.setFont(new Font("Verdana", Font.BOLD, 20));
                g.drawString("Score: " + score, 10, 20);
            } else {
                // Draw game over message
                g.setColor(Color.WHITE);
                g.setFont(new Font("Verdana", Font.BOLD, 40));
                g.drawString("Game Over", (BOARD_WIDTH * CELL_SIZE - g.getFontMetrics().stringWidth("Game Over")) / 2, (BOARD_HEIGHT * CELL_SIZE) / 2);
            }
        }
    }
}