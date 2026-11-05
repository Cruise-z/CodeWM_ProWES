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
    private static final int BOARD_HEIGHT = 20;
    private static final int SNAKE_PART_SIZE = 20;
    private static final int DELAY = 150;

    private int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private int score = 0;
    private boolean gameOver = false;
    private List<Point> snakeParts = new ArrayList<>();
    private Point foodPosition;
    private Random random = new Random();
    private Direction direction = Direction.RIGHT;
    private Timer timer;
    private boolean headlessMode = false;

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame();
        if (args.length > 0 && args[0].equals("headless")) {
            game.headlessMode = true;
        }
        game.startGame();
    }

    public void startGame() {
        snakeParts.clear();
        snakeParts.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        placeFood();
        if (!headlessMode) {
            JFrame frame = new JFrame("Snake Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(BOARD_WIDTH * SNAKE_PART_SIZE, BOARD_HEIGHT * SNAKE_PART_SIZE);
            frame.setResizable(false);
            frame.addKeyListener(new TAdapter());
            frame.getContentPane().add(new BoardPanel());
            frame.setVisible(true);

            timer = new Timer(DELAY, new GameCycle());
            timer.start();
        } else {
            // Headless mode logic can be added here if needed
            selfTest();
        }
    }

    public void updateGame() {
        moveSnake(direction.name());
        checkCollision();
    }

    public void renderGame() {
        // Rendering logic handled in BoardPanel
    }

    public void checkCollision() {
        Point head = snakeParts.get(0);
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
        }
        for (int i = 1; i < snakeParts.size(); i++) {
            if (head.equals(snakeParts.get(i))) {
                gameOver = true;
            }
        }
        if (head.equals(foodPosition)) {
            score += 10;
            placeFood();
            snakeParts.add(new Point(-1, -1)); // Grow snake
        }
        if (gameOver) {
            timer.stop();
        }
    }

    public void moveSnake(String direction) {
        Point head = new Point(snakeParts.get(0));
        switch (Direction.valueOf(direction)) {
            case RIGHT:
                head.x++;
                break;
            case LEFT:
                head.x--;
                break;
            case UP:
                head.y--;
                break;
            case DOWN:
                head.y++;
                break;
        }
        snakeParts.add(0, head);
        snakeParts.remove(snakeParts.size() - 1);
    }

    public void placeFood() {
        int x = random.nextInt(BOARD_WIDTH);
        int y = random.nextInt(BOARD_HEIGHT);
        foodPosition = new Point(x, y);
    }

    public boolean selfTest() {
        // Simple test to check if the game can be played one cycle
        startGame();
        moveSnake("RIGHT");
        checkCollision();
        return !gameOver;
    }

    private enum Direction {
        RIGHT, LEFT, UP, DOWN
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_LEFT:
                    if (direction != Direction.RIGHT)
                        direction = Direction.LEFT;
                    break;
                case KeyEvent.VK_RIGHT:
                    if (direction != Direction.LEFT)
                        direction = Direction.RIGHT;
                    break;
                case KeyEvent.VK_UP:
                    if (direction != Direction.DOWN)
                        direction = Direction.UP;
                    break;
                case KeyEvent.VK_DOWN:
                    if (direction != Direction.UP)
                        direction = Direction.DOWN;
                    break;
            }
        }
    }

    private class GameCycle implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (!gameOver) {
                updateGame();
                renderGame();
            }
        }
    }

    private class BoardPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            drawObjects(g);
        }

        private void drawObjects(Graphics g) {
            if (!gameOver) {
                g.setColor(Color.RED);
                g.fillRect(foodPosition.x * SNAKE_PART_SIZE, foodPosition.y * SNAKE_PART_SIZE, SNAKE_PART_SIZE, SNAKE_PART_SIZE);

                for (Point part : snakeParts) {
                    g.setColor(Color.GREEN);
                    g.fillRect(part.x * SNAKE_PART_SIZE, part.y * SNAKE_PART_SIZE, SNAKE_PART_SIZE, SNAKE_PART_SIZE);
                }

                Toolkit.getDefaultToolkit().sync();
            } else {
                gameOverMessage(g);
            }
        }

        private void gameOverMessage(Graphics g) {
            String message = "Game Over";
            Font font = new Font("Helvetica", Font.BOLD, 40);
            FontMetrics metrics = getFontMetrics(font);
            g.setColor(Color.WHITE);
            g.setFont(font);
            g.drawString(message, (BOARD_WIDTH * SNAKE_PART_SIZE - metrics.stringWidth(message)) / 2, BOARD_HEIGHT * SNAKE_PART_SIZE / 2);
        }
    }
}