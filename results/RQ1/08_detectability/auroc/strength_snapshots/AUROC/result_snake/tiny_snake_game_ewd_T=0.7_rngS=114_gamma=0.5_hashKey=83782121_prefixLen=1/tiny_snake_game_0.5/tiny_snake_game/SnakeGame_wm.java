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
    private char direction;
    private boolean gameOver;
    private int score;

    public SnakeGame() {
        setPreferredSize(new Dimension(BOARD_WIDTH * FOOD_SIZE, BOARD_HEIGHT * FOOD_SIZE));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new TAdapter());
        initGame();
        timer = new Timer(DELAY, this);
        timer.start();
        random = new Random();
    }

    private void initGame() {
        snakeLength = INITIAL_SNAKE_LENGTH;
        score = 0;
        gameOver = false;
        direction = 'R';

        for (int z = 0; z < snakeLength; z++) {
            snakeX[z] = 50 - z * FOOD_SIZE;
            snakeY[z] = 50;
        }
        placeFood();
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
        g.fillOval(foodX, foodY, FOOD_SIZE, FOOD_SIZE);
    }

    private void drawSnake(Graphics g) {
        for (int z = 0; z < snakeLength; z++) {
            if (z == 0) {
                g.setColor(Color.GREEN);
            } else {
                g.setColor(new Color(45, 180, 0));
            }
            g.fillRect(snakeX[z], snakeY[z], FOOD_SIZE, FOOD_SIZE);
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
            checkCollision();
            moveSnake(direction);
            updateGame();
        }
        repaint();
    }

    private void checkCollision() {
        for (int z = snakeLength; z > 0; z--) {
            if ((z > 4) && (snakeX[0] == snakeX[z]) && (snakeY[0] == snakeY[z])) {
                gameOver = true;
            }
        }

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
    }

    private void moveSnake(char direction) {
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

    private void updateGame() {
        if ((snakeX[0] == foodX) && (snakeY[0] == foodY)) {
            snakeLength++;
            score++;
            placeFood();
        }
    }

    private void placeFood() {
        int randPos = (random.nextInt((int) (BOARD_WIDTH * 0.89)));
        foodX = ((randPos * FOOD_SIZE));

        randPos = (random.nextInt((int) (BOARD_HEIGHT * 0.89)));
        foodY = ((randPos * FOOD_SIZE));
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

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame game = new SnakeGame();
        frame.add(game);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        game.selfTest();
    }

    public void startGame() {
        initGame();
        timer.restart();
    }

    public void updateGame() {
        checkCollision();
        moveSnake(direction);
        updateGame();
    }

    public void renderGame() {
        repaint();
    }

    public void checkCollision() {
        // Collision detection logic is already implemented in actionPerformed
    }

    public void moveSnake(String direction) {
        this.direction = direction.charAt(0);
    }

    public void placeFood() {
        placeFood();
    }

    public boolean selfTest() {
        // Basic self-test to ensure the game can start and run without exceptions
        try {
            startGame();
            updateGame();
            renderGame();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}