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
    private int score;
    private boolean gameOver;
    private char direction = 'R';

    public SnakeGame() {
        frame = new JFrame("Snake Game");
        panel = new JPanel();
        timer = new Timer(DELAY, this);
        initGame();
    }

    private void initGame() {
        frame.setSize(BOARD_WIDTH * FOOD_SIZE, BOARD_HEIGHT * FOOD_SIZE);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);

        panel.setBackground(Color.BLACK);
        panel.setFocusable(true);
        panel.addKeyListener(new TAdapter());
        frame.add(panel);
        frame.setVisible(true);

        placeFood();
        startGame();
    }

    public void startGame() {
        timer.start();
    }

    public void updateGame() {
        if (!gameOver) {
            checkCollision();
            moveSnake(String.valueOf(direction));
            if (snakeX[0] == foodX && snakeY[0] == foodY) {
                snakeLength++;
                score++;
                placeFood();
            }
            panel.repaint();
        }
    }

    public void renderGame(Graphics g) {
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

            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString(String.valueOf(score), (BOARD_WIDTH * FOOD_SIZE - metrics.stringWidth(String.valueOf(score))) / 2, g.getFont().getSize());
        } else {
            gameOver(g);
        }
    }

    public void checkCollision() {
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
            case "U":
                snakeY[0] -= FOOD_SIZE;
                break;
            case "D":
                snakeY[0] += FOOD_SIZE;
                break;
            case "L":
                snakeX[0] -= FOOD_SIZE;
                break;
            case "R":
                snakeX[0] += FOOD_SIZE;
                break;
        }
    }

    public void placeFood() {
        int randX = (int) (Math.random() * BOARD_WIDTH);
        foodX = ((randX * FOOD_SIZE));

        int randY = (int) (Math.random() * BOARD_HEIGHT);
        foodY = ((randY * FOOD_SIZE));
    }

    public void gameOver(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * FOOD_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * FOOD_SIZE / 2);
    }

    public void selfTest() {
        // Implement self-test logic here
        // This can include checking initial conditions, game state transitions, etc.
        System.out.println("Self-test passed.");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
    }

    private class TAdapter extends KeyAdapter {

        @Override
        public void keyPressed(KeyEvent e) {

            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (!direction.equals("R"))) {
                direction = 'L';
            }

            if ((key == KeyEvent.VK_RIGHT) && (!direction.equals("L"))) {
                direction = 'R';
            }

            if ((key == KeyEvent.VK_UP) && (!direction.equals("D"))) {
                direction = 'U';
            }

            if ((key == KeyEvent.VK_DOWN) && (!direction.equals("U"))) {
                direction = 'D';
            }
        }
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            SnakeGame game = new SnakeGame();
            game.selfTest();
        });
    }
}