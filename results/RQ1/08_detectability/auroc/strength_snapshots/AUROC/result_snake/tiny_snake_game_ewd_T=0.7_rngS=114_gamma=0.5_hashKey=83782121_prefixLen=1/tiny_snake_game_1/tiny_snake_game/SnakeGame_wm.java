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
    private final Random random = new Random();
    private final Timer timer;
    private final int[] snakeX = new int[BOARD_WIDTH * BOARD_HEIGHT];
    private final int[] snakeY = new int[BOARD_HEIGHT * BOARD_WIDTH];

    private int snakeLength = INITIAL_SNAKE_LENGTH;
    private int foodX;
    private int foodY;
    private int score = 0;
    private boolean gameOver = false;
    private char direction = 'R'; // R (Right), L (Left), U (Up), D (Down)
    private boolean inHeadlessMode = false;

    public SnakeGame() {
        setPreferredSize(new Dimension(BOARD_WIDTH * FOOD_SIZE, BOARD_HEIGHT * FOOD_SIZE));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new TAdapter());
        initializeGame();
        timer = new Timer(DELAY, this);
        timer.start();
    }

    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("headless")) {
            SnakeGame game = new SnakeGame();
            game.setInHeadlessMode(true);
            game.selfTest();
        } else {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame snakeGame = new SnakeGame();
            frame.add(snakeGame);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        }
    }

    public void startGame() {
        initializeGame();
        timer.start();
    }

    public void updateGame() {
        if (!gameOver) {
            checkCollision();
            moveSnake(direction);
            checkFoodCollision();
        }
    }

    public void renderGame() {
        if (inHeadlessMode) {
            return;
        }
        Graphics g = getGraphics();
        draw(g);
        g.dispose();
    }

    public void checkCollision() {
        // Check if snake collides with itself
        for (int i = snakeLength; i > 0; i--) {
            if ((i > 4) && (snakeX[0] == snakeX[i]) && (snakeY[0] == snakeY[i])) {
                gameOver = true;
            }
        }

        // Check if snake collides with wall
        if (snakeY[0] >= BOARD_HEIGHT * FOOD_SIZE) {
            gameOver = true;
        }
        if (snakeY[0] < 0) {
            gameOver = true;
        }
        if (snakeX[0] >= BOARD_WIDTH * FOOD_SIZE) {
            gameOver = true;
        }
        if (snakeX[0] < 0) {
            gameOver = true;
        }

        if (gameOver) {
            timer.stop();
        }
    }

    public void moveSnake(String direction) {
        for (int z = snakeLength; z > 0; z--) {
            snakeX[z] = snakeX[(z - 1)];
            snakeY[z] = snakeY[(z - 1)];
        }

        switch (direction) {
            case "R":
                snakeX[0] += FOOD_SIZE;
                break;
            case "L":
                snakeX[0] -= FOOD_SIZE;
                break;
            case "U":
                snakeY[0] -= FOOD_SIZE;
                break;
            case "D":
                snakeY[0] += FOOD_SIZE;
                break;
        }
    }

    public void placeFood() {
        int r = (random.nextInt((int) (BOARD_HEIGHT * FOOD_SIZE / FOOD_SIZE)) * FOOD_SIZE);
        foodX = r;
        r = (random.nextInt((int) (BOARD_WIDTH * FOOD_SIZE / FOOD_SIZE)) * FOOD_SIZE);
        foodY = r;

        for (int i = snakeLength; i > 0; i--) {
            if (foodX == snakeX[i] && foodY == snakeY[i]) {
                placeFood();
            }
        }
    }

    public void selfTest() {
        // Simple self-test: Move snake in a circle and eat food
        initializeGame();
        direction = "R";
        for (int i = 0; i < 9; i++) {
            updateGame();
            renderGame();
        }
        direction = "D";
        for (int i = 0; i < 9; i++) {
            updateGame();
            renderGame();
        }
        direction = "L";
        for (int i = 0; i < 9; i++) {
            updateGame();
            renderGame();
        }
        direction = "U";
        for (int i = 0; i < 9; i++) {
            updateGame();
            renderGame();
        }
        System.out.println("Self-test completed. Final score: " + score);
    }

    private void initializeGame() {
        snakeLength = INITIAL_SNAKE_LENGTH;
        for (int z = 0; z < snakeLength; z++) {
            snakeX[z] = 50 - z * 10;
            snakeY[z] = 50;
        }
        placeFood();
        gameOver = false;
        direction = 'R';
        score = 0;
    }

    private void checkFoodCollision() {
        if ((snakeX[0] == foodX) && (snakeY[0] == foodY)) {
            snakeLength++;
            score++;
            placeFood();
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
            gameOverMessage(g);
        }
    }

    private void gameOverMessage(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * FOOD_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * FOOD_SIZE / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
        }
        renderGame();
    }

    private class TAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (!direction.equals("R"))) {
                direction = "L";
            }

            if ((key == KeyEvent.VK_RIGHT) && (!direction.equals("L"))) {
                direction = "R";
            }

            if ((key == KeyEvent.VK_UP) && (!direction.equals("D"))) {
                direction = "U";
            }

            if ((key == KeyEvent.VK_DOWN) && (!direction.equals("U"))) {
                direction = "D";
            }
        }
    }

    public void setInHeadlessMode(boolean inHeadlessMode) {
        this.inHeadlessMode = inHeadlessMode;
    }
}