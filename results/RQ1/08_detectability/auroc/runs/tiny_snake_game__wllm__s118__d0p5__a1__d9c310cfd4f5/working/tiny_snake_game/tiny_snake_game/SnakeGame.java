import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Random;

public class SnakeGame {
    private static final int BOARD_WIDTH = 30;
    private static final int BOARD_HEIGHT = 30;
    private static final int SCALE = 20;
    private static final int INITIAL_SNAKE_LENGTH = 3;
    private static final int DELAY = 150;
    private static final int FOOD_COLOR = Color.RED.getRGB();
    private static final int SNAKE_COLOR = Color.GREEN.getRGB();
    private static final int BACKGROUND_COLOR = Color.BLACK.getRGB();

    private int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private int score = 0;
    private boolean gameOver = false;
    private int snakeLength = INITIAL_SNAKE_LENGTH;
    private int[] snakeX = new int[BOARD_WIDTH * BOARD_HEIGHT];
    private int[] snakeY = new int[BOARD_HEIGHT * BOARD_WIDTH];
    private int foodX, foodY;
    private char direction = 'R';
    private Timer timer;
    private Random random = new Random();
    private boolean headlessMode = false;

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame();
        for (String arg : args) {
            if (arg.equalsIgnoreCase("--headless")) {
                game.headlessMode = true;
            }
        }
        game.startGame();
    }

    public void startGame() {
        initializeGame();
        if (!headlessMode) {
            JFrame frame = new JFrame("Snake Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.addKeyListener(new TAdapter());
            frame.getContentPane().add(this);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        }
        timer = new Timer(DELAY, new GameCycle());
        timer.start();
    }

    private void initializeGame() {
        snakeX[0] = BOARD_WIDTH / 2 * SCALE;
        snakeY[0] = BOARD_HEIGHT / 2 * SCALE;
        for (int i = 1; i < INITIAL_SNAKE_LENGTH; i++) {
            snakeX[i] = snakeX[0] - i * SCALE;
            snakeY[i] = snakeY[0];
        }
        placeFood();
        gameOver = false;
        score = 0;
    }

    public void updateGame() {
        if (!gameOver) {
            moveSnake(direction);
            checkCollision();
        }
    }

    public void renderGame() {
        if (!headlessMode) {
            repaint();
        } else {
            // Headless mode rendering logic can be added here if needed
            System.out.println("Headless Mode: Score: " + score);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    private void draw(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.RED);
            g.fillRect(foodX, foodY, SCALE, SCALE);

            for (int i = 0; i < snakeLength; i++) {
                if (i == 0) {
                    g.setColor(Color.GREEN);
                } else {
                    g.setColor(new Color(SNAKE_COLOR));
                }
                g.fillRect(snakeX[i], snakeY[i], SCALE, SCALE);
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
        g.drawString(msg, (BOARD_WIDTH * SCALE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * SCALE / 2);
    }

    public void checkCollision() {
        // Check for collisions with the walls
        if (snakeX[0] < 0 || snakeX[0] >= BOARD_WIDTH * SCALE || snakeY[0] < 0 || snakeY[0] >= BOARD_HEIGHT * SCALE) {
            gameOver = true;
        }

        // Check for collisions with itself
        for (int z = snakeLength; z > 0; z--) {
            if ((z > 4) && (snakeX[0] == snakeX[z]) && (snakeY[0] == snakeY[z])) {
                gameOver = true;
            }
        }

        // Check for collisions with the food
        if (snakeX[0] == foodX && snakeY[0] == foodY) {
            snakeLength++;
            score++;
            placeFood();
        }
    }

    public void moveSnake(char dir) {
        for (int z = snakeLength; z > 0; z--) {
            snakeX[z] = snakeX[(z - 1)];
            snakeY[z] = snakeY[(z - 1)];
        }

        switch (dir) {
            case 'U':
                snakeY[0] -= SCALE;
                break;
            case 'D':
                snakeY[0] += SCALE;
                break;
            case 'L':
                snakeX[0] -= SCALE;
                break;
            case 'R':
                snakeX[0] += SCALE;
                break;
        }
    }

    public void placeFood() {
        int rX, rY;
        do {
            rX = (random.nextInt((int) (BOARD_WIDTH))) * SCALE;
            rY = (random.nextInt((int) (BOARD_HEIGHT))) * SCALE;
        } while (isFoodOnSnake(rX, rY));
        foodX = rX;
        foodY = rY;
    }

    private boolean isFoodOnSnake(int x, int y) {
        for (int i = 0; i < snakeLength; i++) {
            if (x == snakeX[i] && y == snakeY[i]) {
                return true;
            }
        }
        return false;
    }

    public boolean selfTest() {
        // Simple self-test logic can be added here
        initializeGame();
        moveSnake('R');
        moveSnake('U');
        return snakeX[0] == snakeX[1] + SCALE && snakeY[0] == snakeY[1] - SCALE;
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

    private class GameCycle implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            updateGame();
            renderGame();
            if (gameOver) {
                timer.stop();
            }
        }
    }
}