import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SnakeGame {
    private static final int BOARD_WIDTH = 20;
    private static final int BOARD_HEIGHT = 20;
    private static final int INITIAL_SNAKE_LENGTH = 3;
    private static final int FOOD_CHAR = 2;
    private static final int SNAKE_CHAR = 1;
    private static final int EMPTY_CHAR = 0;
    private static final int DELAY = 150; // milliseconds

    private int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private int score = 0;
    private boolean gameOver = false;
    private List<int[]> snakePositions = new ArrayList<>();
    private int[] foodPosition;
    private Direction currentDirection = Direction.RIGHT;
    private Random random = new Random();

    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame();
        snakeGame.startGame();
    }

    public void startGame() {
        initializeGame();
        JFrame frame = new JFrame("Snake Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(BOARD_WIDTH * 20, BOARD_HEIGHT * 20);
        frame.add(new GamePanel());
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                changeDirection(e.getKeyCode());
            }
        });
        frame.setVisible(true);

        while (!gameOver) {
            try {
                Thread.sleep(DELAY);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            updateGame();
            frame.repaint();
        }
        System.out.println("Game Over! Your score: " + score);
    }

    private void initializeGame() {
        snakePositions.clear();
        score = 0;
        gameOver = false;
        currentDirection = Direction.RIGHT;
        for (int y = 0; y < BOARD_HEIGHT; y++) {
            for (int x = 0; x < BOARD_WIDTH; x++) {
                gameBoard[y][x] = EMPTY_CHAR;
            }
        }
        for (int i = 0; i < INITIAL_SNAKE_LENGTH; i++) {
            snakePositions.add(new int[]{BOARD_HEIGHT / 2, BOARD_WIDTH / 2 - i});
        }
        for (int[] position : snakePositions) {
            gameBoard[position[0]][position[1]] = SNAKE_CHAR;
        }
        placeFood();
    }

    public void updateGame() {
        moveSnake(currentDirection.toString().toLowerCase());
        checkCollision();
        if (snakePositions.get(0)[0] == foodPosition[0] && snakePositions.get(0)[1] == foodPosition[1]) {
            score++;
            placeFood();
        }
    }

    public void renderGame() {
        // Rendering logic is handled in GamePanel
    }

    public void checkCollision() {
        int headX = snakePositions.get(0)[1];
        int headY = snakePositions.get(0)[0];

        // Check for wall collision
        if (headX < 0 || headX >= BOARD_WIDTH || headY < 0 || headY >= BOARD_HEIGHT) {
            gameOver = true;
            return;
        }

        // Check for self collision
        for (int i = 1; i < snakePositions.size(); i++) {
            if (headX == snakePositions.get(i)[1] && headY == snakePositions.get(i)[0]) {
                gameOver = true;
                return;
            }
        }
    }

    public void moveSnake(String direction) {
        int headX = snakePositions.get(0)[1];
        int headY = snakePositions.get(0)[0];

        switch (direction) {
            case "up":
                if (currentDirection != Direction.DOWN) currentDirection = Direction.UP;
                break;
            case "down":
                if (currentDirection != Direction.UP) currentDirection = Direction.DOWN;
                break;
            case "left":
                if (currentDirection != Direction.RIGHT) currentDirection = Direction.LEFT;
                break;
            case "right":
                if (currentDirection != Direction.LEFT) currentDirection = Direction.RIGHT;
                break;
        }

        switch (currentDirection) {
            case UP:
                snakePositions.add(0, new int[]{headY - 1, headX});
                break;
            case DOWN:
                snakePositions.add(0, new int[]{headY + 1, headX});
                break;
            case LEFT:
                snakePositions.add(0, new int[]{headY, headX - 1});
                break;
            case RIGHT:
                snakePositions.add(0, new int[]{headY, headX + 1});
                break;
        }

        // Remove tail
        int[] tail = snakePositions.remove(snakePositions.size() - 1);
        gameBoard[tail[0]][tail[1]] = EMPTY_CHAR;

        // Update head position
        headX = snakePositions.get(0)[1];
        headY = snakePositions.get(0)[0];
        gameBoard[headY][headX] = SNAKE_CHAR;
    }

    public void placeFood() {
        do {
            foodPosition = new int[]{random.nextInt(BOARD_HEIGHT), random.nextInt(BOARD_WIDTH)};
        } while (gameBoard[foodPosition[0]][foodPosition[1]] != EMPTY_CHAR);
        gameBoard[foodPosition[0]][foodPosition[1]] = FOOD_CHAR;
    }

    public void changeDirection(int keyCode) {
        switch (keyCode) {
            case KeyEvent.VK_UP:
                currentDirection = Direction.UP;
                break;
            case KeyEvent.VK_DOWN:
                currentDirection = Direction.DOWN;
                break;
            case KeyEvent.VK_LEFT:
                currentDirection = Direction.LEFT;
                break;
            case KeyEvent.VK_RIGHT:
                currentDirection = Direction.RIGHT;
                break;
        }
    }

    public boolean selfTest() {
        // Implement self-test logic here
        return true; // Placeholder for self-test functionality
    }

    private enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    private class GamePanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            for (int y = 0; y < BOARD_HEIGHT; y++) {
                for (int x = 0; x < BOARD_WIDTH; x++) {
                    if (gameBoard[y][x] == SNAKE_CHAR) {
                        g.setColor(Color.GREEN);
                    } else if (gameBoard[y][x] == FOOD_CHAR) {
                        g.setColor(Color.RED);
                    } else {
                        g.setColor(Color.BLACK);
                    }
                    g.fillRect(x * 20, y * 20, 20, 20);
                }
            }
        }
    }
}