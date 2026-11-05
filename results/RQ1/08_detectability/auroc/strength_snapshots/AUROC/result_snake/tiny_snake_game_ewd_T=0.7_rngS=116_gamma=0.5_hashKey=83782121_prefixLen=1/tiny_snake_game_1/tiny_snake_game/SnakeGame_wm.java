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

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private int score = 0;
    private boolean gameOver = false;
    private char direction = 'R'; // R (Right), L (Left), U (Up), D (Down)
    private Timer timer;
    private Random random;
    private boolean headlessMode = false;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SnakeGame game = new SnakeGame();
            game.mainMenu();
        });
    }

    private void mainMenu() {
        String[] options = {"Start Game", "Headless Mode"};
        int choice = JOptionPane.showOptionDialog(null,
                "Choose an option:",
                "Snake Game",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                options,
                options[0]);

        if (choice == 0) {
            startGame(false);
        } else if (choice == 1) {
            startGame(true);
        }
    }

    private void startGame(boolean headless) {
        this.headlessMode = headless;
        snake.clear();
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        score = 0;
        gameOver = false;
        direction = 'R';
        random = new Random();

        placeFood();
        if (!headlessMode) {
            JFrame frame = new JFrame("Snake Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.getContentPane().add(new GamePanel());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        }
        timer = new Timer(DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                renderGame();
                checkCollision();
                if (gameOver) {
                    timer.stop();
                    if (!headlessMode) {
                        JOptionPane.showMessageDialog(null, "Game Over! Your score: " + score);
                    }
                }
            }
        });
        timer.start();
    }

    private void updateGame() {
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

    private void renderGame() {
        if (headlessMode) {
            return;
        }

        repaint();
    }

    private void checkCollision() {
        Point head = snake.get(0);

        if (head.x < 0 || head.x >= BOARD_WIDTH || head.y < 0 || head.y >= BOARD_HEIGHT) {
            gameOver = true;
            return;
        }

        for (int i = 1; i < snake.size(); i++) {
            if (head.equals(snake.get(i))) {
                gameOver = true;
                return;
            }
        }
    }

    private void moveSnake(String direction) {
        this.direction = direction.charAt(0);
    }

    private void placeFood() {
        food = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        while (snake.contains(food)) {
            food = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        }
    }

    private boolean selfTest() {
        // Simple test to ensure the game mechanics work
        startGame(true);
        moveSnake("R");
        updateGame();
        if (snake.get(0).x != 1 || snake.size() != 1) {
            return false;
        }
        moveSnake("D");
        updateGame();
        if (snake.get(0).y != 1 || snake.size() != 1) {
            return false;
        }
        placeFood();
        if (food == null) {
            return false;
        }
        return true;
    }

    private class GamePanel extends JPanel implements ActionListener {
        public GamePanel() {
            setPreferredSize(new Dimension(BOARD_WIDTH * SNAKE_SIZE * 10, BOARD_HEIGHT * SNAKE_SIZE * 10));
            setBackground(Color.BLACK);
            setFocusable(true);
            addKeyListener(new TAdapter());
            timer = new Timer(DELAY, this);
            timer.start();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            doDrawing(g);
        }

        private void doDrawing(Graphics g) {
            if (!gameOver) {
                g.setColor(Color.RED);
                g.fillRect(food.x * SNAKE_SIZE * 10, food.y * SNAKE_SIZE * 10, FOOD_SIZE * 10, FOOD_SIZE * 10);

                for (Point point : snake) {
                    g.setColor(Color.GREEN);
                    g.fillRect(point.x * SNAKE_SIZE * 10, point.y * SNAKE_SIZE * 10, SNAKE_SIZE * 10, SNAKE_SIZE * 10);
                }

                Toolkit.getDefaultToolkit().sync();
            } else {
                gameOverMessage(g);
            }
        }

        private void gameOverMessage(Graphics g) {
            String msg = "Game Over";
            Font small = new Font("Helvetica", Font.BOLD, 14);
            FontMetrics metr = getFontMetrics(small);

            g.setColor(Color.WHITE);
            g.setFont(small);
            g.drawString(msg, (BOARD_WIDTH * SNAKE_SIZE * 10 - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * SNAKE_SIZE * 10 / 2);
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (!gameOver) {
                updateGame();
                checkCollision();
            }

            repaint();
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
}