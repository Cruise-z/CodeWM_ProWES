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
    private boolean inGame;
    private Timer timer;
    private int direction;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame();
            frame.add(game);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            game.initGame();
        });
    }

    public void startGame() {
        snake.clear();
        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        direction = KeyEvent.VK_RIGHT;
        score = 0;
        gameOver = false;
        inGame = true;
        placeFood();
        timer.start();
    }

    public void initGame() {
        addKeyListener(new TAdapter());
        setBackground(Color.black);
        setFocusable(true);
        timer = new Timer(DELAY, new GameCycle());
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        doDrawing(g);
    }

    private void doDrawing(Graphics g) {
        if (inGame) {
            g.setColor(Color.red);
            g.fillRect(food.x * DOT_SIZE, food.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);

            for (Point point : snake) {
                g.setColor(Color.green);
                g.fillRect(point.x * DOT_SIZE, point.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);
            }

            Toolkit.getDefaultToolkit().sync();
        } else {
            gameOver(g);
        }
    }

    private void gameOver(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.white);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * DOT_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * DOT_SIZE / 2);
    }

    public void checkCollision() {
        for (int z = snake.size() - 1; z > 0; z--) {
            if ((z > 4) && (snake.get(0).x == snake.get(z).x) && (snake.get(0).y == snake.get(z).y)) {
                inGame = false;
            }
        }

        if (snake.get(0).y >= BOARD_HEIGHT) {
            inGame = false;
        }

        if (snake.get(0).y < 0) {
            inGame = false;
        }

        if (snake.get(0).x >= BOARD_WIDTH) {
            inGame = false;
        }

        if (snake.get(0).x < 0) {
            inGame = false;
        }

        if (!inGame) {
            timer.stop();
            gameOver = true;
        }
    }

    public void moveSnake(String direction) {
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

    public void placeFood() {
        Random random = new Random();
        int randX = random.nextInt(RAND_POS);
        int randY = random.nextInt(RAND_POS);
        food = new Point(randX, randY);
    }

    public void updateGame() {
        checkCollision();

        if (!inGame) {
            return;
        }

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

        if (head.equals(food)) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }

        snake.add(0, head);
    }

    public void renderGame() {
        repaint();
    }

    public boolean selfTest() {
        // Simple self-test to ensure basic functionality
        startGame();
        moveSnake("RIGHT");
        updateGame();
        moveSnake("DOWN");
        updateGame();
        moveSnake("LEFT");
        updateGame();
        moveSnake("UP");
        updateGame();

        return !gameOver && score == 0;
    }

    private class TAdapter extends KeyAdapter {

        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) || (key == KeyEvent.VK_A)) {
                moveSnake("LEFT");
            }

            if ((key == KeyEvent.VK_RIGHT) || (key == KeyEvent.VK_D)) {
                moveSnake("RIGHT");
            }

            if ((key == KeyEvent.VK_UP) || (key == KeyEvent.VK_W)) {
                moveSnake("UP");
            }

            if ((key == KeyEvent.VK_DOWN) || (key == KeyEvent.VK_S)) {
                moveSnake("DOWN");
            }
        }
    }

    private class GameCycle implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            if (inGame) {
                updateGame();
            }

            renderGame();
        }
    }
}