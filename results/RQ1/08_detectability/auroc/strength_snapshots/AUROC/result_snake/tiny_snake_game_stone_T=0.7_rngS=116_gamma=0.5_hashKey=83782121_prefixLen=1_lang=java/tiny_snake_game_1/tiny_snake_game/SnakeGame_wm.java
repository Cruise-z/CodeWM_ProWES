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
    private static final int DELAY = 150;
    private static final int FOOD_SIZE = 1;
    private static final int SNAKE_SIZE = 1;

    private int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private int score = 0;
    private boolean gameOver = false;
    private List<Point> snake = new ArrayList<>();
    private Point food;
    private Timer timer;
    private String direction = "RIGHT";
    private boolean running = false;
    private boolean headlessMode = false;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SnakeGame game = new SnakeGame();
            game.mainMenu(args);
        });
    }

    private void mainMenu(String[] args) {
        if (args.length > 0 && args[0].equals("--headless")) {
            headlessMode = true;
            selfTest();
        } else {
            startGame();
        }
    }

    public void startGame() {
        snake.clear();
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        placeFood();
        running = true;
        gameOver = false;
        score = 0;
        direction = "RIGHT";

        if (!headlessMode) {
            JFrame frame = new JFrame("Snake Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());
            frame.addKeyListener(new TAdapter());
            frame.add(new BoardPanel(), BorderLayout.CENTER);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            timer = new Timer(DELAY, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    updateGame();
                    renderGame();
                    checkCollision();
                }
            });
            timer.start();
        }
    }

    public void updateGame() {
        if (!running) return;

        Point head = new Point(snake.get(0));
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

        if (head.equals(food)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }

        snake.add(0, head);
    }

    public void renderGame() {
        if (headlessMode) return;

        repaint();
    }

    public void checkCollision() {
        Point head = snake.get(0);

        // Check boundaries
        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
            running = false;
        }

        // Check snake collision with itself
        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
                running = false;
            }
        }

        if (gameOver) {
            timer.stop();
        }
    }

    public void moveSnake(String direction) {
        this.direction = direction;
    }

    public void placeFood() {
        Random random = new Random();
        Point newFood;
        do {
            newFood = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        } while (snake.contains(newFood));
        food = newFood;
    }

    public boolean selfTest() {
        // Simple test to ensure basic game mechanics work
        startGame();
        moveSnake("RIGHT");
        updateGame();
        if (snake.get(0).x != 1 || snake.size() != 1) return false;

        moveSnake("DOWN");
        updateGame();
        if (snake.get(0).y != 1 || snake.size() != 1) return false;

        food = new Point(1, 1);
        updateGame();
        if (score != 1 || snake.size() != 2) return false;

        moveSnake("LEFT");
        updateGame();
        if (gameOver || score != 1 || snake.size() != 1) return false;

        System.out.println("Self-test passed.");
        return true;
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (!direction.equals("RIGHT"))) {
                direction = "LEFT";
            }

            if ((key == KeyEvent.VK_RIGHT) && (!direction.equals("LEFT"))) {
                direction = "RIGHT";
            }

            if ((key == KeyEvent.VK_UP) && (!direction.equals("DOWN"))) {
                direction = "UP";
            }

            if ((key == KeyEvent.VK_DOWN) && (!direction.equals("UP"))) {
                direction = "DOWN";
            }
        }
    }

    private class BoardPanel extends JPanel {
        public BoardPanel() {
            setBackground(Color.black);
            setPreferredSize(new Dimension(BOARD_WIDTH * SNAKE_SIZE, BOARD_HEIGHT * SNAKE_SIZE));
            setFocusable(true);
            requestFocus();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            draw(g);
        }

        private void draw(Graphics g) {
            if (gameOver) {
                gameOverMessage(g);
            } else {
                drawFood(g);
                drawSnake(g);
                drawScore(g);
            }
        }

        private void drawFood(Graphics g) {
            if (food != null) {
                g.setColor(Color.red);
                g.fillRect(food.x * SNAKE_SIZE, food.y * SNAKE_SIZE, SNAKE_SIZE, SNAKE_SIZE);
            }
        }

        private void drawSnake(Graphics g) {
            g.setColor(Color.green);
            for (Point point : snake) {
                g.fillRect(point.x * SNAKE_SIZE, point.y * SNAKE_SIZE, SNAKE_SIZE, SNAKE_SIZE);
            }
        }

        private void drawScore(Graphics g) {
            String msg = "Score: " + score;
            Font small = new Font("Helvetica", Font.BOLD, 14);
            FontMetrics metr = getFontMetrics(small);

            g.setColor(Color.white);
            g.setFont(small);
            g.drawString(msg, (BOARD_WIDTH * SNAKE_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * SNAKE_SIZE - 10);
        }

        private void gameOverMessage(Graphics g) {
            String msg = "Game Over";
            Font small = new Font("Helvetica", Font.BOLD, 14);
            FontMetrics metr = getFontMetrics(small);

            g.setColor(Color.white);
            g.setFont(small);
            g.drawString(msg, (BOARD_WIDTH * SNAKE_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * SNAKE_SIZE / 2);
        }
    }
}