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
    private static final int TILE_SIZE = 15;
    private static final int DELAY = 150;
    private static final int INITIAL_SNAKE_LENGTH = 3;
    private static final int FOOD_COLOR = Color.RED.getRGB();
    private static final int SNAKE_COLOR = Color.GREEN.getRGB();

    private int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private int score = 0;
    private boolean gameOver = false;
    private int snakeLength = INITIAL_SNAKE_LENGTH;
    private int[] snakeX = new int[BOARD_WIDTH * BOARD_HEIGHT];
    private int[] snakeY = new int[BOARD_HEIGHT * BOARD_WIDTH];
    private int foodX, foodY;
    private char direction = 'R';
    private Timer timer;
    private boolean inHeadlessMode = false;

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame();
        if (args.length > 0 && args[0].equals("headless")) {
            game.setHeadlessMode(true);
            if (!game.selfTest()) {
                System.err.println("Self-test failed.");
                System.exit(1);
            }
        } else {
            game.startGame();
        }
    }

    public void startGame() {
        initializeGame();
        if (!inHeadlessMode) {
            JFrame frame = new JFrame("Snake Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(this);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            frame.addKeyListener(new TAdapter());
        }
        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void initializeGame() {
        snakeX[0] = BOARD_WIDTH / 2;
        snakeY[0] = BOARD_HEIGHT / 2;
        for (int i = 1; i < INITIAL_SNAKE_LENGTH; i++) {
            snakeX[i] = snakeX[0] - i;
            snakeY[i] = snakeY[0];
        }
        placeFood();
        gameOver = false;
        score = 0;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
            checkCollision();
        } else {
            timer.stop();
        }
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        doDrawing(g);
    }

    private void doDrawing(Graphics g) {
        if (!gameOver) {
            drawFood(g);
            drawSnake(g);
            Toolkit.getDefaultToolkit().sync();
        } else {
            gameOverMessage(g);
        }
    }

    private void drawFood(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(foodX * TILE_SIZE, foodY * TILE_SIZE, TILE_SIZE, TILE_SIZE);
    }

    private void drawSnake(Graphics g) {
        for (int i = 0; i < snakeLength; i++) {
            if (i == 0) {
                g.setColor(Color.GREEN);
            } else {
                g.setColor(new Color(SNAKE_COLOR));
            }
            g.fillRect(snakeX[i] * TILE_SIZE, snakeY[i] * TILE_SIZE, TILE_SIZE, TILE_SIZE);
        }
    }

    private void gameOverMessage(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * TILE_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * TILE_SIZE / 2);
    }

    private void checkCollision() {
        for (int z = snakeLength; z > 0; z--) {
            if ((z > 4) && (snakeX[0] == snakeX[z]) && (snakeY[0] == snakeY[z])) {
                gameOver = true;
            }
        }

        if (snakeY[0] >= BOARD_HEIGHT) {
            gameOver = true;
        }

        if (snakeY[0] < 0) {
            gameOver = true;
        }

        if (snakeX[0] >= BOARD_WIDTH) {
            gameOver = true;
        }

        if (snakeX[0] < 0) {
            gameOver = true;
        }
    }

    private void moveSnake(String direction) {
        for (int z = snakeLength; z > 0; z--) {
            snakeX[z] = snakeX[(z - 1)];
            snakeY[z] = snakeY[(z - 1)];
        }

        switch (direction) {
            case "UP":
                snakeY[0]--;
                break;
            case "DOWN":
                snakeY[0]++;
                break;
            case "LEFT":
                snakeX[0]--;
                break;
            case "RIGHT":
                snakeX[0]++;
                break;
        }
    }

    private void updateGame() {
        if ((snakeX[0] == foodX) && (snakeY[0] == foodY)) {
            snakeLength++;
            score++;
            placeFood();
        }
        moveSnake(String.valueOf(direction));
    }

    private void placeFood() {
        Random rand = new Random();
        foodX = rand.nextInt(BOARD_WIDTH);
        foodY = rand.nextInt(BOARD_HEIGHT);
    }

    public void setHeadlessMode(boolean headlessMode) {
        this.inHeadlessMode = headlessMode;
    }

    public boolean selfTest() {
        initializeGame();
        // Test basic movements
        moveSnake("RIGHT");
        if (snakeX[0] != INITIAL_SNAKE_LENGTH || snakeY[0] != 0) return false;

        moveSnake("DOWN");
        if (snakeX[0] != INITIAL_SNAKE_LENGTH || snakeY[0] != 1) return false;

        moveSnake("LEFT");
        if (snakeX[0] != INITIAL_SNAKE_LENGTH - 1 || snakeY[0] != 1) return false;

        moveSnake("UP");
        if (snakeX[0] != INITIAL_SNAKE_LENGTH - 1 || snakeY[0] != 0) return false;

        // Test collision with wall
        for (int i = 0; i < BOARD_WIDTH; i++) {
            moveSnake("LEFT");
        }
        if (!gameOver) return false;

        initializeGame();
        gameOver = false;

        // Test collision with self
        moveSnake("RIGHT");
        moveSnake("DOWN");
        moveSnake("LEFT");
        moveSnake("UP");
        if (!gameOver) return false;

        return true;
    }

    private class TAdapter extends KeyAdapter {

        @Override
        public void keyPressed(KeyEvent e) {

            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (!direction.equals("RIGHT"))) {
                direction = 'L';
            }

            if ((key == KeyEvent.VK_RIGHT) && (!direction.equals("LEFT"))) {
                direction = 'R';
            }

            if ((key == KeyEvent.VK_UP) && (!direction.equals("DOWN"))) {
                direction = 'U';
            }

            if ((key == KeyEvent.VK_DOWN) && (!direction.equals("UP"))) {
                direction = 'D';
            }
        }
    }
}