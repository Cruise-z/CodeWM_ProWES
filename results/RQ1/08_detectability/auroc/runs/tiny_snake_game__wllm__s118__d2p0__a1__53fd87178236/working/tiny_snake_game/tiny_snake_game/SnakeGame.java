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
    private static final int DOT_SIZE = 10;
    private static final int ALL_DOTS = BOARD_WIDTH * BOARD_HEIGHT;
    private static final int RAND_POS = 29;
    private static final int DELAY = 140;

    private final int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private int score;
    private boolean gameOver;
    private final List<Point> snake;
    private Point food;
    private int direction;
    private final Timer timer;
    private final JFrame frame;
    private final Canvas canvas;

    public SnakeGame() {
        this.snake = new ArrayList<>();
        this.food = new Point();
        this.direction = KeyEvent.VK_RIGHT;
        this.frame = new JFrame("Snake Game");
        this.canvas = new Canvas();
        initGame();
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            SnakeGame game = new SnakeGame();
            game.startGame();
        });
    }

    private void initGame() {
        snake.clear();
        snake.add(new Point(50, 50));
        locateFood();

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);

        canvas.setPreferredSize(new Dimension(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE));
        canvas.setBackground(Color.BLACK);
        canvas.setFocusable(true);
        canvas.addKeyListener(new TAdapter());

        frame.getContentPane().add(canvas);
        frame.pack();
        frame.setVisible(!gameOver);

        timer = new Timer(DELAY, new GameCycle());
        timer.start();
    }

    public void startGame() {
        if (gameOver) {
            initGame();
        }
    }

    public void updateGame() {
        checkCollision();
        moveSnake(null);
        checkFoodCollision();
    }

    public void renderGame() {
        canvas.repaint();
    }

    public void checkCollision() {
        // Check for head collision with body or walls
        Point head = snake.get(0);
        for (int i = snake.size() - 1; i > 0; i--) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
                break;
            }
        }
        if (head.x < 0 || head.x >= BOARD_WIDTH * DOT_SIZE ||
            head.y < 0 || head.y >= BOARD_HEIGHT * DOT_SIZE) {
            gameOver = true;
        }
        if (gameOver) {
            timer.stop();
        }
    }

    public void moveSnake(String direction) {
        if (direction != null) {
            switch (direction) {
                case "UP":
                    if (this.direction != KeyEvent.VK_DOWN) {
                        this.direction = KeyEvent.VK_UP;
                    }
                    break;
                case "DOWN":
                    if (this.direction != KeyEvent.VK_UP) {
                        this.direction = KeyEvent.VK_DOWN;
                    }
                    break;
                case "LEFT":
                    if (this.direction != KeyEvent.VK_RIGHT) {
                        this.direction = KeyEvent.VK_LEFT;
                    }
                    break;
                case "RIGHT":
                    if (this.direction != KeyEvent.VK_LEFT) {
                        this.direction = KeyEvent.VK_RIGHT;
                    }
                    break;
            }
        }
        Point head = new Point(snake.get(0));
        switch (this.direction) {
            case KeyEvent.VK_UP:
                head.y -= DOT_SIZE;
                break;
            case KeyEvent.VK_DOWN:
                head.y += DOT_SIZE;
                break;
            case KeyEvent.VK_LEFT:
                head.x -= DOT_SIZE;
                break;
            case KeyEvent.VK_RIGHT:
                head.x += DOT_SIZE;
                break;
        }
        snake.add(0, head);
        snake.remove(snake.size() - 1);
    }

    public void placeFood() {
        locateFood();
    }

    private void checkFoodCollision() {
        Point head = snake.get(0);
        if (head.x == food.x && head.y == food.y) {
            score++;
            snake.add(new Point());
            locateFood();
        }
    }

    private void locateFood() {
        Random rand = new Random();
        int x = ((rand.nextInt(RAND_POS) * DOT_SIZE));
        int y = ((rand.nextInt(RAND_POS) * DOT_SIZE));
        food = new Point(x, y);
        for (Point point : snake) {
            if (point.x == food.x && point.y == food.y) {
                locateFood(); // Retry placing food if it falls on the snake
                return;
            }
        }
    }

    public boolean selfTest() {
        // Simple test to ensure basic game mechanics work
        initGame();
        moveSnake("RIGHT");
        moveSnake("UP");
        moveSnake("LEFT");
        moveSnake("DOWN");
        return !gameOver && snake.size() == 2; // Start length + 1 for initial food collision
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();
            switch (key) {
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
    }

    private class Canvas extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (!gameOver) {
                drawObjects(g);
            } else {
                gameOver(g);
            }
        }

        private void drawObjects(Graphics g) {
            g.setColor(Color.RED);
            g.fillOval(food.x, food.y, DOT_SIZE, DOT_SIZE);

            g.setColor(Color.GREEN);
            for (Point point : snake) {
                g.fillRect(point.x, point.y, DOT_SIZE, DOT_SIZE);
            }
        }

        private void gameOver(Graphics g) {
            String msg = "Game Over";
            Font small = new Font("Helvetica", Font.BOLD, 14);
            FontMetrics metr = getFontMetrics(small);

            g.setColor(Color.WHITE);
            g.setFont(small);
            g.drawString(msg, (BOARD_WIDTH * DOT_SIZE - metr.stringWidth(msg)) / 2, (BOARD_HEIGHT * DOT_SIZE) / 2);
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
}