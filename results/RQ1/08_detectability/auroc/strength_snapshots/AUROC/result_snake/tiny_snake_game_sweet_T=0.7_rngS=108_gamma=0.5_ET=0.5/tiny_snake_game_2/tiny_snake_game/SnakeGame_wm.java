import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SnakeGame implements ActionListener {
    private static final int BOARD_WIDTH = 30;
    private static final int BOARD_HEIGHT = 30;
    private static final int DOT_SIZE = 10;
    private static final int ALL_DOTS = 900;
    private static final int RAND_POS = 29;
    private static final int DELAY = 140;

    private final int[][] gameBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
    private final List<Point> snake = new ArrayList<>();
    private Point food;
    private int score;
    private boolean gameOver;
    private char direction;
    private Timer timer;
    private boolean inGraphicsMode;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SnakeGame game = new SnakeGame();
            game.mainMenu();
        });
    }

    public void startGame() {
        snake.clear();
        snake.add(new Point(5, 5));
        direction = 'R';
        gameOver = false;
        score = 0;
        placeFood();
        if (inGraphicsMode) {
            JFrame frame = new JFrame("Snake Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE);
            frame.addKeyListener(new TAdapter());
            frame.getContentPane().add(this);
            frame.setVisible(true);
        }
        timer = new Timer(DELAY, this);
        timer.start();
    }

    public void updateGame() {
        if (!gameOver) {
            moveSnake(String.valueOf(direction));
            checkCollision();
        }
    }

    public void renderGame() {
        if (inGraphicsMode) {
            repaint();
        }
    }

    public void checkCollision() {
        // Check for collision with the snake itself
        for (int i = snake.size() - 1; i > 0; i--) {
            if (snake.get(i).equals(snake.get(0))) {
                gameOver = true;
            }
        }

        // Check for collision with the wall
        if (snake.get(0).x < 0 || snake.get(0).x >= BOARD_WIDTH || snake.get(0).y < 0 || snake.get(0).y >= BOARD_HEIGHT) {
            gameOver = true;
        }

        // Check for collision with the food
        if (snake.get(0).equals(food)) {
            score++;
            placeFood();
        }

        if (gameOver) {
            timer.stop();
        }
    }

    public void moveSnake(String direction) {
        Point head = snake.get(0);
        Point newHead = new Point(head);

        switch (direction) {
            case "U":
                newHead.y--;
                break;
            case "D":
                newHead.y++;
                break;
            case "L":
                newHead.x--;
                break;
            case "R":
                newHead.x++;
                break;
        }

        snake.add(0, newHead);
        snake.remove(snake.size() - 1);
    }

    public void placeFood() {
        Random random = new Random();
        int x = random.nextInt(RAND_POS + 1);
        int y = random.nextInt(RAND_POS + 1);
        food = new Point(x, y);
    }

    public boolean selfTest() {
        // Simple test to ensure the snake can move and grow when eating food
        startGame();
        moveSnake("R");
        moveSnake("R");
        moveSnake("R");
        food = new Point(5, 5); // Place food at the snake's head position
        updateGame(); // Snake should grow
        return snake.size() == 4;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        doDrawing(g);
    }

    private void doDrawing(Graphics g) {
        if (!gameOver) {
            g.setColor(Color.RED);
            g.fillRect(food.x * DOT_SIZE, food.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);

            for (Point dot : snake) {
                g.setColor(Color.GREEN);
                g.fillRect(dot.x * DOT_SIZE, dot.y * DOT_SIZE, DOT_SIZE, DOT_SIZE);
            }

            Toolkit.getDefaultToolkit().sync();
        } else {
            gameOverMessage(g);
        }
    }

    private void gameOverMessage(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = getFontMetrics(small);

        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (BOARD_WIDTH * DOT_SIZE - metr.stringWidth(msg)) / 2, BOARD_HEIGHT * DOT_SIZE / 2);
    }

    private void mainMenu() {
        String[] options = {"Play", "Headless Test"};
        int choice = JOptionPane.showOptionDialog(null, "Choose an option:", "Snake Game",
                JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
                null, options, options[0]);

        if (choice == 0) {
            inGraphicsMode = true;
            startGame();
        } else if (choice == 1) {
            inGraphicsMode = false;
            if (selfTest()) {
                System.out.println("Self-test passed.");
            } else {
                System.out.println("Self-test failed.");
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
            renderGame();
        }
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
}