import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SnakeGame implements ActionListener, KeyListener {
    private static final int WIDTH = 400;
    private static final int HEIGHT = 400;
    private static final int UNIT_SIZE = 20;
    private static final int GAME_UNITS = (WIDTH * HEIGHT) / (UNIT_SIZE * UNIT_SIZE);
    private static final int DELAY = 150;
    private final int[][] gameBoard = new int[HEIGHT / UNIT_SIZE][WIDTH / UNIT_SIZE];
    private final List<Integer[]> snake = new ArrayList<>();
    private int foodX;
    private int foodY;
    private int score;
    private boolean gameOver = false;
    private char direction = 'R';
    private boolean running = false;
    private final Random random = new Random();
    private final JFrame frame = new JFrame("Snake Game");
    private final Timer timer = new Timer(DELAY, this);

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame();
        game.startGame();
    }

    public void startGame() {
        snake.clear();
        snake.add(new Integer[]{10, 10});
        direction = 'R';
        score = 0;
        gameOver = false;
        running = true;
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(WIDTH, HEIGHT);
        frame.setLayout(null);
        frame.setResizable(false);
        frame.addKeyListener(this);
        frame.setVisible(true);
        placeFood();
        timer.start();
    }

    public void updateGame() {
        moveSnake("");
        checkCollision();
        if (!gameOver) {
            frame.repaint();
        }
    }

    public void renderGame(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.RED);
            g.fillRect(foodX * UNIT_SIZE, foodY * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);

            for (Integer[] segment : snake) {
                g.setColor(Color.BLUE);
                g.fillRect(segment[0] * UNIT_SIZE, segment[1] * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);
            }
            g.setColor(Color.WHITE);
            g.drawString("Score: " + score, WIDTH - 100, 20);
        } else {
            gameOver(g);
        }
    }

    public void checkCollision() {
        // Check if head collides with body
        for (int i = 1; i < snake.size(); i++) {
            if (snake.get(0)[0].equals(snake.get(i)[0]) && snake.get(0)[1].equals(snake.get(i)[1])) {
                gameOver = true;
            }
        }
        // Check if head collides with wall
        if (snake.get(0)[0] < 0 || snake.get(0)[0] >= (WIDTH / UNIT_SIZE)
                || snake.get(0)[1] < 0 || snake.get(0)[1] >= (HEIGHT / UNIT_SIZE)) {
            gameOver = true;
        }
    }

    public void moveSnake(String direction) {
        if (!running) {
            return;
        }
        Integer[] head = snake.get(0);
        Integer[] newHead = new Integer[2];

        switch (this.direction) {
            case 'U':
                newHead[0] = head[0];
                newHead[1] = head[1] - 1;
                break;
            case 'D':
                newHead[0] = head[0];
                newHead[1] = head[1] + 1;
                break;
            case 'L':
                newHead[0] = head[0] - 1;
                newHead[1] = head[1];
                break;
            case 'R':
                newHead[0] = head[0] + 1;
                newHead[1] = head[1];
                break;
        }

        snake.add(0, newHead);
        if (newHead[0] == foodX && newHead[1] == foodY) {
            score++;
            placeFood();
        } else {
            snake.remove(snake.size() - 1);
        }
    }

    public void placeFood() {
        foodX = random.nextInt((WIDTH / UNIT_SIZE));
        foodY = random.nextInt((HEIGHT / UNIT_SIZE));
    }

    public boolean selfTest() {
        // Simple test to ensure basic game mechanics work
        startGame();
        moveSnake("");
        checkCollision();
        moveSnake("");
        checkCollision();
        return !gameOver && score == 0;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP:
                if (direction != 'D') {
                    direction = 'U';
                }
                break;
            case KeyEvent.VK_DOWN:
                if (direction != 'U') {
                    direction = 'D';
                }
                break;
            case KeyEvent.VK_LEFT:
                if (direction != 'R') {
                    direction = 'L';
                }
                break;
            case KeyEvent.VK_RIGHT:
                if (direction != 'L') {
                    direction = 'R';
                }
                break;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Not used but necessary to implement KeyListener
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used but necessary to implement KeyListener
    }

    private void gameOver(Graphics g) {
        timer.stop();
        g.setColor(Color.RED);
        g.setFont(new Font("Ink Free", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Game Over", (WIDTH - metrics.stringWidth("Game Over")) / 2, HEIGHT / 2);
    }
}