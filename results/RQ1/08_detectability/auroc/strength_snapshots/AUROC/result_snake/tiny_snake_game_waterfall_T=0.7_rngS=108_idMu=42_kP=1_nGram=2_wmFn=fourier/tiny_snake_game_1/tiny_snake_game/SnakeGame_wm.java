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
    private static final int DELAY = 150;
    private static final int FOOD_SYMBOL = 1;
    private static final int SNAKE_SYMBOL = 2;

    private int[][] gameBoard;
    private int snakeLength;
    private int[] snakeX;
    private int[] snakeY;
    private int foodX;
    private int foodY;
    private int score;
    private boolean gameOver;
    private char direction;
    private Timer timer;
    private Random random;

    private JFrame frame;
    private JPanel panel;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SnakeGame().startGame());
    }

    public SnakeGame() {
        this.gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
        this.snakeLength = 3;
        this.snakeX = new int[BOARD_HEIGHT * BOARD_WIDTH];
        this.snakeY = new int[BOARD_HEIGHT * BOARD_WIDTH];
        this.random = new Random();
        this.score = 0;
        this.gameOver = false;
        this.direction = 'R';
        initializeSnake();
        placeFood();
        createUI();
    }

    public void startGame() {
        timer = new Timer(DELAY, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                renderGame();
                checkCollision();
            }
        });
        timer.start();
    }

    public void updateGame() {
        if (gameOver) {
            timer.stop();
            return;
        }

        int prevX = snakeX[0];
        int prevY = snakeY[0];

        switch (direction) {
            case 'U':
                snakeY[0]--;
                break;
            case 'D':
                snakeY[0]++;
                break;
            case 'L':
                snakeX[0]--;
                break;
            case 'R':
                snakeX[0]++;
                break;
        }

        for (int i = snakeLength - 1; i > 0; i--) {
            snakeX[i] = snakeX[i - 1];
            snakeY[i] = snakeY[i - 1];
        }

        snakeX[1] = prevX;
        snakeY[1] = prevY;

        if (snakeX[0] == foodX && snakeY[0] == foodY) {
            snakeLength++;
            score += 10;
            placeFood();
        }
    }

    public void renderGame() {
        panel.repaint();
    }

    public void checkCollision() {
        if (snakeX[0] < 0 || snakeX[0] >= BOARD_WIDTH || snakeY[0] < 0 || snakeY[0] >= BOARD_HEIGHT) {
            gameOver = true;
        }

        for (int i = 1; i < snakeLength; i++) {
            if (snakeX[0] == snakeX[i] && snakeY[0] == snakeY[i]) {
                gameOver = true;
                break;
            }
        }
    }

    public void moveSnake(String direction) {
        if ("UP".equalsIgnoreCase(direction) && this.direction != 'D') {
            this.direction = 'U';
        } else if ("DOWN".equalsIgnoreCase(direction) && this.direction != 'U') {
            this.direction = 'D';
        } else if ("LEFT".equalsIgnoreCase(direction) && this.direction != 'R') {
            this.direction = 'L';
        } else if ("RIGHT".equalsIgnoreCase(direction) && this.direction != 'L') {
            this.direction = 'R';
        }
    }

    public void placeFood() {
        do {
            foodX = random.nextInt(BOARD_WIDTH);
            foodY = random.nextInt(BOARD_HEIGHT);
        } while (gameBoard[foodY][foodX] == SNAKE_SYMBOL);

        gameBoard[foodY][foodX] = FOOD_SYMBOL;
    }

    public boolean selfTest() {
        // Basic self-test: Check if initial conditions are correct
        if (snakeLength != 3 || score != 0 || gameOver) {
            return false;
        }
        if (snakeX[0] != 15 || snakeY[0] != 15 || snakeX[1] != 14 || snakeY[1] != 15 || snakeX[2] != 13 || snakeY[2] != 15) {
            return false;
        }
        if (gameBoard[foodY][foodX] != FOOD_SYMBOL) {
            return false;
        }
        return true;
    }

    private void initializeSnake() {
        snakeX[0] = 15;
        snakeY[0] = 15;
        snakeX[1] = 14;
        snakeY[1] = 15;
        snakeX[2] = 13;
        snakeY[2] = 15;
    }

    private void createUI() {
        frame = new JFrame("Snake Game");
        panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                draw(g);
            }
        };
        panel.setPreferredSize(new Dimension(BOARD_WIDTH * 20, BOARD_HEIGHT * 20));
        frame.add(panel);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_UP:
                        moveSnake("UP");
                        break;
                    case KeyEvent.VK_DOWN:
                        moveSnake("DOWN");
                        break;
                    case KeyEvent.VK_LEFT:
                        moveSnake("LEFT");
                        break;
                    case KeyEvent.VK_RIGHT:
                        moveSnake("RIGHT");
                        break;
                }
            }
        });
    }

    private void draw(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.RED);
            g.fillRect(foodX * 20, foodY * 20, 20, 20);

            for (int i = 0; i < snakeLength; i++) {
                if (i == 0) {
                    g.setColor(Color.GREEN);
                } else {
                    g.setColor(new Color(45, 180, 0));
                }
                g.fillRect(snakeX[i] * 20, snakeY[i] * 20, 20, 20);
            }

            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score, (BOARD_WIDTH * 20 - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
        } else {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 50));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Game Over", (BOARD_WIDTH * 20 - metrics.stringWidth("Game Over")) / 2, BOARD_HEIGHT * 20 / 2);
        }
    }
}