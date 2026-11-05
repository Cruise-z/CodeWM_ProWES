import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class SnakeGame implements ActionListener {
    private static final int BOARD_WIDTH = 30;
    private static final int BOARD_HEIGHT = 30;
    private static final int DELAY = 140;
    private static final int FOOD_SIZE = 10;
    private static final int INITIAL_SNAKE_LENGTH = 3;

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private final Timer timer;
    private final JFrame frame;
    private final JPanel panel;

    private int snakeX[] = new int[BOARD_WIDTH * BOARD_HEIGHT];
    private int snakeY[] = new int[BOARD_HEIGHT * BOARD_HEIGHT];
    private int snakeLength = INITIAL_SNAKE_LENGTH;
    private int foodX;
    private int foodY;
    private char direction = 'R';
    private int score;
    private boolean gameOver;
    private boolean running;
    private boolean headlessMode;

    public SnakeGame(boolean headlessMode) {
        this.headlessMode = headlessMode;
        this.frame = new JFrame("Snake Game");
        this.panel = new JPanel();
        this.timer = new Timer(DELAY, this);
        initializeGame();
    }

    private void initializeGame() {
        score = 0;
        gameOver = false;
        running = false;

        if (!headlessMode) {
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(BOARD_WIDTH * FOOD_SIZE, BOARD_HEIGHT * FOOD_SIZE);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            panel.setBackground(Color.BLACK);
            panel.setFocusable(true);
            panel.addKeyListener(new MyKeyAdapter());
            frame.add(panel);
        }

        startGame();
    }

    public void startGame() {
        placeFood();
        running = true;
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            updateGame();
            checkCollision();
        }
        renderGame();
    }

    private void updateGame() {
        if (direction == 'R') {
            snakeX[0] += FOOD_SIZE;
        } else if (direction == 'L') {
            snakeX[0] -= FOOD_SIZE;
        } else if (direction == 'U') {
            snakeY[0] -= FOOD_SIZE;
        } else if (direction == 'D') {
            snakeY[0] += FOOD_SIZE;
        }

        for (int i = snakeLength; i > 0; i--) {
            snakeX[i] = snakeX[(i - 1)];
            snakeY[i] = snakeY[(i - 1)];
        }

        if (snakeX[0] == foodX && snakeY[0] == foodY) {
            snakeLength++;
            score++;
            placeFood();
        }
    }

    private void renderGame() {
        if (!headlessMode) {
            Graphics g = panel.getGraphics();
            draw(g);
            g.dispose();
        } else {
            System.out.println("Score: " + score);
        }

        if (gameOver) {
            timer.stop();
        }
    }

    private void draw(Graphics g) {
        if (running) {
            g.setColor(Color.RED);
            g.fillOval(foodX, foodY, FOOD_SIZE, FOOD_SIZE);

            for (int i = 0; i < snakeLength; i++) {
                if (i == 0) {
                    g.setColor(Color.GREEN);
                } else {
                    g.setColor(new Color(45, 180, 0));
                }
                g.fillRect(snakeX[i], snakeY[i], FOOD_SIZE, FOOD_SIZE);
            }

            g.setColor(Color.WHITE);
            g.setFont(new Font("Ink Free", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (BOARD_WIDTH * FOOD_SIZE - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        } else {
            gameOverScreen(g);
        }
    }

    private void gameOverScreen(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Ink Free", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Game Over", (BOARD_WIDTH * FOOD_SIZE - metrics.stringWidth("Game Over")) / 2, BOARD_HEIGHT * FOOD_SIZE / 2);
        g.setFont(new Font("Ink Free", Font.BOLD, 20));
        g.drawString("Score: " + score, (BOARD_WIDTH * FOOD_SIZE - metrics.stringWidth("Score: " + score)) / 2, (BOARD_HEIGHT * FOOD_SIZE / 2) + g.getFont().getSize());
    }

    private void checkCollision() {
        for (int i = snakeLength; i > 0; i--) {
            if ((i > 4) && (snakeX[0] == snakeX[i]) && (snakeY[0] == snakeY[i])) {
                gameOver = true;
            }
        }

        if (snakeX[0] < 0 || snakeX[0] >= BOARD_WIDTH * FOOD_SIZE || snakeY[0] < 0 || snakeY[0] >= BOARD_HEIGHT * FOOD_SIZE) {
            gameOver = true;
        }

        if (gameOver) {
            timer.stop();
        }
    }

    private void moveSnake(String direction) {
        switch (direction) {
            case "UP":
                if (this.direction != 'D') {
                    this.direction = 'U';
                }
                break;
            case "DOWN":
                if (this.direction != 'U') {
                    this.direction = 'D';
                }
                break;
            case "LEFT":
                if (this.direction != 'R') {
                    this.direction = 'L';
                }
                break;
            case "RIGHT":
                if (this.direction != 'L') {
                    this.direction = 'R';
                }
                break;
        }
    }

    private void placeFood() {
        int randX = (int) (Math.random() * BOARD_WIDTH);
        int randY = (int) (Math.random() * BOARD_HEIGHT);
        foodX = randX * FOOD_SIZE;
        foodY = randY * FOOD_SIZE;
    }

    public boolean selfTest() {
        // Basic self-test: Check initial values and game setup
        if (score != 0 || gameOver || running || snakeLength != INITIAL_SNAKE_LENGTH) {
            return false;
        }

        // Test placing food
        placeFood();
        if (foodX % FOOD_SIZE != 0 || foodY % FOOD_SIZE != 0) {
            return false;
        }

        // Test moving snake
        moveSnake("RIGHT");
        if (direction != 'R') {
            return false;
        }

        // Test collision detection
        snakeX[0] = snakeX[1];
        snakeY[0] = snakeY[1];
        checkCollision();
        if (!gameOver) {
            return false;
        }

        return true;
    }

    public static void main(String[] args) {
        boolean headlessMode = args.length > 0 && args[0].equals("--headless");
        EventQueue.invokeLater(() -> {
            SnakeGame game = new SnakeGame(headlessMode);
            if (headlessMode) {
                System.out.println("Running in headless mode.");
                System.out.println("Self-test result: " + game.selfTest());
            }
        });
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_LEFT:
                    moveSnake("LEFT");
                    break;
                case KeyEvent.VK_RIGHT:
                    moveSnake("RIGHT");
                    break;
                case KeyEvent.VK_UP:
                    moveSnake("UP");
                    break;
                case KeyEvent.VK_DOWN:
                    moveSnake("DOWN");
                    break;
            }
        }
    }
}