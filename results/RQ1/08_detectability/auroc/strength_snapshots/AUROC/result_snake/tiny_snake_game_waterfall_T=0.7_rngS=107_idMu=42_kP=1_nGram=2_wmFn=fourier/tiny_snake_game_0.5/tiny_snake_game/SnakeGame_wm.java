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
    private static final int FOOD_SYMBOL = 1;
    private static final int SNAKE_SYMBOL = 2;

    private int[][] gameBoard;
    private int score;
    private boolean gameOver;
    private List<Point> snakeBody;
    private Point foodPosition;
    private Timer timer;
    private Direction currentDirection;
    private boolean isHeadless;

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame();
        if (args.length > 0 && args[0].equals("--headless")) {
            game.isHeadless = true;
        }
        game.startGame();
    }

    public void startGame() {
        gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
        score = 0;
        gameOver = false;
        snakeBody = new ArrayList<>();
        snakeBody.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        currentDirection = Direction.RIGHT;
        placeFood();

        if (!isHeadless) {
            JFrame frame = new JFrame("Snake Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.addKeyListener(new TAdapter());
            frame.add(new GamePanel());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        }

        timer = new Timer(DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                if (!gameOver) {
                    renderGame();
                } else {
                    timer.stop();
                    if (!isHeadless) {
                        JOptionPane.showMessageDialog(null, "Game Over! Score: " + score, "Game Over", JOptionPane.INFORMATION_MESSAGE);
                    }
                }
            }
        });
        timer.start();

        if (isHeadless) {
            while (!gameOver) {
                updateGame();
                try {
                    Thread.sleep(DELAY);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            System.out.println("Game Over! Score: " + score);
        }
    }

    public void updateGame() {
        checkCollision();
        if (!gameOver) {
            moveSnake(currentDirection);
            if (snakeBody.get(0).equals(foodPosition)) {
                score++;
                placeFood();
            } else {
                snakeBody.remove(snakeBody.size() - 1);
            }
        }
    }

    public void renderGame() {
        if (!isHeadless) {
            GamePanel panel = new GamePanel();
            panel.repaint();
        }
    }

    public void checkCollision() {
        Point head = snakeBody.get(0);
        if (head.x < 0 || head.y < 0 || head.x >= BOARD_WIDTH || head.y >= BOARD_HEIGHT) {
            gameOver = true;
        }
        for (int i = 1; i < snakeBody.size(); i++) {
            if (head.equals(snakeBody.get(i))) {
                gameOver = true;
                break;
            }
        }
    }

    public void moveSnake(String direction) {
        Point head = new Point(snakeBody.get(0));
        switch (direction) {
            case "UP":
                head.y--;
                break;
            case "DOWN":
                head.y++;
                break;
            case "LEFT":
                head.x--;
                break;
            case "RIGHT":
                head.x++;
                break;
        }
        snakeBody.add(0, head);
    }

    public void placeFood() {
        Random random = new Random();
        foodPosition = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        while (snakeBody.contains(foodPosition)) {
            foodPosition = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        }
        gameBoard[foodPosition.x][foodPosition.y] = FOOD_SYMBOL;
    }

    public boolean selfTest() {
        // Simple self-test to ensure basic functionality
        startGame();
        moveSnake("RIGHT");
        moveSnake("RIGHT");
        moveSnake("UP");
        moveSnake("UP");
        return score == 0 && !gameOver;
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();
            switch (key) {
                case KeyEvent.VK_UP:
                    if (currentDirection != Direction.DOWN) {
                        currentDirection = Direction.UP;
                    }
                    break;
                case KeyEvent.VK_DOWN:
                    if (currentDirection != Direction.UP) {
                        currentDirection = Direction.DOWN;
                    }
                    break;
                case KeyEvent.VK_LEFT:
                    if (currentDirection != Direction.RIGHT) {
                        currentDirection = Direction.LEFT;
                    }
                    break;
                case KeyEvent.VK_RIGHT:
                    if (currentDirection != Direction.LEFT) {
                        currentDirection = Direction.RIGHT;
                    }
                    break;
            }
        }
    }

    private class GamePanel extends JPanel {
        private static final int DOT_SIZE = 20;
        private static final Color FOOD_COLOR = Color.RED;
        private static final Color SNAKE_COLOR = Color.GREEN;

        public GamePanel() {
            setBackground(Color.BLACK);
            setPreferredSize(new Dimension(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE));
            setFocusable(true);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            doDrawing(g);
        }

        private void doDrawing(Graphics g) {
            if (!gameOver) {
                drawFood(g);
                drawSnake(g);
            } else {
                gameOverMessage(g);
            }
        }

        private void drawFood(Graphics g) {
            g.setColor(FOOD_COLOR);
            g.fillRect(foodPosition.x * DOT_SIZE, foodPosition.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);
        }

        private void drawSnake(Graphics g) {
            g.setColor(SNAKE_COLOR);
            for (Point point : snakeBody) {
                g.fillRect(point.x * DOT_SIZE, point.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);
            }
        }

        private void gameOverMessage(Graphics g) {
            String msg = "Game Over";
            Font small = new Font("Helvetica", Font.BOLD, 14);
            FontMetrics metr = getFontMetrics(small);

            g.setColor(Color.WHITE);
            g.setFont(small);
            g.drawString(msg, (BOARD_WIDTH * DOT_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * DOT_SIZE / 2);
        }
    }
}