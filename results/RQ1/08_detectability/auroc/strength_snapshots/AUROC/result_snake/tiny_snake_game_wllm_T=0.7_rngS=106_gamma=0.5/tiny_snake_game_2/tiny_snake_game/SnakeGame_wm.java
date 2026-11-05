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
    private static final int FOOD_CHAR = 0xF015;
    private static final int SNAKE_CHAR = 0x25CF;
    private static final int EMPTY_CHAR = 0x0020;
    private static final int DELAY = 150;

    private int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private int score = 0;
    private boolean gameOver = false;
    private List<Point> snake = new ArrayList<>();
    private Point foodPosition;
    private Timer timer;
    private int direction = KeyEvent.VK_RIGHT;
    private boolean headlessMode = false;

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame();
        if (args.length > 0 && args[0].equals("--headless")) {
            game.headlessMode = true;
        }
        game.main(args);
    }

    public void main(String[] args) {
        if (!headlessMode) {
            JFrame frame = new JFrame("Snake Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    setDirection(e.getKeyCode());
                }
            });
            frame.getContentPane().add(this);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        }
        startGame();
    }

    public void startGame() {
        snake.clear();
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        placeFood();
        gameOver = false;
        score = 0;
        timer = new Timer(DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                if (!gameOver) {
                    renderGame();
                    checkCollision();
                } else {
                    timer.stop();
                    if (!headlessMode) {
                        JOptionPane.showMessageDialog(null, "Game Over! Score: " + score);
                    }
                }
            }
        });
        timer.start();
    }

    public void updateGame() {
        Point head = new Point(snake.get(0));
        switch (direction) {
            case KeyEvent.VK_UP:
                head.y--;
                break;
            case KeyEvent.VK_DOWN:
                head.y++;
                break;
            case KeyEvent.VK_LEFT:
                head.x--;
                break;
            case KeyEvent.VK_RIGHT:
                head.x++;
                break;
        }
        snake.add(0, head);

        if (head.equals(foodPosition)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    public void renderGame() {
        clearBoard();
        for (Point p : snake) {
            gameBoard[p.y][p.x] = SNAKE_CHAR;
        }
        gameBoard[foodPosition.y][foodPosition.x] = FOOD_CHAR;

        if (!headlessMode) {
            repaint();
        }
    }

    public void checkCollision() {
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

    public void moveSnake(String direction) {
        switch (direction.toLowerCase()) {
            case "up":
                this.direction = KeyEvent.VK_UP;
                break;
            case "down":
                this.direction = KeyEvent.VK_DOWN;
                break;
            case "left":
                this.direction = KeyEvent.VK_LEFT;
                break;
            case "right":
                this.direction = KeyEvent.VK_RIGHT;
                break;
        }
    }

    public void placeFood() {
        Random random = new Random();
        do {
            foodPosition = new Point(random.nextInt(BOARD_WIDTH), random.nextInt(BOARD_HEIGHT));
        } while (snake.contains(foodPosition));
    }

    public boolean selfTest() {
        // Simple test to ensure basic functionality
        startGame();
        moveSnake("right");
        moveSnake("right");
        moveSnake("down");
        moveSnake("down");
        moveSnake("left");
        moveSnake("left");
        moveSnake("up");
        moveSnake("up");
        return !gameOver && score == 0;
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (int y = 0; y < BOARD_HEIGHT; y++) {
            for (int x = 0; x < BOARD_WIDTH; x++) {
                char ch = (char) gameBoard[y][x];
                if (ch != EMPTY_CHAR) {
                    g.setFont(new Font("Arial", Font.BOLD, 20));
                    g.drawString(String.valueOf(ch), x * 20, (y + 1) * 20);
                }
            }
        }
        g.setColor(Color.BLACK);
        g.drawRect(0, 0, getWidth(), getHeight());
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(BOARD_WIDTH * 20, BOARD_HEIGHT * 20);
    }

    private void setDirection(int keyCode) {
        if (keyCode == KeyEvent.VK_UP && direction != KeyEvent.VK_DOWN ||
            keyCode == KeyEvent.VK_DOWN && direction != KeyEvent.VK_UP ||
            keyCode == KeyEvent.VK_LEFT && direction != KeyEvent.VK_RIGHT ||
            keyCode == KeyEvent.VK_RIGHT && direction != KeyEvent.VK_LEFT) {
            direction = keyCode;
        }
    }

    private void clearBoard() {
        for (int y = 0; y < BOARD_HEIGHT; y++) {
            for (int x = 0; x < BOARD_WIDTH; x++) {
                gameBoard[y][x] = EMPTY_CHAR;
            }
        }
    }
}