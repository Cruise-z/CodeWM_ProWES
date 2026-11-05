import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SnakeGame implements ActionListener {

    private static final int BOARD_WIDTH = 30;
    private static final int BOARD_HEIGHT = 30;
    private static final int DELAY = 140;
    private static final int FOOD_QUANTITY = 1;

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private final List<Point> snake = new ArrayList<>();
    private final List<Point> foodList = new ArrayList<>();
    private final Random random = new Random();
    private int score;
    private boolean gameOver;
    private char currentDirection = 'R'; // R (Right), L (Left), U (Up), D (Down)
    private Timer timer;
    private boolean headlessMode;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            SnakeGame game = new SnakeGame(false);
            game.startGame();
        });
    }

    public SnakeGame(boolean headlessMode) {
        this.headlessMode = headlessMode;
        initializeGame();
    }

    public void startGame() {
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        placeFood();
        if (!headlessMode) {
            JFrame frame = new JFrame("Snake Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setResizable(false);
            frame.setLayout(new BorderLayout());
            frame.addKeyListener(new TAdapter());
            frame.add(new Board(this), BorderLayout.CENTER);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        }
        timer = new Timer(DELAY, this);
        timer.start();
    }

    public void updateGame() {
        if (gameOver) {
            timer.stop();
            return;
        }
        checkCollision();
        moveSnake(currentDirection);
    }

    public void renderGame(Graphics g) {
        if (gameOver) {
            drawGameOver(g);
            return;
        }
        for (Point point : foodList) {
            g.setColor(Color.RED);
            g.fillRect(point.x * 10, point.y * 10, 10, 10);
        }
        for (Point point : snake) {
            g.setColor(Color.GREEN);
            g.fillRect(point.x * 10, point.y * 10, 10, 10);
        }
        g.setColor(Color.BLACK);
        g.drawString("Score: " + score, 10, 20);
    }

    public void checkCollision() {
        Point head = snake.get(0);
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
                break;
            }
        }
        if (head.x < 0 || head.y < 0 || head.x >= BOARD_WIDTH || head.y >= BOARD_HEIGHT) {
            gameOver = true;
        }
    }

    public void moveSnake(String direction) {
        Point head = new Point(snake.get(0));
        switch (direction) {
            case "U":
                head.y--;
                break;
            case "D":
                head.y++;
                break;
            case "L":
                head.x--;
                break;
            case "R":
                head.x++;
                break;
            default:
                throw new IllegalArgumentException("Invalid direction: " + direction);
        }
        snake.add(0, head);
        if (foodList.contains(head)) {
            foodList.remove(head);
            placeFood();
            score += 10;
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    public void placeFood() {
        while (foodList.size() < FOOD_QUANTITY) {
            Point food = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
            if (!snake.contains(food)) {
                foodList.add(food);
            }
        }
    }

    public boolean selfTest() {
        // Simple self-test to ensure basic game mechanics work
        startGame();
        moveSnake("R");
        moveSnake("R");
        moveSnake("U");
        moveSnake("L");
        moveSnake("L");
        moveSnake("D");
        moveSnake("D");
        return !gameOver && score == 20;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        if (!headlessMode) {
            repaint();
        }
    }

    private void drawGameOver(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * 10 - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * 10 / 2);
    }

    private void repaint() {
        // This method should be called in a graphical environment
        if (!headlessMode) {
            JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(this);
            frame.repaint();
        }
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

    private static class Board extends JPanel {
        private final SnakeGame game;

        public Board(SnakeGame game) {
            this.game = game;
            setBackground(Color.BLACK);
            setPreferredSize(new Dimension(BOARD_WIDTH * 10, BOARD_HEIGHT * 10));
            setFocusable(true);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            game.renderGame(g);
        }
    }
}