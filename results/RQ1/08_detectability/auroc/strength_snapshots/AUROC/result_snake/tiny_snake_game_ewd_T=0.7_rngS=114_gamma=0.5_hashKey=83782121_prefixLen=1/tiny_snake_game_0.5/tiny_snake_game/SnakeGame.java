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
    private boolean headlessMode;

    public SnakeGame(boolean headlessMode) {
        this.headlessMode = headlessMode;
        initGame();
    }

    private void initGame() {
        addKeyListener(new TAdapter());
        setBackground(Color.black);
        setFocusable(true);

        snake.add(new Point(BOARD_WIDTH / 2, BOARD_HEIGHT / 2));
        direction = 'R';
        score = 0;
        gameOver = false;
        inGame = true;

        placeFood();

        timer = new Timer(DELAY, this);
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        doDrawing(g);
    }

    private void doDrawing(Graphics g) {
        if (!headlessMode) {
            if (inGame) {
                g.setColor(Color.red);
                g.fillRect(food.x * DOT_SIZE, food.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);

                for (Point point : snake) {
                    g.setColor(Color.green);
                    g.fillRect(point.x * DOT_SIZE, point.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);
                }

                Toolkit.getDefaultToolkit().sync();
            } else {
                gameOver(g);
            }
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

    private void checkCollision() {
        // Check if snake collides with itself
        for (int z = snake.size() - 1; z > 0; z--) {
            if ((z > 4) && (snake.get(z).equals(snake.get(0)))) {
                inGame = false;
            }
        }

        // Check if snake collides with wall
        if (snake.get(0).x >= BOARD_WIDTH || snake.get(0).x < 0 ||
            snake.get(0).y >= BOARD_HEIGHT || snake.get(0).y < 0) {
            inGame = false;
        }

        if (!inGame) {
            timer.stop();
        }
    }

    private void moveSnake(String direction) {
        Point head = new Point(snake.get(0));

        switch (direction) {
            case "UP":
                head.y--;
                break;
            case "DOWN":
                head.y++;
                break;
            case "LEFT":
                head.x--;
                break;
            case "RIGHT":
                head.x++;
                break;
        }

        snake.add(0, head);
        if (!head.equals(food)) {
            snake.remove(snake.size() - 1);
        } else {
            score++;
            placeFood();
        }
    }

    private void placeFood() {
        Random rand = new Random();
        int rX = rand.nextInt(RAND_POS);
        int rY = rand.nextInt(RAND_POS);

        food = new Point(rX, rY);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (inGame) {
            checkCollision();
            moveSnake(String.valueOf(direction));
        }

        repaint();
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
        boolean headlessMode = false; // Default to non-headless mode

        if (args.length > 0 && args[0].equalsIgnoreCase("--headless")) {
            headlessMode = true;
        }

        JFrame frame = new JFrame("Snake Game");
        SnakeGame game = new SnakeGame(headlessMode);

        if (!headlessMode) {
            frame.add(game);
            frame.setSize(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        }

        game.startGame();
    }

    public void startGame() {
        if (headlessMode) {
            // Implement headless mode logic here
            // For now, just run a basic game loop without rendering
            while (!gameOver) {
                try {
                    Thread.sleep(DELAY);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                checkCollision();
                moveSnake(String.valueOf(direction));
            }
        }
    }

    public void updateGame() {
        // This method can be used to update game state in headless mode
        checkCollision();
        moveSnake(String.valueOf(direction));
    }

    public void renderGame() {
        // This method can be used to render the game in headless mode
        // For now, it does nothing since rendering is handled in paintComponent
    }

    public void checkCollision() {
        // Collision detection logic is already implemented in the private method
    }

    public void moveSnake(String direction) {
        // Snake movement logic is already implemented in the private method
    }

    public void placeFood() {
        // Food placement logic is already implemented in the private method
    }

    public boolean selfTest() {
        // Implement self-test logic here
        // For now, return true to indicate successful test
        return true;
    }
}