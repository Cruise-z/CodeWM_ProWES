import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Random;

public class SnakeGame extends JPanel implements ActionListener {
    private static final int BOARD_WIDTH = 30;
    private static final int BOARD_HEIGHT = 30;
    private static final int DELAY = 150;
    private static final int FOOD = 0;
    private static final int EMPTY = 1;
    private static final int SNAKE = 2;
    private static final int LEFT = 0;
    private static final int RIGHT = 1;
    private static final int UP = 2;
    private static final int DOWN = 3;

    private int[][] gameBoard;
    private int score;
    private boolean gameOver;
    private Timer timer;
    private int snakeDirection;
    private int snakeLength;
    private Point[] snakePoints;
    private Point foodPoint;
    private Random random;

    public SnakeGame() {
        initGame();
    }

    private void initGame() {
        gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
        score = 0;
        gameOver = false;
        snakeDirection = RIGHT;
        snakeLength = 3;
        snakePoints = new Point[BOARD_WIDTH * BOARD_HEIGHT];
        random = new Random();

        setPreferredSize(new Dimension(BOARD_WIDTH * 10, BOARD_HEIGHT * 10));
        setBackground(Color.black);
        setFocusable(true);

        addKeyListener(new TAdapter());
        initSnake();
        placeFood();
        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void initSnake() {
        for (int i = 0; i < snakeLength; i++) {
            snakePoints[i] = new Point(BOARD_WIDTH / 2 - i, BOARD_HEIGHT / 2);
            gameBoard[snakePoints[i].x][snakePoints[i].y] = SNAKE;
        }
    }

    private void placeFood() {
        int x, y;
        do {
            x = random.nextInt(BOARD_WIDTH);
            y = random.nextInt(BOARD_HEIGHT);
        } while (gameBoard[x][y] != EMPTY);

        foodPoint = new Point(x, y);
        gameBoard[x][y] = FOOD;
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    private void draw(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.red);
            g.fillRect(foodPoint.x * 10, foodPoint.y * 10, 10, 10);

            for (int i = 0; i < snakeLength; i++) {
                if (i == 0) {
                    g.setColor(Color.green);
                } else {
                    g.setColor(new Color(45, 180, 0));
                }
                g.fillRect(snakePoints[i].x * 10, snakePoints[i].y * 10, 10, 10);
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

        g.setColor(Color.white);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * 10 - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * 10 / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
            checkCollision();
        }
        repaint();
    }

    private void updateGame() {
        for (int i = snakeLength; i > 0; i--) {
            snakePoints[i] = snakePoints[(i - 1)];
        }

        switch (snakeDirection) {
            case LEFT:
                snakePoints[0].x--;
                break;
            case RIGHT:
                snakePoints[0].x++;
                break;
            case UP:
                snakePoints[0].y--;
                break;
            case DOWN:
                snakePoints[0].y++;
                break;
        }

        if (snakePoints[0].equals(foodPoint)) {
            snakeLength++;
            score++;
            placeFood();
        }

        for (int i = 1; i < snakeLength; i++) {
            gameBoard[snakePoints[i].x][snakePoints[i].y] = SNAKE;
        }
        gameBoard[snakePoints[0].x][snakePoints[0].y] = SNAKE;
        gameBoard[foodPoint.x][foodPoint.y] = FOOD;
    }

    private void checkCollision() {
        for (int z = snakeLength; z > 0; z--) {
            if ((z > 4) && (snakePoints[0].equals(snakePoints[z]))) {
                gameOver = true;
            }
        }

        if (snakePoints[0].y >= BOARD_HEIGHT || snakePoints[0].y < 0 ||
            snakePoints[0].x >= BOARD_WIDTH || snakePoints[0].x < 0) {
            gameOver = true;
        }

        if (gameOver) {
            timer.stop();
        }
    }

    private void moveSnake(String direction) {
        switch (direction) {
            case "LEFT":
                if (snakeDirection != RIGHT) {
                    snakeDirection = LEFT;
                }
                break;
            case "RIGHT":
                if (snakeDirection != LEFT) {
                    snakeDirection = RIGHT;
                }
                break;
            case "UP":
                if (snakeDirection != DOWN) {
                    snakeDirection = UP;
                }
                break;
            case "DOWN":
                if (snakeDirection != UP) {
                    snakeDirection = DOWN;
                }
                break;
        }
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT)) {
                moveSnake("LEFT");
            }

            if ((key == KeyEvent.VK_RIGHT)) {
                moveSnake("RIGHT");
            }

            if ((key == KeyEvent.VK_UP)) {
                moveSnake("UP");
            }

            if ((key == KeyEvent.VK_DOWN)) {
                moveSnake("DOWN");
            }
        }
    }

    public void startGame() {
        initGame();
    }

    public void renderGame() {
        repaint();
    }

    public void updateGame() {
        // Update game state is handled within actionPerformed
    }

    public void checkCollision() {
        // Collision checking is handled within actionPerformed
    }

    public void moveSnake(String direction) {
        // Move snake is handled within TAdapter
    }

    public void placeFood() {
        // Food placement is handled within updateGame
    }

    public boolean selfTest() {
        // Simple self-test to ensure basic functionality
        initGame();
        moveSnake("RIGHT");
        updateGame();
        return !gameOver && snakeLength == 4;
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame game = new SnakeGame();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        game.startGame();
    }
}