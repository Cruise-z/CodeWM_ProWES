
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SnakeGame implements ActionListener {
    private static final int WIDTH = 400;
    private static final int HEIGHT = 400;
    private static final int UNIT_SIZE = 20;
    private static final int GAME_UNITS = (WIDTH * HEIGHT) / (UNIT_SIZE * UNIT_SIZE);
    private static final int DELAY = 150;

    private final int[][] gameBoard = new int[HEIGHT / UNIT_SIZE][WIDTH / UNIT_SIZE];
    private int score;
    private boolean gameOver = false;

    private final List<int[]> snake = new ArrayList<>();
    private int[] foodPosition;

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame();
        game.startGame();
    }

    public void startGame() {
        snake.clear();
        snake.add(new int[]{WIDTH / 2, HEIGHT / 2});
        score = 0;
        gameOver = false;
        placeFood();

        JFrame frame = new JFrame("Snake Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(WIDTH, HEIGHT);
        frame.setResizable(false);
        frame.setVisible(true);

        JPanel gamePanel = new GamePanel();
        frame.add(gamePanel);

        frame.addKeyListener(new MyKeyAdapter());

        Timer timer = new Timer(DELAY, this);
        timer.start();
    }

    public void updateGame() {
        moveSnake(null); // Implement direction control
        checkCollision();
        placeFood();
    }

    public void renderGame() {
        // This method will be handled by the GamePanel's repaint mechanism
    }

    public void checkCollision() {
        // Check for head collision with body or wall
        int[] head = snake.get(0);
        for (int i = 1; i < snake.size(); i++) {
            if (head[0] == snake.get(i)[0] && head[1] == snake.get(i)[1]) {
                gameOver = true;
            }
        }
        if (head[0] < 0 || head[0] >= WIDTH || head[1] < 0 || head[1] >= HEIGHT) {
            gameOver = true;
        }
    }

    public void moveSnake(String direction) {
        // Move the snake in the specified direction
        int[] head = snake.get(0);
        int newX = head[0];
        int newY = head[1];

        // Placeholder for direction logic, needs to be enhanced
        // For now, let's just move the snake to the right as a placeholder
        newX += UNIT_SIZE;

        snake.add(0, new int[]{newX, newY});
        snake.remove(snake.size() - 1);
    }

    public void placeFood() {
        Random random = new Random();
        int x = random.nextInt((int) (WIDTH / UNIT_SIZE));
        int y = random.nextInt((int) (HEIGHT / UNIT_SIZE));

        // Ensure food is not placed on top of the snake
        for (int[] segment : snake) {
            if (segment[0] == x && segment[1] == y) {
                placeFood();
                return;
            }
        }
        foodPosition = new int[]{x * UNIT_SIZE, y * UNIT_SIZE};
    }

    public boolean selfTest() {
        // Implement self-test logic
        // For now, we'll just return true as a placeholder
        return true;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
        } else {
            System.out.println("Game Over! Score: " + score);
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
                if (foodPosition != null) {
                    g.setColor(Color.RED);
                    g.fillRect(foodPosition[0], foodPosition[1], UNIT_SIZE, UNIT_SIZE);
                }

                // Draw snake
                for (int[] segment : snake) {
                    g.setColor(Color.GREEN);
                    g.fillRect(segment[0], segment[1], UNIT_SIZE, UNIT_SIZE);
                }

            } else {
                // Display game over message
                g.setColor(Color.BLACK);
                g.drawString("Game Over! Score: " + score, WIDTH / 2, HEIGHT / 2);
            }
        }
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_UP:
                    // Move up logic
                    break;
                case KeyEvent.VK_DOWN:
                    // Move down logic
                    break;
                case KeyEvent.VK_LEFT:
                    // Move left logic
                    break;
                case KeyEvent.VK_RIGHT:
                    // Move right logic
                    break;
            }
        }
    }
}