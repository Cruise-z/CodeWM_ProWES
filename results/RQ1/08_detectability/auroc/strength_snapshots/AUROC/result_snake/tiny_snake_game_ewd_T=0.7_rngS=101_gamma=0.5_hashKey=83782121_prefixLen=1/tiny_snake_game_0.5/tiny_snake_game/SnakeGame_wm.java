import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SnakeGame extends JPanel implements ActionListener {
    private static final int WIDTH = 300;
    private static final int HEIGHT = 300;
    private static final int UNIT_SIZE = 10;
    private static final int GAME_UNITS = (WIDTH * HEIGHT) / (UNIT_SIZE * UNIT_SIZE);
    private static final int DELAY = 150;

    private final int[][] gameBoard = new int[HEIGHT / UNIT_SIZE][WIDTH / UNIT_SIZE];
    private int score;
    private boolean gameOver;
    private Timer timer;
    private final List<Point> snakeParts;
    private Point food;
    private char direction;
    private boolean running;
    private final Random random;

    public SnakeGame() {
        snakeParts = new ArrayList<>();
        random = new Random();
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.black);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        initGame();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame game = new SnakeGame();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        game.startGame();
    }

    public void startGame() {
        snakeParts.clear();
        score = 0;
        gameOver = false;
        direction = 'R';
        running = true;
        spawnSnake();
        placeFood();
        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void spawnSnake() {
        snakeParts.add(new Point(WIDTH / 2 / UNIT_SIZE, HEIGHT / 2 / UNIT_SIZE));
    }

    public void updateGame() {
        if (!running) {
            return;
        }
        moveSnake();
        checkCollision();
        repaint();
    }

    private void moveSnake() {
        Point head = new Point(snakeParts.get(0));
        switch (direction) {
            case 'U':
                head.y--;
                break;
            case 'D':
                head.y++;
                break;
            case 'L':
                head.x--;
                break;
            case 'R':
                head.x++;
                break;
        }
        snakeParts.add(0, head);
        if (head.equals(food)) {
            score++;
            placeFood();
        } else {
            snakeParts.remove(snakeParts.size() - 1);
        }
    }

    private void placeFood() {
        int x, y;
        do {
            x = random.nextInt(WIDTH / UNIT_SIZE);
            y = random.nextInt(HEIGHT / UNIT_SIZE);
            food = new Point(x, y);
        } while (snakeParts.contains(food));
    }

    public void renderGame(Graphics g) {
        if (!running) {
            gameOver(g);
            return;
        }
        drawFood(g);
        drawSnake(g);
        drawScore(g);
    }

    private void drawFood(Graphics g) {
        g.setColor(Color.red);
        g.fillOval(food.x * UNIT_SIZE, food.y * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);
    }

    private void drawSnake(Graphics g) {
        g.setColor(Color.green);
        for (Point part : snakeParts) {
            g.fillRect(part.x * UNIT_SIZE, part.y * UNIT_SIZE, UNIT_SIZE, UNIT_SIZE);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.white);
        g.setFont(new Font("Ink Free", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Score: " + score, (WIDTH - metrics.stringWidth("Score: " + score)) / 2, g.getFont().getSize());
    }

    private void gameOver(Graphics g) {
        g.setColor(Color.red);
        g.setFont(new Font("Ink Free", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString("Game Over", (WIDTH - metrics.stringWidth("Game Over")) / 2, HEIGHT / 2);
    }

    public void checkCollision() {
        // Check if head collides with body
        Point head = snakeParts.get(0);
        for (int i = 1; i < snakeParts.size(); i++) {
            if (head.equals(snakeParts.get(i))) {
                running = false;
            }
        }
        // Check if head touches left border
        if (head.x < 0) {
            running = false;
        }
        // Check if head touches right border
        if (head.x >= WIDTH / UNIT_SIZE) {
            running = false;
        }
        // Check if head touches top border
        if (head.y < 0) {
            running = false;
        }
        // Check if head touches bottom border
        if (head.y >= HEIGHT / UNIT_SIZE) {
            running = false;
        }
        if (!running) {
            timer.stop();
        }
    }

    public void moveSnake(String direction) {
        this.direction = direction.charAt(0);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            updateGame();
        }
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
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
            }
        }
    }

    public boolean selfTest() {
        // Basic self-test to ensure the game can start and run
        startGame();
        if (!running) {
            return false;
        }
        // Simulate a move
        moveSnake("R");
        updateGame();
        if (gameOver) {
            return false;
        }
        // Check if score increments when eating food
        Point originalFood = food;
        snakeParts.add(new Point(food));
        updateGame();
        if (score != 1 || !food.equals(originalFood)) {
            return false;
        }
        // Reset game state
        startGame();
        return running && score == 0 && !gameOver;
    }
}