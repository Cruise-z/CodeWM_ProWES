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
    private static final int FOOD_SIZE = 10;
    private static final int INITIAL_SNAKE_LENGTH = 3;

    private final int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private final Timer timer;
    private final Random random;
    private final int[] snakeX = new int[BOARD_WIDTH * BOARD_HEIGHT];
    private final int[] snakeY = new int[BOARD_HEIGHT * BOARD_WIDTH];

    private int foodX;
    private int foodY;
    private int snakeLength;
    private int score;
    private boolean gameOver;
    private char direction;
    private boolean inHeadlessMode;

    public SnakeGame(boolean headless) {
        this.inHeadlessMode = headless;
        this.random = new Random();
        this.timer = new Timer(DELAY, this);
        initGame();
    }

    public static void main(String[] args) {
        boolean headlessMode = false;
        if (args.length > 0 && args[0].equals("headless")) {
            headlessMode = true;
        }
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame(headlessMode);
            frame.add(game);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(!headlessMode);
            game.startGame();
        });
    }

    public void startGame() {
        snakeLength = INITIAL_SNAKE_LENGTH;
        score = 0;
        gameOver = false;
        direction = 'R';
        createSnake();
        placeFood();
        if (!inHeadlessMode) {
            timer.start();
        }
    }

    private void createSnake() {
        for (int i = 0; i < snakeLength; i++) {
            snakeX[i] = 50 - i * FOOD_SIZE;
            snakeY[i] = 50;
        }
    }

    private void placeFood() {
        foodX = random.nextInt((BOARD_WIDTH - 1)) * FOOD_SIZE;
        foodY = random.nextInt((BOARD_HEIGHT - 1)) * FOOD_SIZE;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
            checkCollision();
        } else {
            timer.stop();
        }
        if (!inHeadlessMode) {
            repaint();
        }
    }

    public void updateGame() {
        for (int z = snakeLength; z > 0; z--) {
            snakeX[z] = snakeX[(z - 1)];
            snakeY[z] = snakeY[(z - 1)];
        }

        switch (direction) {
            case 'U':
                snakeY[0] -= FOOD_SIZE;
                break;
            case 'D':
                snakeY[0] += FOOD_SIZE;
                break;
            case 'L':
                snakeX[0] -= FOOD_SIZE;
                break;
            case 'R':
                snakeX[0] += FOOD_SIZE;
                break;
        }

        if (snakeX[0] == foodX && snakeY[0] == foodY) {
            snakeLength++;
            score++;
            placeFood();
        }
    }

    public void renderGame() {
        if (!inHeadlessMode) {
            Graphics g = this.getGraphics();
            draw(g);
            g.dispose();
        }
    }

    private void draw(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.RED);
            g.fillOval(foodX, foodY, FOOD_SIZE, FOOD_SIZE);

            for (int z = 0; z < snakeLength; z++) {
                if (z == 0) {
                    g.setColor(Color.GREEN);
                } else {
                    g.setColor(new Color(45, 180, 0));
                }
                g.fillRect(snakeX[z], snakeY[z], FOOD_SIZE, FOOD_SIZE);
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

        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * FOOD_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * FOOD_SIZE / 2);
    }

    public void checkCollision() {
        // Check for collision with body
        for (int z = snakeLength; z > 0; z--) {
            if ((z > 4) && (snakeX[0] == snakeX[z]) && (snakeY[0] == snakeY[z])) {
                gameOver = true;
            }
        }

        // Check for collision with left border
        if (snakeX[0] < 0) {
            gameOver = true;
        }

        // Check for collision with right border
        if (snakeX[0] >= BOARD_WIDTH * FOOD_SIZE) {
            gameOver = true;
        }

        // Check for collision with top border
        if (snakeY[0] < 0) {
            gameOver = true;
        }

        // Check for collision with bottom border
        if (snakeY[0] >= BOARD_HEIGHT * FOOD_SIZE) {
            gameOver = true;
        }

        if (gameOver) {
            timer.stop();
        }
    }

    public void moveSnake(String direction) {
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

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(BOARD_WIDTH * FOOD_SIZE, BOARD_HEIGHT * FOOD_SIZE);
    }

    public boolean selfTest() {
        // Simple self-test to ensure basic functionality
        startGame();
        moveSnake("RIGHT");
        updateGame();
        checkCollision();
        return !gameOver;
    }
}