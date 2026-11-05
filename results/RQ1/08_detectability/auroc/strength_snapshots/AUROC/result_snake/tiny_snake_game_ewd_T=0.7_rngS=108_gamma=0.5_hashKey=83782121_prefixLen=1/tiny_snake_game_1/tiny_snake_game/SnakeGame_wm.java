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
    private static final int BOARD_WIDTH = 30;
    private static final int BOARD_HEIGHT = 30;
    private static final int DOT_SIZE = 10;
    private static final int ALL_DOTS = 900;
    private static final int RAND_POS = 29;
    private static final int DELAY = 140;

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private int score;
    private boolean gameOver;
    private char direction;
    private Timer timer;
    private boolean inGame;

    public SnakeGame() {
        initGame();
    }

    private void initGame() {
        addKeyListener(new TAdapter());
        setBackground(Color.black);
        setFocusable(true);

        snake.add(new Point(50, 50));
        direction = 'R';
        inGame = true;
        gameOver = false;
        score = 0;
        placeFood();

        timer = new Timer(DELAY, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        doDrawing(g);
    }

    private void doDrawing(Graphics g) {
        if (inGame) {
            drawFood(g);
            drawSnake(g);
            Toolkit.getDefaultToolkit().sync();
        } else {
            gameOver(g);
        }
    }

    private void drawFood(Graphics g) {
        g.setColor(Color.red);
        g.fillOval(food.x, food.y, DOT_SIZE, DOT_SIZE);
    }

    private void drawSnake(Graphics g) {
        g.setColor(Color.green);
        for (Point point : snake) {
            g.fillRect(point.x, point.y, DOT_SIZE, DOT_SIZE);
        }
    }

    private void gameOver(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.white);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * DOT_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * DOT_SIZE / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (inGame) {
            checkCollision();
            moveSnake(direction);
            checkFood();
        }

        repaint();
    }

    private void checkCollision() {
        // Check if snake collides with itself
        for (int i = snake.size() - 1; i > 0; i--) {
            if ((i > 4) && (snake.get(0).equals(snake.get(i)))) {
                inGame = false;
            }
        }

        // Check if snake collides with the wall
        if (snake.get(0).x >= BOARD_WIDTH * DOT_SIZE) {
            inGame = false;
        }
        if (snake.get(0).y >= BOARD_HEIGHT * DOT_SIZE) {
            inGame = false;
        }
        if (snake.get(0).x < 0) {
            inGame = false;
        }
        if (snake.get(0).y < 0) {
            inGame = false;
        }

        if (!inGame) {
            timer.stop();
        }
    }

    private void moveSnake(char direction) {
        Point head = new Point(snake.get(0));

        switch (direction) {
            case 'U':
                head.y -= DOT_SIZE;
                break;
            case 'D':
                head.y += DOT_SIZE;
                break;
            case 'L':
                head.x -= DOT_SIZE;
                break;
            case 'R':
                head.x += DOT_SIZE;
                break;
        }

        snake.add(0, head);
        snake.remove(snake.size() - 1);
    }

    private void checkFood() {
        if (snake.get(0).equals(food)) {
            score++;
            placeFood();
            snake.add(new Point(-1, -1)); // Add extra segment
        }
    }

    private void placeFood() {
        Random random = new Random();
        int randX = (random.nextInt(RAND_POS) * DOT_SIZE);
        int randY = (random.nextInt(RAND_POS) * DOT_SIZE);
        food = new Point(randX, randY);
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
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Self-test the game logic
        if (!game.selfTest()) {
            System.err.println("Self-test failed.");
        }
    }

    public void startGame() {
        initGame();
    }

    public void updateGame() {
        checkCollision();
        moveSnake(direction);
        checkFood();
    }

    public void renderGame() {
        repaint();
    }

    public void checkCollision() {
        // This method is already implemented in actionPerformed
    }

    public void moveSnake(String direction) {
        this.direction = direction.charAt(0);
        moveSnake(this.direction);
    }

    public void placeFood() {
        placeFood();
    }

    public boolean selfTest() {
        // Simple self-test to ensure basic functionality
        initGame();
        placeFood();
        moveSnake('R');
        return !snake.isEmpty() && food != null && inGame;
    }
}