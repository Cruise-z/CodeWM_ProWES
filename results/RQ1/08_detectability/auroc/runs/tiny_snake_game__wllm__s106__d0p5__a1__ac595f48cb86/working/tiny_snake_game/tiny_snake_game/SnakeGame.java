
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class SnakeGame implements ActionListener {
    private static final int BOARD_WIDTH = 30;
    private static final int BOARD_HEIGHT = 30;
    private static final int SCALE = 20;
    private static final int INITIAL_SNAKE_LENGTH = 3;
    private static final int DELAY = 150;

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private final Timer timer = new Timer(DELAY, this);
    private final int[] snakeX = new int[BOARD_WIDTH * BOARD_HEIGHT];
    private final int[] snakeY = new int[BOARD_HEIGHT * BOARD_WIDTH];
    private int snakeLength = INITIAL_SNAKE_LENGTH;
    private int foodX;
    private int foodY;
    private int score;
    private boolean gameOver;
    private char direction = 'R';
    private boolean running;
    private final JFrame frame = new JFrame("Snake Game");
    private final JPanel panel = new JPanel();
    private final JLabel scoreLabel = new JLabel("Score: 0");

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame();
        game.startGame();
    }

    public void startGame() {
        initializeGame();
        addKeyListener(new MyKeyAdapter());
        setFocusable(true);
        requestFocusInWindow();
        timer.start();
    }

    private void initializeGame() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(BOARD_WIDTH * SCALE, BOARD_HEIGHT * SCALE);
        frame.setLayout(new BorderLayout());
        frame.add(panel, BorderLayout.CENTER);
        frame.add(scoreLabel, BorderLayout.NORTH);
        frame.setVisible(true);

        running = true;
        gameOver = false;
        score = 0;
        direction = 'R';

        snakeX[0] = BOARD_WIDTH / 2 * SCALE;
        snakeY[0] = BOARD_HEIGHT / 2 * SCALE;

        for (int i = 1; i < INITIAL_SNAKE_LENGTH; i++) {
            snakeX[i] = snakeX[0] - i * SCALE;
            snakeY[i] = snakeY[0];
        }

        placeFood();
    }

    public void updateGame() {
        if (!running) {
            return;
        }

        moveSnake(direction);
        checkCollision();

        if (snakeX[0] == foodX && snakeY[0] == foodY) {
            snakeLength++;
            score += 10;
            scoreLabel.setText("Score: " + score);
            placeFood();
        }
    }

    public void renderGame() {
        Graphics g = panel.getGraphics();
        drawGameBoard(g);
        drawSnake(g);
        drawFood(g);
        g.dispose();
    }

    private void drawGameBoard(Graphics g) {
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, BOARD_WIDTH * SCALE, BOARD_HEIGHT * SCALE);
    }

    private void drawSnake(Graphics g) {
        for (int i = 0; i < snakeLength; i++) {
            if (i == 0) {
                g.setColor(Color.GREEN);
            } else {
                g.setColor(new Color(45, 180, 0));
            }
            g.fillRect(snakeX[i], snakeY[i], SCALE, SCALE);
        }
    }

    private void drawFood(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(foodX, foodY, SCALE, SCALE);
    }

    public void checkCollision() {
        // Check for collision with the wall
        if (snakeX[0] < 0 || snakeX[0] >= BOARD_WIDTH * SCALE || snakeY[0] < 0 || snakeY[0] >= BOARD_HEIGHT * SCALE) {
            running = false;
        }

        // Check for collision with the body
        for (int i = snakeLength; i > 0; i--) {
            if (snakeX[0] == snakeX[i] && snakeY[0] == snakeY[i]) {
                running = false;
            }
        }

        if (!running) {
            timer.stop();
            gameOver = true;
            JOptionPane.showMessageDialog(frame, "Game Over! Final Score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
            System.exit(0);
        }
    }

    public void moveSnake(String direction) {
        for (int i = snakeLength; i > 0; i--) {
            snakeX[i] = snakeX[i - 1];
            snakeY[i] = snakeY[i - 1];
        }

        switch (direction) {
            case "U":
                snakeY[0] -= SCALE;
                break;
            case "D":
                snakeY[0] += SCALE;
                break;
            case "L":
                snakeX[0] -= SCALE;
                break;
            case "R":
                snakeX[0] += SCALE;
                break;
            default:
                break;
        }
    }

    public void placeFood() {
        foodX = (int) (Math.random() * BOARD_WIDTH) * SCALE;
        foodY = (int) (Math.random() * BOARD_HEIGHT) * SCALE;
    }

    public boolean selfTest() {
        // Simple self-test to check basic game mechanics
        initializeGame();
        moveSnake("R");
        moveSnake("R");
        moveSnake("D");
        moveSnake("D");
        checkCollision(); // Should not collide yet
        snakeX[snakeLength] = foodX;
        snakeY[snakeLength] = foodY;
        updateGame(); // Should increase score and length
        return score == 10 && snakeLength == INITIAL_SNAKE_LENGTH + 1;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            updateGame();
            renderGame();
        }
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_UP:
                    if (direction != 'D') {
                        direction = 'U';
                    }
                    break;
                case KeyEvent.VK_DOWN:
                    if (direction != 'U') {
                        direction = 'D';
                    }
                    break;
                case KeyEvent.VK_LEFT:
                    if (direction != 'R') {
                        direction = 'L';
                    }
                    break;
                case KeyEvent.VK_RIGHT:
                    if (direction != 'L') {
                        direction = 'R';
                    }
                    break;
                default:
                    break;
            }
        }
    }
}