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
        snakeGame.mainMenu();
    }

    public void mainMenu() {
        String[] options = {"Start Game", "Run Headless Test"};
        int choice = JOptionPane.showOptionDialog(null,
                "Choose an option:",
                "Snake Game",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                options,
                options[0]);

        if (choice == 0) {
            runningHeadless = false;
            startGame();
        } else if (choice == 1) {
            runningHeadless = true;
            if (!selfTest()) {
                System.out.println("Self-test failed.");
            } else {
                System.out.println("Self-test passed.");
            }
        }
    }

    public void startGame() {
        snake.clear();
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        direction = 'R';
        score = 0;
        gameOver = false;
        placeFood();

        if (!runningHeadless) {
            JFrame frame = new JFrame("Snake Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());
            frame.addKeyListener(new TAdapter());
            frame.add(new BoardPanel(), BorderLayout.CENTER);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            timer = new Timer(DELAY, new GameCycle());
            timer.start();
        }
    }

    public void updateGame() {
        if (!gameOver) {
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

            if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT || snake.contains(head)) {
                gameOver = true;
            } else {
                snake.add(0, head);
                if (head.equals(foodPosition)) {
                    score++;
                    placeFood();
                } else {
                    snake.remove(snake.size() - 1);
                }
            }
        }
    }

    public void renderGame() {
        if (!runningHeadless) {
            repaint();
        }
    }

    public void checkCollision() {
        if (gameOver) {
            timer.stop();
        }
    }

    public void moveSnake(String direction) {
        switch (direction) {
            case "UP":
                if (this.direction != 'D') this.direction = 'U';
                break;
            case "DOWN":
                if (this.direction != 'U') this.direction = 'D';
                break;
            case "LEFT":
                if (this.direction != 'R') this.direction = 'L';
                break;
            case "RIGHT":
                if (this.direction != 'L') this.direction = 'R';
                break;
        }
    }

    public void placeFood() {
        Random random = new Random();
        int foodX, foodY;
        do {
            foodX = random.nextInt(BOARD_WIDTH);
            foodY = random.nextInt(BOARD_HEIGHT);
        } while (snake.contains(new Point(foodX, foodY)));
        foodPosition = new Point(foodX, foodY);
    }

    public boolean selfTest() {
        // Basic test to ensure game mechanics work
        startGame();
        moveSnake("RIGHT");
        updateGame();
        if (snake.get(0).x != 1 || snake.size() != 1) return false;

        moveSnake("DOWN");
        updateGame();
        if (snake.get(0).y != 1 || snake.size() != 1) return false;

        foodPosition = new Point(1, 1);
        updateGame();
        if (snake.size() != 2 || score != 1) return false;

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
                g.fillOval(foodPosition.x * getTileSize(), foodPosition.y * getTileSize(), getTileSize(), getTileSize());

                g.setColor(Color.GREEN);
                for (Point point : snake) {
                    g.fillRect(point.x * getTileSize(), point.y * getTileSize(), getTileSize(), getTileSize());
                }

                Toolkit.getDefaultToolkit().sync();
            } else {
                gameOverMessage(g);
            }
        }

        private int getTileSize() {
            return getWidth() / BOARD_WIDTH;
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
            checkCollision();
            renderGame();
        }
    }
}