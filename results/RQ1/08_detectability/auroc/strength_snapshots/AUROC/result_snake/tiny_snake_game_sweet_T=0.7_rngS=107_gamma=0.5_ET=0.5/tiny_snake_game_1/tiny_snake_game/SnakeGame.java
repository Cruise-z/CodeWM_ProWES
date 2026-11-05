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
    private static final int DELAY = 140;
    private static final int FOOD_SYMBOL = 1;
    private static final int SNAKE_SYMBOL = 2;

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private final List<Point> snake = new ArrayList<>();
    private Point foodPosition;
    private int score;
    private boolean gameOver;
    private char currentDirection;
    private Timer timer;
    private Random random;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SnakeGame::new);
    }

    public SnakeGame() {
        initGame();
    }

    private void initGame() {
        snake.clear();
        gameBoardClear();
        score = 0;
        gameOver = false;
        currentDirection = 'R';
        random = new Random();

        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        placeFood();

        addKeyListener(new TAdapter());
        setFocusable(true);

        timer = new Timer(DELAY, new GameCycle());
        timer.start();
    }

    private void startGame() {
        if (gameOver) {
            initGame();
        }
    }

    private void updateGame() {
        if (!gameOver) {
            moveSnake(currentDirection);
            checkCollision();
        }
    }

    private void renderGame() {
        // In headless mode, this method can be used to print the game state to console
        StringBuilder boardState = new StringBuilder();
        for (int i = 0; i < BOARD_HEIGHT; i++) {
            for (int j = 0; j < BOARD_WIDTH; j++) {
                if (gameBoard[j][i] == SNAKE_SYMBOL) {
                    boardState.append('S');
                } else if (gameBoard[j][i] == FOOD_SYMBOL) {
                    boardState.append('F');
                } else {
                    boardState.append('.');
                }
            }
            boardState.append('\n');
        }
        System.out.println(boardState.toString());
    }

    private void checkCollision() {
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

        // Check for collision with food
        if (head.equals(foodPosition)) {
            score++;
            placeFood();
            snake.add(new Point(-1, -1)); // Add a new segment to the snake
        }
    }

    private void moveSnake(char direction) {
        Point head = new Point(snake.get(0));

        switch (direction) {
            case 'U':
                head.y--;
                break;
            case 'D':
                head.y++;
                break;
            case 'L':
                head.x--;
                break;
            case 'R':
                head.x++;
                break;
        }

        snake.add(0, head);

        // Remove the last segment if the snake didn't eat food
        if (!head.equals(foodPosition)) {
            snake.remove(snake.size() - 1);
        }

        gameBoardClear();
        for (Point segment : snake) {
            gameBoard[segment.x][segment.y] = SNAKE_SYMBOL;
        }
        gameBoard[foodPosition.x][foodPosition.y] = FOOD_SYMBOL;
    }

    private void placeFood() {
        do {
            foodPosition = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        } while (gameBoard[foodPosition.x][foodPosition.y] == SNAKE_SYMBOL);
    }

    private void gameBoardClear() {
        for (int i = 0; i < BOARD_WIDTH; i++) {
            for (int j = 0; j < BOARD_HEIGHT; j++) {
                gameBoard[i][j] = 0;
            }
        }
    }

    private boolean selfTest() {
        // Simple self-test to ensure basic functionality
        initGame();
        moveSnake('R');
        moveSnake('R');
        moveSnake('D');
        moveSnake('D');

        if (snake.size() != 4 || !snake.get(0).equals(new Point(BOARD_WIDTH / 2 + 2, BOARD_HEIGHT / 2 + 2))) {
            return false;
        }

        // Test collision with wall
        for (int i = 0; i < BOARD_WIDTH + 1; i++) {
            moveSnake('R');
        }
        if (!gameOver) {
            return false;
        }

        initGame();
        // Test collision with self
        moveSnake('R');
        moveSnake('D');
        moveSnake('L');
        moveSnake('U');
        if (!gameOver) {
            return false;
        }

        return true;
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (currentDirection != 'R')) {
                currentDirection = 'L';
            }

            if ((key == KeyEvent.VK_RIGHT) && (currentDirection != 'L')) {
                currentDirection = 'R';
            }

            if ((key == KeyEvent.VK_UP) && (currentDirection != 'D')) {
                currentDirection = 'U';
            }

            if ((key == KeyEvent.VK_DOWN) && (currentDirection != 'U')) {
                currentDirection = 'D';
            }
        }
    }

    private class GameCycle implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (!gameOver) {
                updateGame();
            } else {
                timer.stop();
            }
            renderGame();
        }
    }
}