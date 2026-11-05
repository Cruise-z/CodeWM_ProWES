import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SnakeGame extends JPanel implements ActionListener {
    private static final int BOARD_WIDTH = 30;
    private static final int BOARD_HEIGHT = 30;
    private static final int DOT_SIZE = 10;
    private static final int ALL_DOTS = 900;
    private static final int RAND_POS = 29;
    private static final int DELAY = 140;

    private final int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private final List<Point> snake = new ArrayList<>();
    private int foodX;
    private int foodY;
    private int score;
    private boolean gameOver;
    private boolean inGame;
    private Timer timer;
    private int direction;

    public SnakeGame() {
        initGame();
    }

    private void initGame() {
        addKeyListener(new TAdapter());
        setBackground(Color.black);
        setFocusable(true);

        snake.clear();
        score = 0;
        gameOver = false;
        inGame = true;
        direction = KeyEvent.VK_RIGHT;

        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        placeFood();

        timer = new Timer(DELAY, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        doDrawing(g);
    }

    private void doDrawing(Graphics g) {
        if (inGame) {
            g.setColor(Color.red);
            g.fillOval(foodX * DOT_SIZE, foodY * DOT_SIZE, DOT_SIZE, DOT_SIZE);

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

    private void checkCollision() {
        for (int z = snake.size() - 1; z > 0; z--) {
            if (z > 4 && snake.get(0).equals(snake.get(z))) {
                inGame = false;
            }
        }

        if (snake.get(0).x >= BOARD_WIDTH || snake.get(0).x < 0 ||
            snake.get(0).y >= BOARD_HEIGHT || snake.get(0).y < 0) {
            inGame = false;
        }

        if (!inGame) {
            timer.stop();
            gameOver = true;
        }
    }

    private void moveSnake(String direction) {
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

    private void placeFood() {
        Random rand = new Random();
        foodX = rand.nextInt(RAND_POS);
        foodY = rand.nextInt(RAND_POS);

        for (Point point : snake) {
            if (point.x == foodX && point.y == foodY) {
                placeFood();
            }
        }
    }

    private void updateGame() {
        checkCollision();
        checkFoodCollision();
        moveSnake();
    }

    private void checkFoodCollision() {
        if (snake.get(0).x == foodX && snake.get(0).y == foodY) {
            score++;
            placeFood();
        }
    }

    private void moveSnake() {
        Point head = snake.get(0);
        Point nextHead = new Point(head.x, head.y);

        switch (direction) {
            case KeyEvent.VK_UP:
                nextHead.y--;
                break;
            case KeyEvent.VK_DOWN:
                nextHead.y++;
                break;
            case KeyEvent.VK_LEFT:
                nextHead.x--;
                break;
            case KeyEvent.VK_RIGHT:
                nextHead.x++;
                break;
        }

        snake.add(0, nextHead);
        if (snake.size() > score + 1) {
            snake.remove(snake.size() - 1);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (inGame) {
            updateGame();
        }
        repaint();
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

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame game = new SnakeGame();

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().add(game);
        frame.setSize(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Headless mode test
        if (System.getProperty("headless").equals("true")) {
            System.out.println("Running in headless mode...");
            game.selfTest();
        }
    }

    public void startGame() {
        initGame();
    }

    public void updateGame() {
        checkCollision();
        checkFoodCollision();
        moveSnake();
    }

    public void renderGame() {
        repaint();
    }

    public void checkCollision() {
        checkCollision();
    }

    public void moveSnake(String direction) {
        moveSnake(direction);
    }

    public void placeFood() {
        placeFood();
    }

    public boolean selfTest() {
        // Simple self-test to ensure the game logic is correct
        initGame();
        moveSnake("RIGHT");
        moveSnake("DOWN");
        moveSnake("LEFT");
        moveSnake("UP");
        return !gameOver && score == 0;
    }
}