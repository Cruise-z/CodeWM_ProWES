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
    private static final int TILE_SIZE = 10;
    private static final int INITIAL_SNAKE_LENGTH = 3;
    private static final int GAME_SPEED = 150; // milliseconds

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private final int[] snakeX = new int[BOARD_WIDTH * BOARD_HEIGHT];
    private final int[] snakeY = new int[BOARD_HEIGHT * BOARD_WIDTH];
    private int snakeLength = INITIAL_SNAKE_LENGTH;
    private int foodX;
    private int foodY;
    private int score;
    private boolean gameOver;
    private char direction = 'R'; // R, L, U, D for Right, Left, Up, Down
    private Timer timer;
    private boolean inHeadlessMode;

    public SnakeGame(boolean headlessMode) {
        this.inHeadlessMode = headlessMode;
        setPreferredSize(new Dimension(BOARD_WIDTH * TILE_SIZE, BOARD_HEIGHT * TILE_SIZE));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new TAdapter());
        initializeGame();
    }

    public static void main(String[] args) {
        boolean headlessMode = false; // Default to false, change if needed
        if (args.length > 0 && args[0].equalsIgnoreCase("--headless")) {
            headlessMode = true;
        }

        if (!headlessMode) {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame snakeGame = new SnakeGame(false);
            frame.add(snakeGame);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
            snakeGame.startGame();
        } else {
            SnakeGame snakeGame = new SnakeGame(true);
            snakeGame.selfTest();
        }
    }

    public void startGame() {
        placeFood();
        timer = new Timer(GAME_SPEED, this);
        timer.start();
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
            drawGameOver(g);
        }
    }

    private void drawFood(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(foodX, foodY, TILE_SIZE, TILE_SIZE);
    }

    private void drawSnake(Graphics g) {
        for (int z = 0; z < snakeLength; z++) {
            if (z == 0) {
                g.setColor(Color.GREEN);
            } else {
                g.setColor(new Color(45, 180, 0));
            }
            g.fillRect(snakeX[z], snakeY[z], TILE_SIZE, TILE_SIZE);
        }
    }

    private void drawGameOver(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * TILE_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * TILE_SIZE / 2);
    }

    private void updateGame() {
        if (!inHeadlessMode) {
            moveSnake(direction);
        }
    }

    private void moveSnake(char direction) {
        for (int z = snakeLength; z > 0; z--) {
            snakeX[z] = snakeX[(z - 1)];
            snakeY[z] = snakeY[(z - 1)];
        }

        switch (direction) {
            case 'R':
                snakeX[0] += TILE_SIZE;
                break;
            case 'L':
                snakeX[0] -= TILE_SIZE;
                break;
            case 'U':
                snakeY[0] -= TILE_SIZE;
                break;
            case 'D':
                snakeY[0] += TILE_SIZE;
                break;
        }

        if (snakeX[0] >= BOARD_WIDTH * TILE_SIZE) {
            snakeX[0] = 0;
        }
        if (snakeX[0] < 0) {
            snakeX[0] = BOARD_WIDTH * TILE_SIZE - TILE_SIZE;
        }
        if (snakeY[0] >= BOARD_HEIGHT * TILE_SIZE) {
            snakeY[0] = 0;
        }
        if (snakeY[0] < 0) {
            snakeY[0] = BOARD_HEIGHT * TILE_SIZE - TILE_SIZE;
        }

        if ((snakeX[0] == foodX) && (snakeY[0] == foodY)) {
            snakeLength++;
            score++;
            placeFood();
        }
    }

    private void checkCollision() {
        for (int z = snakeLength; z > 0; z--) {
            if ((z > 4) && (snakeX[0] == snakeX[z]) && (snakeY[0] == snakeY[z])) {
                gameOver = true;
            }
        }

        if (snakeX[0] >= BOARD_WIDTH * TILE_SIZE || snakeX[0] < 0 ||
            snakeY[0] >= BOARD_HEIGHT * TILE_SIZE || snakeY[0] < 0) {
            gameOver = true;
        }
    }

    private void placeFood() {
        Random rand = new Random();
        int randomX = rand.nextInt(BOARD_WIDTH);
        int randomY = rand.nextInt(BOARD_HEIGHT);
        foodX = (randomX * TILE_SIZE);
        foodY = (randomY * TILE_SIZE);
    }

    private void selfTest() {
        // Basic self-test to ensure game mechanics work
        initializeGame();
        moveSnake('R');
        assert snakeX[0] == TILE_SIZE : "Snake did not move right correctly";

        moveSnake('D');
        assert snakeY[0] == TILE_SIZE : "Snake did not move down correctly";

        placeFood();
        assert foodX >= 0 && foodX < BOARD_WIDTH * TILE_SIZE : "Food placed outside board width";
        assert foodY >= 0 && foodY < BOARD_HEIGHT * TILE_SIZE : "Food placed outside board height";

        System.out.println("Self-test passed.");
    }

    private void initializeGame() {
        snakeLength = INITIAL_SNAKE_LENGTH;
        score = 0;
        gameOver = false;

        for (int z = 0; z < snakeLength; z++) {
            snakeX[z] = 50 - z * 10;
            snakeY[z] = 50;
        }

        placeFood();
        direction = 'R';
    }

    private class TAdapter extends KeyAdapter {

        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (!direction.equals('R'))) {
                direction = 'L';
            }

            if ((key == KeyEvent.VK_RIGHT) && (!direction.equals('L'))) {
                direction = 'R';
            }

            if ((key == KeyEvent.VK_UP) && (!direction.equals('D'))) {
                direction = 'U';
            }

            if ((key == KeyEvent.VK_DOWN) && (!direction.equals('U'))) {
                direction = 'D';
            }
        }
    }
}