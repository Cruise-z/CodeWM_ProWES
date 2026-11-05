import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Random;

public class SnakeGame implements ActionListener {
    private static final int BOARD_WIDTH = 30;
    private static final int BOARD_HEIGHT = 30;
    private static final int SCALE = 20;
    private static final int DELAY = 150;

    private int[][] gameBoard;
    private int snakeX[];
    private int snakeY[];
    private int snakeLength;
    private int foodX;
    private int foodY;
    private int score;
    private boolean gameOver;
    private boolean running;
    private char direction;
    private Timer timer;
    private Random random;
    private JFrame frame;
    private Canvas canvas;

    public SnakeGame() {
        this.gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
        this.snakeX = new int[BOARD_HEIGHT * BOARD_WIDTH];
        this.snakeY = new int[BOARD_HEIGHT * BOARD_WIDTH];
        this.snakeLength = 3;
        this.score = 0;
        this.gameOver = false;
        this.running = false;
        this.direction = 'R';
        this.random = new Random();
        this.frame = new JFrame("Snake Game");
        this.canvas = new Canvas();
        initializeGame();
    }

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame();
        game.startGame();
    }

    public void startGame() {
        placeFood();
        running = true;
        timer = new Timer(DELAY, this);
        timer.start();

        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                moveSnake(e.getKeyCode());
            }
        });

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.setSize(BOARD_WIDTH * SCALE, BOARD_HEIGHT * SCALE);
        frame.setVisible(true);
        frame.add(canvas);
    }

    public void updateGame() {
        if (running) {
            moveSnake();
            checkCollision();
        }
    }

    public void renderGame() {
        canvas.repaint();
    }

    public void checkCollision() {
        // Check if head collides with body
        for (int i = snakeLength; i > 0; i--) {
            if ((snakeX[0] == snakeX[i]) && (snakeY[0] == snakeY[i])) {
                running = false;
            }
        }

        // Check if head touches left border
        if (snakeX[0] < 0) {
            running = false;
        }

        // Check if head touches right border
        if (snakeX[0] >= BOARD_WIDTH) {
            running = false;
        }

        // Check if head touches top border
        if (snakeY[0] < 0) {
            running = false;
        }

        // Check if head touches bottom border
        if (snakeY[0] >= BOARD_HEIGHT) {
            running = false;
        }

        if (!running) {
            timer.stop();
        }
    }

    public void moveSnake(int keyCode) {
        switch (keyCode) {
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
        }
    }

    private void moveSnake() {
        for (int i = snakeLength; i > 0; i--) {
            snakeX[i] = snakeX[i - 1];
            snakeY[i] = snakeY[i - 1];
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

        // Check if snake eats food
        if ((snakeX[0] == foodX) && (snakeY[0] == foodY)) {
            snakeLength++;
            score++;
            placeFood();
        }
    }

    public void placeFood() {
        foodX = random.nextInt((int) (BOARD_WIDTH));
        foodY = random.nextInt((int) (BOARD_HEIGHT));
    }

    public boolean selfTest() {
        // Basic self-test to ensure game components are initialized correctly
        return (snakeX != null && snakeY != null && gameBoard != null && !gameOver && score == 0);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            updateGame();
        }
        renderGame();
    }

    private class Canvas extends JPanel {
        public Canvas() {
            setBackground(Color.BLACK);
        }

        @Override
        public void paintComponent(Graphics g) {
            super.paintComponent(g);

            if (running) {
                // Draw food
                g.setColor(Color.RED);
                g.fillOval(foodX * SCALE, foodY * SCALE, SCALE, SCALE);

                // Draw snake
                for (int i = 0; i < snakeLength; i++) {
                    if (i == 0) {
                        g.setColor(Color.GREEN);
                    } else {
                        g.setColor(new Color(45, 180, 0));
                    }
                    g.fillRect(snakeX[i] * SCALE, snakeY[i] * SCALE, SCALE, SCALE);
                }

                // Draw score
                g.setColor(Color.WHITE);
                g.setFont(new Font("Ink Free", Font.BOLD, 40));
                FontMetrics metrics = getFontMetrics(g.getFont());
                g.drawString("Score: " + score, (BOARD_WIDTH * SCALE - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());

            } else {
                gameOver(g);
            }
        }

        public void gameOver(Graphics g) {
            // Game Over text
            g.setColor(Color.RED);
            g.setFont(new Font("Ink Free", Font.BOLD, 75));
            FontMetrics metrics1 = getFontMetrics(g.getFont());
            g.drawString("Game Over", (BOARD_WIDTH * SCALE - metrics1.stringWidth("Game Over")) / 2, BOARD_HEIGHT * SCALE / 2);

            // Score text
            g.setColor(Color.WHITE);
            g.setFont(new Font("Ink Free", Font.BOLD, 40));
            FontMetrics metrics2 = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (BOARD_WIDTH * SCALE - metrics2.stringWidth("Score: " + score)) / 2, BOARD_HEIGHT * SCALE / 2 - 150);
        }
    }
}