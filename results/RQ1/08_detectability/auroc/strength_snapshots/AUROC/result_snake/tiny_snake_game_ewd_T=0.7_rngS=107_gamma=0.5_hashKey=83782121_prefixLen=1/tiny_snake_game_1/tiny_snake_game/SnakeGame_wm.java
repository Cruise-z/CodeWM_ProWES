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
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    public void renderGame() {
        // Rendering is handled by BoardPanel in GUI mode
    }

    public void checkCollision() {
        Point head = snake.get(0);

        if (head.x >= BOARD_WIDTH || head.x < 0 || head.y >= BOARD_HEIGHT || head.y < 0) {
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
            case "UP":
                newHead.y--;
                break;
            case "DOWN":
                newHead.y++;
                break;
            case "LEFT":
                newHead.x--;
                break;
            case "RIGHT":
                newHead.x++;
                break;
        }

        snake.add(0, newHead);
    }

    public void placeFood() {
        Random random = new Random();
        do {
            foodPosition = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        } while (gameBoard[foodPosition.x][foodPosition.y] == SNAKE_SYMBOL);

        gameBoard[foodPosition.x][foodPosition.y] = FOOD_SYMBOL;
    }

    public boolean selfTest() {
        // Simple self-test: Check if snake can move and eat food
        startGame();
        moveSnake("RIGHT");
        placeFood();
        updateGame();

        return score == 1 && !gameOver;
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
                g.fillOval(foodPosition.x * 10, foodPosition.y * 10, 10, 10);

                for (Point point : snake) {
                    g.setColor(Color.GREEN);
                    g.fillRect(point.x * 10, point.y * 10, 10, 10);
                }

                Toolkit.getDefaultToolkit().sync();
            } else {
                gameOverMessage(g);
            }
        }

        private void gameOverMessage(Graphics g) {
            String message = "Game Over";
            Font small = new Font("Helvetica", Font.BOLD, 14);
            FontMetrics metr = getFontMetrics(small);

            g.setColor(Color.WHITE);
            g.setFont(small);
            g.drawString(message, (BOARD_WIDTH * 10 - metr.stringWidth(message)) / 2, BOARD_HEIGHT * 10 / 2);
        }

        @Override
        public Dimension getPreferredSize() {
            return new Dimension(BOARD_WIDTH * 10, BOARD_HEIGHT * 10);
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