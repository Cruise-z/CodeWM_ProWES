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
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLS = 10;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 20;
    private static final int BALL_SIZE = 20;
    private static final int DELAY = 10;

    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    public BrickBreaker() {
        initializeGame();
        addKeyListener(this);
        setFocusable(true);
        setFocusTraversalKeysEnabled(false);
        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void initializeGame() {
        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 20);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                bricks.add(new Brick(col * (WIDTH / BRICK_COLS), row * 20 + 50));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
        if (lives == 0) {
            g.setColor(Color.RED);
            g.setFont(new Font("Serif", Font.BOLD, 48));
            g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
        } else if (bricks.isEmpty()) {
            g.setColor(Color.GREEN);
            g.setFont(new Font("Serif", Font.BOLD, 48));
            g.drawString("You Win!", WIDTH / 2 - 100, HEIGHT / 2);
        }
    }

    private void drawGame(Graphics g) {
        paddle.draw(g);
        ball.draw(g);
        for (Brick brick : bricks) {
            brick.draw(g);
        }
        g.setColor(Color.BLACK);
        g.setFont(new Font("Serif", Font.BOLD, 24));
        g.drawString("Score: " + score, 20, 30);
        g.drawString("Lives: " + lives, WIDTH - 120, 30);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        repaint();
    }

    private void updateGame() {
        ball.move();
        if (ball.getPositionY() > HEIGHT) {
            lives--;
            if (lives > 0) {
                restartGame();
            }
        }
    }

    private void checkCollisions() {
        Rectangle ballRect = ball.getBounds();
        Rectangle paddleRect = paddle.getBounds();

        if (ballRect.intersects(paddleRect)) {
            ball.bounce(true, false);
        }

        for (Brick brick : new ArrayList<>(bricks)) {
            Rectangle brickRect = brick.getBounds();
            if (ballRect.intersects(brickRect)) {
                bricks.remove(brick);
                score += 10;
                ball.bounce(ballRect.x < brickRect.x || ballRect.x > brickRect.x + brickRect.width,
                            ballRect.y < brickRect.y || ballRect.y > brickRect.y + brickRect.height);
                break;
            }
        }
    }

    private void restartGame() {
        ball.setPosition(WIDTH / 2, HEIGHT / 2);
        paddle.setPosition(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 20);
    }

    public void runTests() {
        // Placeholder for tests
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT:
                paddle.moveLeft();
                break;
            case KeyEvent.VK_RIGHT:
                paddle.moveRight();
                break;
            default:
                break;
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
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    class Brick {
        private static final int BRICK_WIDTH = WIDTH / BRICK_COLS;
        private static final int BRICK_HEIGHT = 20;
        private int x;
        private int y;
        private boolean isBroken;

        Brick(int x, int y) {
            this.x = x;
            this.y = y;
            this.isBroken = false;
        }

        void draw(Graphics g) {
            if (!isBroken) {
                g.setColor(Color.BLUE);
                g.fillRect(x, y, BRICK_WIDTH, BRICK_HEIGHT);
                g.setColor(Color.BLACK);
                g.drawRect(x, y, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }

        Rectangle getBounds() {
            return new Rectangle(x, y, BRICK_WIDTH, BRICK_HEIGHT);
        }

        void breakBrick() {
            isBroken = true;
        }
    }

    class Paddle {
        private int x;
        private int y;
        private static final int MOVEMENT_SPEED = 10;

        Paddle(int x, int y) {
            this.x = x;
            this.y = y;
        }

        void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(x, y, PADDLE_WIDTH, PADDLE_HEIGHT);
        }

        void moveLeft() {
            if (x > 0) {
                x -= MOVEMENT_SPEED;
            }
        }

        void moveRight() {
            if (x < WIDTH - PADDLE_WIDTH) {
                x += MOVEMENT_SPEED;
            }
        }

        Rectangle getBounds() {
            return new Rectangle(x, y, PADDLE_WIDTH, PADDLE_HEIGHT);
        }

        void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    class Ball {
        private int x;
        private int y;
        private int velocityX;
        private int velocityY;

        Ball(int x, int y) {
            this.x = x;
            this.y = y;
            this.velocityX = 2;
            this.velocityY = -2;
        }

        void draw(Graphics g) {
            g.setColor(Color.RED);
            g.fillOval(x, y, BALL_SIZE, BALL_SIZE);
        }

        void move() {
            x += velocityX;
            y += velocityY;

            if (x <= 0 || x >= WIDTH - BALL_SIZE) {
                velocityX = -velocityX;
            }
            if (y <= 0) {
                velocityY = -velocityY;
            }
        }

        void bounce(boolean horizontal, boolean vertical) {
            if (horizontal) {
                velocityX = -velocityX;
            }
            if (vertical) {
                velocityY = -velocityY;
            }
        }

        Rectangle getBounds() {
            return new Rectangle(x, y, BALL_SIZE, BALL_SIZE);
        }

        void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }

        int getPositionX() {
            return x;
        }

        int getPositionY() {
            return y;
        }
    }
}