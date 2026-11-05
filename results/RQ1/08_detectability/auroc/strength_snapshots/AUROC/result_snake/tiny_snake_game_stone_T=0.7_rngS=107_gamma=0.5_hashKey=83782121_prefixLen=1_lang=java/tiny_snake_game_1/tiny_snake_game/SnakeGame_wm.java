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
    private char direction;
    private Timer timer;
    private boolean runningHeadless;

    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame();
        snakeGame.startGame();
    }

    public void startGame() {
        snake.clear();
        score = 0;
        gameOver = false;
        direction = 'R';
        runningHeadless = false;

        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        placeFood();

        if (!runningHeadless) {
            JFrame frame = new JFrame("Snake Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.addKeyListener(new TAdapter());
            frame.getContentPane().add(new BoardPanel());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            timer = new Timer(DELAY, new GameCycle());
            timer.start();
        } else {
            selfTest();
        }
    }

    public void updateGame() {
        if (gameOver) {
            timer.stop();
            return;
        }

        checkCollision();
        moveSnake(String.valueOf(direction));

        if (snake.get(0).equals(foodPosition)) {
            score++;
            placeFood();
        }
    }

    public void renderGame() {
        // Rendering is handled by the BoardPanel class in GUI mode
    }

    public void checkCollision() {
        Point head = snake.get(0);

        if (head.x < 0 || head.y < 0 || head.x >= BOARD_WIDTH || head.y >= BOARD_HEIGHT) {
            gameOver = true;
        }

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

        switch (direction.toUpperCase()) {
            case "U":
                newHead.y--;
                break;
            case "D":
                newHead.y++;
                break;
            case "L":
                newHead.x--;
                break;
            case "R":
                newHead.x++;
                break;
        }

        snake.add(0, newHead);
        snake.remove(snake.size() - 1);
    }

    public void placeFood() {
        Random random = new Random();
        do {
            foodPosition = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        } while (gameBoard[foodPosition.x][foodPosition.y] == SNAKE_SYMBOL);
    }

    public boolean selfTest() {
        // Basic self-test to ensure game logic works
        startGame();
        runningHeadless = true;

        // Test snake movement
        moveSnake("R");
        if (snake.get(0).x != BOARD_WIDTH / 2 + 1) {
            return false;
        }

        // Test food placement
        placeFood();
        if (foodPosition.x < 0 || foodPosition.x >= BOARD_WIDTH || foodPosition.y < 0 || foodPosition.y >= BOARD_HEIGHT) {
            return false;
        }

        // Test collision detection
        snake.add(new Point(BOARD_WIDTH / 2 + 1, BOARD_HEIGHT / 2));
        updateGame();
        if (!gameOver) {
            return false;
        }

        return true;
    }

    private class BoardPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            draw(g);
        }

        private void draw(Graphics g) {
            if (!gameOver) {
                g.setColor(Color.RED);
                g.fillOval(foodPosition.x * getSquareWidth(), foodPosition.y * getSquareHeight(),
                        getSquareWidth(), getSquareHeight());

                for (Point point : snake) {
                    g.setColor(Color.GREEN);
                    g.fillRect(point.x * getSquareWidth(), point.y * getSquareHeight(),
                            getSquareWidth(), getSquareHeight());
                }

                Toolkit.getDefaultToolkit().sync();
            } else {
                gameOverMessage(g);
            }
        }

        private int getSquareWidth() {
            return getWidth() / BOARD_WIDTH;
        }

        private int getSquareHeight() {
            return getHeight() / BOARD_HEIGHT;
        }

        private void gameOverMessage(Graphics g) {
            String msg = "Game Over";
            Font small = new Font("Helvetica", Font.BOLD, 14);
            FontMetrics metr = getFontMetrics(small);

            g.setColor(Color.WHITE);
            g.setFont(small);
            g.drawString(msg, (getWidth() - metr.stringWidth(msg)) / 2, getHeight() / 2);
        }
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (direction != 'R')) {
                direction = 'L';
            }

            if ((key == KeyEvent.VK_RIGHT) && (direction != 'L')) {
                direction = 'R';
            }

            if ((key == KeyEvent.VK_UP) && (direction != 'D')) {
                direction = 'U';
            }

            if ((key == KeyEvent.VK_DOWN) && (direction != 'U')) {
                direction = 'D';
            }
        }
    }

    private class GameCycle implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            updateGame();
            renderGame();
        }
    }
}