import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Random;

public class SnakeGame {
    private static final int BOARD_WIDTH = 30;
    private static final int BOARD_HEIGHT = 20;
    private static final int DELAY = 150;
    private static final int FOOD_SYMBOL = 1;
    private static final int SNAKE_SYMBOL = 2;

    private int[][] gameBoard;
    private int snakeLength;
    private int[] snakeX;
    private int[] snakeY;
    private int foodX;
    private int foodY;
    private int score;
    private boolean gameOver;
    private char direction;
    private Timer timer;
    private Random random;

    public SnakeGame() {
        this.gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
        this.snakeX = new int[BOARD_HEIGHT * BOARD_WIDTH];
        this.snakeY = new int[BOARD_HEIGHT * BOARD_WIDTH];
        this.random = new Random();
        this.direction = 'R';
        this.score = 0;
        this.snakeLength = 3;
        initGame();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame();
            frame.add(game);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            game.startGame();
        });
    }

    public void startGame() {
        initGame();
        addKeyListener(new TAdapter());
        setFocusable(true);
        timer = new Timer(DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                renderGame();
            }
        });
        timer.start();
    }

    private void updateGame() {
        if (!gameOver) {
            moveSnake(direction);
            checkCollision();
        }
    }

    private void renderGame() {
        repaint();
    }

    private void checkCollision() {
        // Check if snake hits itself
        for (int i = snakeLength; i > 0; i--) {
            if ((snakeX[0] == snakeX[i]) && (snakeY[0] == snakeY[i])) {
                gameOver = true;
            }
        }
        // Check if snake hits the wall
        if (snakeX[0] >= BOARD_WIDTH || snakeX[0] < 0 || snakeY[0] >= BOARD_HEIGHT || snakeY[0] < 0) {
            gameOver = true;
        }
        // Check if snake eats food
        if ((snakeX[0] == foodX) && (snakeY[0] == foodY)) {
            snakeLength++;
            score++;
            placeFood();
        }
    }

    private void moveSnake(char direction) {
        for (int i = snakeLength; i > 0; i--) {
            snakeX[i] = snakeX[(i - 1)];
            snakeY[i] = snakeY[(i - 1)];
        }
        switch (direction) {
            case 'U':
                snakeY[0]--;
                break;
            case 'D':
                snakeY[0]++;
                break;
            case 'L':
                snakeX[0]--;
                break;
            case 'R':
                snakeX[0]++;
                break;
        }
    }

    private void placeFood() {
        int nextX = random.nextInt(BOARD_WIDTH);
        int nextY = random.nextInt(BOARD_HEIGHT);

        for (int i = snakeLength; i > 0; i--) {
            if ((nextX == snakeX[i]) && (nextY == snakeY[i])) {
                placeFood();
                return;
            }
        }
        foodX = nextX;
        foodY = nextY;
    }

    private void initGame() {
        for (int i = 0; i < snakeLength; i++) {
            snakeX[i] = 5 - i;
            snakeY[i] = 5;
        }
        placeFood();
        gameOver = false;
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    private void draw(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.red);
            g.fillRect(foodX * 10, foodY * 10, 10, 10);

            for (int z = 0; z < snakeLength; z++) {
                if (z == 0) {
                    g.setColor(Color.green);
                } else {
                    g.setColor(new Color(45, 180, 0));
                }
                g.fillRect(snakeX[z] * 10, snakeY[z] * 10, 10, 10);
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
        g.drawString(msg, (BOARD_WIDTH * 10 - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * 10 / 2);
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

    public boolean selfTest() {
        // Basic self-test: Check if the snake can move and grow
        initGame();
        moveSnake('R');
        if (snakeX[0] == 6) {
            placeFood();
            snakeX[0] = foodX;
            snakeY[0] = foodY;
            updateGame();
            return snakeLength == 4;
        }
        return false;
    }
}