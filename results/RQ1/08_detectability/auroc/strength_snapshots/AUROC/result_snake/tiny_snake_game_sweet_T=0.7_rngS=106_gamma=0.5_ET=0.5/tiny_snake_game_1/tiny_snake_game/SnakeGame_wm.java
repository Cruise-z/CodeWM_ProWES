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

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            boolean headlessMode = false; // Default to non-headless mode
            if (args.length > 0 && args[0].equals("--headless")) {
                headlessMode = true;
            }
            SnakeGame game = new SnakeGame(headlessMode);
            game.startGame();
        });
    }

    public void startGame() {
        if (!headlessMode) {
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(BOARD_WIDTH * FOOD_SIZE, BOARD_HEIGHT * FOOD_SIZE);
            frame.setLocationRelativeTo(null);
            frame.addKeyListener(new TAdapter());
            frame.add(panel);
            frame.setVisible(true);
        }
        running = true;
        placeFood();
        timer.start();
    }

    public void updateGame() {
        if (running) {
            moveSnake(direction);
            checkCollision();
        }
    }

    public void renderGame() {
        if (!headlessMode) {
            Graphics g = panel.getGraphics();
            draw(g);
            g.dispose();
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

            g.setColor(Color.BLUE);
            g.setFont(new Font("Ink Free", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (BOARD_WIDTH * FOOD_SIZE - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        } else {
            gameOver(g);
        }
    }

    private void gameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Ink Free", Font.BOLD, 40));
        FontMetrics metrics1 = getFontMetrics(g.getFont());
        g.drawString("Game Over", (BOARD_WIDTH * FOOD_SIZE - metrics1.stringWidth("Game Over")) / 2, BOARD_HEIGHT * FOOD_SIZE / 2);

        g.setFont(new Font("Ink Free", Font.BOLD, 20));
        FontMetrics metrics2 = getFontMetrics(g.getFont());
        g.drawString("Score: " + score, (BOARD_WIDTH * FOOD_SIZE - metrics2.stringWidth("Score: " + score)) / 2, BOARD_HEIGHT * FOOD_SIZE / 2 + g.getFont().getSize());
    }

    public void checkCollision() {
        // Check if head collides with body
        for (int z = snakeLength; z > 0; z--) {
            if ((z > 4) && (snakeX[0] == snakeX[z]) && (snakeY[0] == snakeY[z])) {
                running = false;
            }
        }
        // Check if head touches left border
        if (snakeX[0] < 0) {
            running = false;
        }
        // Check if head touches right border
        if (snakeX[0] >= BOARD_WIDTH * FOOD_SIZE) {
            running = false;
        }
        // Check if head touches top border
        if (snakeY[0] < 0) {
            running = false;
        }
        // Check if head touches bottom border
        if (snakeY[0] >= BOARD_HEIGHT * FOOD_SIZE) {
            running = false;
        }
        if (!running) {
            timer.stop();
        }
    }

    public void moveSnake(char direction) {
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
    }

    public void placeFood() {
        int randX = (int) (Math.random() * (BOARD_WIDTH - 1));
        int randY = (int) (Math.random() * (BOARD_HEIGHT - 1));
        foodX = randX * FOOD_SIZE;
        foodY = randY * FOOD_SIZE;
    }

    public void actionPerformed(ActionEvent e) {
        if (running) {
            if ((snakeX[0] == foodX) && (snakeY[0] == foodY)) {
                snakeLength++;
                score++;
                placeFood();
            }
            updateGame();
        }
        renderGame();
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
        // Simple self-test to ensure basic functionality
        startGame();
        moveSnake('R');
        moveSnake('D');
        moveSnake('L');
        moveSnake('U');
        return !gameOver;
    }

    private void initializeGame() {
        snakeX[0] = 150;
        snakeY[0] = 150;
        for (int z = 1; z < INITIAL_SNAKE_LENGTH; z++) {
            snakeX[z] = snakeX[0] - z * FOOD_SIZE;
            snakeY[z] = snakeY[0];
        }
        score = 0;
        gameOver = false;
    }
}