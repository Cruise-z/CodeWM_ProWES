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
    private int foodX;
    private int foodY;
    private char direction = 'R';
    private boolean inGame = true;
    private Timer timer;
    private Random random = new Random();

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            SnakeGame game = new SnakeGame();
            frame.add(game);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(BOARD_WIDTH * SCALE, BOARD_HEIGHT * SCALE);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            frame.setResizable(false);
            game.startGame();
        });
    }

    public void startGame() {
        initSnake();
        placeFood();
        timer = new Timer(DELAY, new GameCycle());
        timer.start();
    }

    public void updateGame() {
        if (inGame) {
            checkCollision();
            moveSnake(direction);
        }
    }

    public void renderGame() {
        repaint();
    }

    public void checkCollision() {
        for (int i = snakeLength; i > 0; i--) {
            if ((i > 4) && (snakeX[0] == snakeX[i]) && (snakeY[0] == snakeY[i])) {
                inGame = false;
            }
        }
        if (snakeY[0] >= BOARD_HEIGHT || snakeY[0] < 0 || snakeX[0] >= BOARD_WIDTH || snakeX[0] < 0) {
            inGame = false;
        }
        if (!inGame) {
            gameOver = true;
            timer.stop();
        }
    }

    public void moveSnake(String direction) {
        for (int z = snakeLength; z > 0; z--) {
            snakeX[z] = snakeX[(z - 1)];
            snakeY[z] = snakeY[(z - 1)];
        }
        switch (direction) {
            case "L":
                snakeX[0]--;
                break;
            case "R":
                snakeX[0]++;
                break;
            case "U":
                snakeY[0]--;
                break;
            case "D":
                snakeY[0]++;
                break;
        }
        if ((snakeX[0] == foodX) && (snakeY[0] == foodY)) {
            snakeLength++;
            score++;
            placeFood();
        }
    }

    public void placeFood() {
        int r = (int) (random.nextInt(BOARD_HEIGHT * BOARD_WIDTH));
        foodX = r % BOARD_WIDTH;
        foodY = r / BOARD_WIDTH;
    }

    public boolean selfTest() {
        // Simple self-test to ensure basic functionality
        initSnake();
        placeFood();
        moveSnake("R");
        moveSnake("R");
        moveSnake("R");
        return snakeLength == INITIAL_SNAKE_LENGTH + 1 && snakeX[0] == 3 && snakeY[0] == 0;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        doDrawing(g);
    }

    private void doDrawing(Graphics g) {
        if (inGame) {
            g.setColor(Color.RED);
            g.fillRect(foodX * SCALE, foodY * SCALE, SCALE, SCALE);

            for (int z = 0; z < snakeLength; z++) {
                if (z == 0) {
                    g.setColor(Color.GREEN);
                } else {
                    g.setColor(new Color(SNAKE_COLOR + (z * 2)));
                }
                g.fillRect(snakeX[z] * SCALE, snakeY[z] * SCALE, SCALE, SCALE);
            }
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
        g.drawString(msg, (BOARD_WIDTH * SCALE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * SCALE / 2);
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

    private void initSnake() {
        snakeX[0] = BOARD_WIDTH / 2;
        snakeY[0] = BOARD_HEIGHT / 2;

        for (int z = 0; z < snakeLength; z++) {
            snakeX[z] = snakeX[0] - z;
            snakeY[z] = snakeY[0];
        }
        addKeyListener(new TAdapter());
        setFocusable(true);
        setBackground(Color.BLACK);
        setPreferredSize(new Dimension(BOARD_WIDTH * SCALE, BOARD_HEIGHT * SCALE));
    }

    private class GameCycle implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (inGame) {
                updateGame();
            }
            renderGame();
        }
    }
}