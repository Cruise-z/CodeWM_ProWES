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
    private static final int DELAY = 100;
    private static final int DOT_SIZE = 10;
    private static final int ALL_DOTS = 900;
    private static final int RAND_POS = 29;
    private static final int LEFT = 0;
    private static final int RIGHT = 1;
    private static final int UP = 2;
    private static final int DOWN = 3;

    private final int[][] gameBoard = new int[BOARD_WIDTH][BOARD_HEIGHT];
    private final List<Point> snakeDots = new ArrayList<>();
    private int apple_x;
    private int apple_y;
    private int dots;
    private int direction;
    private boolean inGame;
    private boolean gameOver;
    private int score;
    private Timer timer;

    public SnakeGame() {
        initGame();
    }

    private void initGame() {
        addKeyListener(new TAdapter());
        setBackground(Color.black);
        setFocusable(true);

        dots = 3;

        for (int z = 0; z < dots; z++) {
            snakeDots.add(new Point(50 - z * 10, 50));
        }

        locateApple();
        direction = RIGHT;
        inGame = true;
        gameOver = false;
        score = 0;

        timer = new Timer(DELAY, this);
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        doDrawing(g);
    }

    private void doDrawing(Graphics g) {
        if (inGame) {
            g.setColor(Color.red);
            g.fillOval(apple_x, apple_y, DOT_SIZE, DOT_SIZE);

            for (Point point : snakeDots) {
                g.setColor(Color.green);
                g.fillRect(point.x, point.y, DOT_SIZE, DOT_SIZE);
            }

            Toolkit.getDefaultToolkit().sync();

            g.setColor(Color.white);
            g.drawString("Score: " + score, 25, 25);
        } else {
            gameOver(g);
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

    private void checkApple() {
        Point head = snakeDots.get(0);
        if ((head.x == apple_x) && (head.y == apple_y)) {
            dots++;
            score += 10;
            locateApple();
        }
    }

    private void move() {
        for (int z = dots; z > 0; z--) {
            Point currentDot = snakeDots.get(z - 1);
            if (z == 0) {
                switch (direction) {
                    case LEFT:
                        currentDot.x -= DOT_SIZE;
                        break;
                    case RIGHT:
                        currentDot.x += DOT_SIZE;
                        break;
                    case UP:
                        currentDot.y -= DOT_SIZE;
                        break;
                    case DOWN:
                        currentDot.y += DOT_SIZE;
                        break;
                }
            } else {
                Point previousDot = snakeDots.get(z - 2);
                currentDot.setLocation(previousDot);
            }
        }
    }

    private void checkCollision() {
        Point head = snakeDots.get(0);

        for (int z = dots; z > 0; z--) {
            Point dot = snakeDots.get(z - 1);
            if ((z > 4) && (head.x == dot.x) && (head.y == dot.y)) {
                inGame = false;
                break;
            }
        }

        if (head.y >= BOARD_HEIGHT * DOT_SIZE) {
            inGame = false;
        }

        if (head.y < 0) {
            inGame = false;
        }

        if (head.x >= BOARD_WIDTH * DOT_SIZE) {
            inGame = false;
        }

        if (head.x < 0) {
            inGame = false;
        }

        if (!inGame) {
            timer.stop();
            gameOver = true;
        }
    }

    private void locateApple() {
        Random random = new Random();
        int r = random.nextInt(RAND_POS);
        apple_x = ((r * DOT_SIZE));

        r = random.nextInt(RAND_POS);
        apple_y = ((r * DOT_SIZE));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (inGame) {
            checkApple();
            checkCollision();
            move();
        }

        repaint();
    }

    private class TAdapter extends KeyAdapter {

        @Override
        public void keyPressed(KeyEvent e) {

            int key = e.getKeyCode();

            if ((key == KeyEvent.VK_LEFT) && (direction != RIGHT)) {
                direction = LEFT;
            }

            if ((key == KeyEvent.VK_RIGHT) && (direction != LEFT)) {
                direction = RIGHT;
            }

            if ((key == KeyEvent.VK_UP) && (direction != DOWN)) {
                direction = UP;
            }

            if ((key == KeyEvent.VK_DOWN) && (direction != UP)) {
                direction = DOWN;
            }
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame game = new SnakeGame();

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().add(game);
        frame.setSize(BOARD_WIDTH * DOT_SIZE, BOARD_HEIGHT * DOT_SIZE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Self-test the game logic
        boolean testResult = game.selfTest();
        System.out.println("Self-test result: " + testResult);
    }

    public void startGame() {
        initGame();
    }

    public void updateGame() {
        if (inGame) {
            checkApple();
            checkCollision();
            move();
        }
    }

    public void renderGame() {
        repaint();
    }

    public void checkCollision() {
        if (gameOver) {
            timer.stop();
        }
    }

    public void moveSnake(String direction) {
        switch (direction.toLowerCase()) {
            case "left":
                if (this.direction != RIGHT) {
                    this.direction = LEFT;
                }
                break;
            case "right":
                if (this.direction != LEFT) {
                    this.direction = RIGHT;
                }
                break;
            case "up":
                if (this.direction != DOWN) {
                    this.direction = UP;
                }
                break;
            case "down":
                if (this.direction != UP) {
                    this.direction = DOWN;
                }
                break;
        }
    }

    public void placeFood() {
        locateApple();
    }

    public boolean selfTest() {
        // Basic self-test: Check if the initial setup is correct
        return dots == 3 && apple_x >= 0 && apple_y >= 0 && direction == RIGHT && inGame && !gameOver && score == 0;
    }
}