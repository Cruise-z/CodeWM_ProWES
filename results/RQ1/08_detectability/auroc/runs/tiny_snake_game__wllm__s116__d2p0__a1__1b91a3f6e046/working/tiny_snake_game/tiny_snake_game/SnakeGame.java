import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SnakeGame implements ActionListener {
    private static final int WIDTH = 400;
    private static final int HEIGHT = 400;
    private static final int UNIT_SIZE = 20;
    private static final int GAME_UNITS = (WIDTH * HEIGHT) / (UNIT_SIZE * UNIT_SIZE);
    private static final int DELAY = 150;

    private final int[][] gameBoard = new int[HEIGHT / UNIT_SIZE][WIDTH / UNIT_SIZE];
    private int score;
    private boolean gameOver;
    private final List<int[]> snake = new ArrayList<>();
    private int[] foodPosition;
    private char direction = 'R';
    private boolean running = false;

    public static void main(String[] args) {
        SnakeGame snakeGame = new SnakeGame();
        snakeGame.startGame();
    }

    public void startGame() {
        snake.clear();
        snake.add(new int[]{0, 0});
        placeFood();
        running = true;
        score = 0;

        JFrame frame = new JFrame("Snake Game");
        frame.setBounds(0, 0, WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.addKeyListener(new MyKeyAdapter());
        frame.getContentPane().add(new DrawPanel());
        frame.setVisible(true);

        Timer timer = new Timer(DELAY, this);
        timer.start();
    }

    public void updateGame() {
        if (!running) return;

        moveSnake(direction);
        checkCollision();
        if (snake.get(0)[0] == foodPosition[0] && snake.get(0)[1] == foodPosition[1]) {
            score++;
            placeFood();
        }
    }

    public void renderGame(Graphics g) {
        if (!running) return;

        g.setColor(Color.RED);
        g.fillRect(foodPosition[0] * UNIT_SIZE, foodPosition[1] * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);

        for (int[] segment : snake) {
            g.setColor(Color.GREEN);
            g.fillRect(segment[0] * UNIT_SIZE, segment[1] * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);
        }

        g.setColor(Color.BLACK);
        g.drawString("Score: " + score, WIDTH - 6 * UNIT_SIZE, 20);
    }

    public void checkCollision() {
        // Check head collision with body
        for (int i = 1; i < snake.size(); i++) {
            if (snake.get(0)[0] == snake.get(i)[0] && snake.get(0)[1] == snake.get(i)[1]) {
                gameOver = true;
            }
        }

        // Check head collision with wall
        if (snake.get(0)[0] < 0 || snake.get(0)[0] >= WIDTH / UNIT_SIZE ||
            snake.get(0)[1] < 0 || snake.get(0)[1] >= HEIGHT / UNIT_SIZE) {
            gameOver = true;
        }

        if (gameOver) {
            running = false;
        }
    }

    public void moveSnake(String direction) {
        switch (direction) {
            case "U":
                snake.add(0, new int[]{snake.get(0)[0], snake.get(0)[1] - 1});
                break;
            case "D":
                snake.add(0, new int[]{snake.get(0)[0], snake.get(0)[1] + 1});
                break;
            case "L":
                snake.add(0, new int[]{snake.get(0)[0] - 1, snake.get(0)[1]});
                break;
            case "R":
                snake.add(0, new int[]{snake.get(0)[0] + 1, snake.get(0)[1]});
                break;
        }
        snake.remove(snake.size() - 1);
    }

    public void placeFood() {
        Random random = new Random();
        foodPosition = new int[]{random.nextInt(WIDTH / UNIT_SIZE), random.nextInt(HEIGHT / UNIT_SIZE)};
        for (int[] segment : snake) {
            if (segment[0] == foodPosition[0] && segment[1] == foodPosition[1]) {
                placeFood();
            }
        }
    }

    public boolean selfTest() {
        // Simple test to ensure the game can start and place food correctly
        startGame();
        return foodPosition != null && snake.size() == 1;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            updateGame();
        }
        repaint();
    }

    public void repaint() {
        JFrame frame = (JFrame) JFrame.getFrames()[0];
        frame.repaint();
    }

    private class DrawPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            renderGame(g);
        }
    }

    private class MyKeyAdapter extends KeyAdapter {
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
    }
}