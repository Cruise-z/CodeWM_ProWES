import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;

public class BrickBreaker extends JPanel implements ActionListener, KeyListener {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 10;
    private static final int BALL_SIZE = 20;
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLS = 10;
    private static final int DELAY = 10;

    private int score = 0;
    private int lives = 3;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    public BrickBreaker() {
        initGame();
    }

    private void initGame() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        bricks = new ArrayList<>();
        for (int i = 0; i < BRICK_ROWS; i++) {
            for (int j = 0; j < BRICK_COLS; j++) {
                int x = j * (BRICK_WIDTH + 5) + 30;
                int y = i * (BRICK_HEIGHT + 5) + 50;
                bricks.add(new Brick(x, y));
            }
        }

        paddle = new Paddle((WIDTH - PADDLE_WIDTH) / 2, HEIGHT - 30);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        timer = new Timer(DELAY, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g.setColor(Color.RED);
                g.fillRect(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT);
            }
        }

        g.setColor(Color.GREEN);
        g.fillRect(paddle.getX(), paddle.getY(), PADDLE_WIDTH, PADDLE_HEIGHT);

        g.setColor(Color.YELLOW);
        g.fillOval(ball.getX(), ball.getY(), BALL_SIZE, BALL_SIZE);

        g.setColor(Color.WHITE);
        g.drawString("Score: " + score, 30, 20);
        g.drawString("Lives: " + lives, WIDTH - 100, 20);

        if (lives == 0) {
            g.setFont(new Font("Verdana", Font.BOLD, 30));
            g.drawString("Game Over", WIDTH / 2 - 80, HEIGHT / 2);
            timer.stop();
        }

        Toolkit.getDefaultToolkit().sync();
    }

    private void updateGame() {
        ball.move();

        if (ball.getX() <= 0 || ball.getX() >= WIDTH - BALL_SIZE) {
            ball.bounceX();
        }
        if (ball.getY() <= 0) {
            ball.bounceY();
        }
        if (ball.getY() >= HEIGHT - BALL_SIZE) {
            lives--;
            restartGame();
        }

        checkCollisions();
    }

    private void checkCollisions() {
        Rectangle ballRect = new Rectangle(ball.getX(), ball.getY(), BALL_SIZE, BALL_SIZE);
        Rectangle paddleRect = new Rectangle(paddle.getX(), paddle.getY(), PADDLE_WIDTH, PADDLE_HEIGHT);

        if (ballRect.intersects(paddleRect)) {
            ball.bounceY();
        }

        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                Rectangle brickRect = new Rectangle(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT);
                if (ballRect.intersects(brickRect)) {
                    brick.breakBrick();
                    score += 5;
                    ball.bounceY();
                }
            }
        }
    }

    private void restartGame() {
        ball = new Ball(WIDTH / 2, HEIGHT / 2);
    }

    public void runTests() {
        // Placeholder for running tests
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            paddle.moveRight();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Not used
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    class Brick {
        private int x;
        private int y;
        private boolean isBroken;

        public Brick(int x, int y) {
            this.x = x;
            this.y = y;
            this.isBroken = false;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public boolean isBroken() {
            return isBroken;
        }

        public void breakBrick() {
            isBroken = true;
        }
    }

    class Paddle {
        private int x;
        private int y;
        private int dx;

        public Paddle(int x, int y) {
            this.x = x;
            this.y = y;
            this.dx = 0;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public void moveLeft() {
            dx = -2;
            move();
        }

        public void moveRight() {
            dx = 2;
            move();
        }

        private void move() {
            x += dx;
            if (x <= 0) {
                x = 0;
            }
            if (x >= WIDTH - PADDLE_WIDTH) {
                x = WIDTH - PADDLE_WIDTH;
            }
        }
    }

    class Ball {
        private int x;
        private int y;
        private int dx;
        private int dy;

        public Ball(int x, int y) {
            this.x = x;
            this.y = y;
            this.dx = 2;
            this.dy = -2;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public void move() {
            x += dx;
            y += dy;
        }

        public void bounceX() {
            dx = -dx;
        }

        public void bounceY() {
            dy = -dy;
        }
    }
}