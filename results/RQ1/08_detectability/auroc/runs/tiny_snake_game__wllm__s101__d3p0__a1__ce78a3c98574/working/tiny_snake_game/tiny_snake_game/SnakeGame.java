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
    private int appleX;
    private int appleY;
    private int score;
    private boolean running;
    private boolean gameOver;
    private char direction = 'R';
    private final Random random;
    private final JFrame frame;
    private final Timer timer;
    private final DrawPanel panel;

    public SnakeGame() {
        this.random = new Random();
        this.frame = new JFrame("Snake Game");
        this.panel = new DrawPanel();
        this.timer = new Timer(DELAY, this);
        initializeGame();
    }

    public static void main(String[] args) {
        SnakeGame game = new SnakeGame();
        game.startGame();
    }

    public void startGame() {
        newApple();
        running = true;
        timer.start();
    }

    public void updateGame() {
        moveSnake();
        checkCollision();
        checkAppleEat();
    }

    public void renderGame() {
        frame.repaint();
    }

    public void checkCollision() {
        // Check for head collision with body or walls
        for (int i = snake.size() - 1; i > 0; i--) {
            if (snake.get(0)[0] == snake.get(i)[0] && snake.get(0)[1] == snake.get(i)[1]) {
                gameOver = true;
                break;
            }
        }
        if (snake.get(0)[0] < 0 || snake.get(0)[1] < 0 || snake.get(0)[0] >= WIDTH || snake.get(0)[1] >= HEIGHT) {
            gameOver = true;
        }
        if (!running) {
            timer.stop();
        }
    }

    public void moveSnake() {
        Integer[] headPosition = snake.get(0);
        Integer[] newHeadPosition = new Integer[]{headPosition[0], headPosition[1]};
        switch (direction) {
            case 'U' -> newHeadPosition[1] -= UNIT_SIZE;
            case 'D' -> newHeadPosition[1] += UNIT_SIZE;
            case 'L' -> newHeadPosition[0] -= UNIT_SIZE;
            case 'R' -> newHeadPosition[0] += UNIT_SIZE;
        }
        snake.add(0, newHeadPosition);
        snake.remove(snake.size() - 1);
    }

    public void placeFood() {
        newApple();
    }

    public void checkAppleEat() {
        Integer[] headPosition = snake.get(0);
        if (headPosition[0] == appleX && headPosition[1] == appleY) {
            score += 10;
            newApple();
            snake.add(new Integer[]{headPosition[0], headPosition[1]});
        }
    }

    public void newApple() {
        appleX = random.nextInt((int) (WIDTH / UNIT_SIZE)) * UNIT_SIZE;
        appleY = random.nextInt((int) (HEIGHT / UNIT_SIZE)) * UNIT_SIZE;
    }

    public boolean selfTest() {
        // Simple test to ensure the game can start and the snake can move
        snake.clear();
        snake.add(new Integer[]{100, 100});
        snake.add(new Integer[]{80, 100});
        snake.add(new Integer[]{60, 100});
        direction = 'R';

        moveSnake();
        checkCollision();
        checkAppleEat();

        return snake.size() == 4 && !gameOver && appleX != 0 && appleY != 0;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            updateGame();
        } else if (gameOver) {
            timer.stop();
        }
        renderGame();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP -> {
                if (direction != 'D') {
                    direction = 'U';
                }
            }
            case KeyEvent.VK_DOWN -> {
                if (direction != 'U') {
                    direction = 'D';
                }
            }
            case KeyEvent.VK_LEFT -> {
                if (direction != 'R') {
                    direction = 'L';
                }
            }
            case KeyEvent.VK_RIGHT -> {
                if (direction != 'L') {
                    direction = 'R';
                }
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Not required but method implemented
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not required but method implemented
    }

    private void initializeGame() {
        frame.setBounds(0, 0, WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setLayout(null);
        frame.addKeyListener(this);
        frame.setVisible(true);

        snake.clear();
        snake.add(new Integer[]{100, 100});
        snake.add(new Integer[]{80, 100});
        snake.add(new Integer[]{60, 100});

        frame.add(panel);
    }

    class DrawPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            draw(g);
        }

        private void draw(Graphics g) {
            if (running) {
                // Draw apple
                g.setColor(Color.RED);
                g.fillOval(appleX, appleY, UNIT_SIZE, UNIT_SIZE);

                // Draw snake
                for (Integer[] position : snake) {
                    g.setColor(Color.GREEN);
                    g.fillRect(position[0], position[1], UNIT_SIZE, UNIT_SIZE);
                }

                // Display score
                g.setColor(Color.BLACK);
                g.setFont(null);
                g.drawString("Score: " + score, (WIDTH - getFontMetrics(g.getFont()).stringWidth("Score: " + score)) / 2, g.getFont().getSize());
            } else if (gameOver) {
                gameOver(g);
            }
        }

        private void gameOver(Graphics g) {
            g.setColor(Color.RED);
            g.setFont(null);
            g.drawString("Game Over", (WIDTH - getFontMetrics(g.getFont()).stringWidth("Game Over")) / 2, (HEIGHT / 2));
            g.setFont(null);
            g.drawString("Score: " + score, (WIDTH - getFontMetrics(g.getFont()).stringWidth("Score: " + score)) / 2, (HEIGHT / 2) + 40);
        }
    }
}