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
    private static final int DOT_SIZE = 10;
    private static final int ALL_DOTS = 900;
    private static final int RAND_POS = 29;
    private static final int DELAY = 140;

    private final int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private int score;
    private boolean gameOver;
    private char direction;
    private Timer timer;
    private boolean inGraphicsMode;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SnakeGame game = new SnakeGame();
            game.mainMenu();
        });
    }

    public void startGame() {
        snake.clear();
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        direction = 'R';
        score = 0;
        gameOver = false;
        placeFood();

        if (inGraphicsMode) {
            JFrame frame = new JFrame("Snake Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.getContentPane().add(this);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            addKeyListener(new TAdapter());
            setFocusable(true);
        }

        timer = new Timer(DELAY, e -> updateGame());
        timer.start();
    }

    public void updateGame() {
        if (!gameOver) {
            checkCollision();
            moveSnake(String.valueOf(direction));
            if (snake.get(0).equals(food)) {
                score++;
                placeFood();
            }
            if (inGraphicsMode) {
                repaint();
            }
        } else {
            timer.stop();
        }
    }

    public void renderGame() {
        // This method is called implicitly by repaint() in graphics mode
        Graphics g = getGraphics();
        draw(g);
        Toolkit.getDefaultToolkit().sync();
        g.dispose();
    }

    private void draw(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.red);
            g.fillRect(food.x * DOT_SIZE, food.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);

            for (Point point : snake) {
                g.setColor(Color.green);
                g.fillRect(point.x * DOT_SIZE, point.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);
            }

            g.setColor(Color.black);
            g.setFont(new Font("Helvetica", Font.BOLD, 24));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (BOARD_WIDTH * DOT_SIZE - metrics.stringWidth("Score: " + score)) / 2, DOT_SIZE);
        } else {
            gameOverMessage(g);
        }
    }

    private void gameOverMessage(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.white);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * DOT_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * DOT_SIZE / 2);
    }

    public void checkCollision() {
        // Check for head collision with body
        for (int i = snake.size() - 1; i > 0; i--) {
            if (snake.get(i).equals(snake.get(0))) {
                gameOver = true;
                break;
            }
        }

        // Check for head collision with walls
        if (snake.get(0).x >= BOARD_WIDTH || snake.get(0).x < 0 ||
            snake.get(0).y >= BOARD_HEIGHT || snake.get(0).y < 0) {
            gameOver = true;
        }
    }

    public void moveSnake(String direction) {
        Point head = snake.get(0);
        Point newHead = new Point(head.x, head.y);

        switch (direction) {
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
        Random rand = new Random();
        int x = ((rand.nextInt(RAND_POS) * DOT_SIZE) / DOT_SIZE) * DOT_SIZE;
        int y = ((rand.nextInt(RAND_POS) * DOT_SIZE) / DOT_SIZE) * DOT_SIZE;
        food = new Point(x / DOT_SIZE, y / DOT_SIZE);

        // Ensure food is not placed on the snake
        while (snake.contains(food)) {
            x = ((rand.nextInt(RAND_POS) * DOT_SIZE) / DOT_SIZE) * DOT_SIZE;
            y = ((rand.nextInt(RAND_POS) * DOT_SIZE) / DOT_SIZE) * DOT_SIZE;
            food = new Point(x / DOT_SIZE, y / DOT_SIZE);
        }
    }

    public boolean selfTest() {
        // Simple test to ensure basic game mechanics work
        startGame();
        moveSnake("R");
        moveSnake("R");
        moveSnake("D");
        moveSnake("D");
        moveSnake("L");
        moveSnake("L");
        moveSnake("U");
        moveSnake("U");

        // Check if snake has moved correctly
        if (snake.size() != 1) {
            return false;
        }

        // Place food at a known location
        food = new Point(1, 1);
        moveSnake("R");
        moveSnake("D");

        // Check if snake has eaten the food
        if (score != 1 || snake.size() != 2) {
            return false;
        }

        // Check collision detection
        moveSnake("L");
        if (!gameOver) {
            return false;
        }

        return true;
    }

    private void mainMenu() {
        String[] options = {"Play", "Headless Test"};
        int choice = JOptionPane.showOptionDialog(null,
                "Choose an option",
                "Snake Game",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                options,
                options[0]);

        switch (choice) {
            case 0:
                inGraphicsMode = true;
                startGame();
                break;
            case 1:
                inGraphicsMode = false;
                if (selfTest()) {
                    JOptionPane.showMessageDialog(null, "Self-test passed!");
                } else {
                    JOptionPane.showMessageDialog(null, "Self-test failed!");
                }
                break;
            default:
                System.exit(0);
        }
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE);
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
}