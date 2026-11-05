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
    private static final int SCALE = 20;
    private static final int DELAY = 150;

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private int score = 0;
    private boolean gameOver = false;
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private char direction = 'R';
    private Timer timer;
    private final Random random = new Random();
    private boolean headlessMode = false;

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame();
        game.headlessMode = args.length > 0 && args[0].equals("headless");
        game.startGame();
    }

    public void startGame() {
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        placeFood();
        if (!headlessMode) {
            JFrame frame = new JFrame("Snake Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());
            frame.addKeyListener(new TAdapter());
            frame.add(this);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        }
        timer = new Timer(DELAY, this);
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
            checkCollision();
        } else {
            timer.stop();
            if (!headlessMode) {
                JOptionPane.showMessageDialog(this, "Game Over! Your Score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
            }
        }
        if (!headlessMode) {
            repaint();
        }
    }

    public void updateGame() {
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

        if (head.equals(food)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }

        snake.add(0, head);
    }

    public void renderGame() {
        // This method is called implicitly by the paintComponent method in non-headless mode
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    private void draw(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.RED);
            g.fillRect(food.x * SCALE, food.y * SCALE, SCALE, SCALE);

            for (Point point : snake) {
                g.setColor(Color.GREEN);
                g.fillRect(point.x * SCALE, point.y * SCALE, SCALE, SCALE);
            }

            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (BOARD_WIDTH * SCALE - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        } else {
            gameOverMessage(g);
        }
    }

    private void gameOverMessage(Graphics g) {
        String msg = "Game Over";
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString(msg, (BOARD_WIDTH * SCALE - metrics.stringWidth(msg)) / 2, BOARD_HEIGHT * SCALE / 2);

        msg = "Score: " + score;
        g.setFont(new Font("Arial", Font.BOLD, 20));
        metrics = getFontMetrics(g.getFont());
        g.drawString(msg, (BOARD_WIDTH * SCALE - metrics.stringWidth(msg)) / 2, BOARD_HEIGHT * SCALE / 2 + g.getFont().getSize());
    }

    public void checkCollision() {
        Point head = snake.get(0);

        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
        }

        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
            }
        }
    }

    public void moveSnake(String direction) {
        this.direction = direction.charAt(0);
    }

    public void placeFood() {
        int x, y;
        do {
            x = random.nextInt(BOARD_WIDTH);
            y = random.nextInt(BOARD_HEIGHT);
        } while (snake.contains(new Point(x, y)));
        food = new Point(x, y);
    }

    public boolean selfTest() {
        // Basic self-test to ensure the game can start and handle a simple move
        startGame();
        moveSnake("R");
        updateGame();
        return !gameOver;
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