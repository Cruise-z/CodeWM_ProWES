import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;

public class BrickBreaker extends JPanel implements KeyListener, ActionListener {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 10;
    private static final int BALL_DIAMETER = 20;
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLUMNS = 10;
    private static final int DELAY = 10;

    private Timer timer;
    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;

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
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2 - BALL_DIAMETER / 2, HEIGHT / 2 - BALL_DIAMETER / 2);

        int brickXOffset = (WIDTH - (BRICK_COLUMNS * BRICK_WIDTH)) / 2;
        int brickYOffset = 50;

        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLUMNS; col++) {
                bricks.add(new Brick(brickXOffset + col * BRICK_WIDTH, brickYOffset + row * BRICK_HEIGHT));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;

        // Draw bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                g2d.setColor(Color.RED);
                g2d.fillRect(brick.positionX, brick.positionY, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }

        // Draw paddle
        g2d.setColor(Color.BLUE);
        g2d.fillRect(paddle.positionX, HEIGHT - PADDLE_HEIGHT - 10, PADDLE_WIDTH, PADDLE_HEIGHT);

        // Draw ball
        g2d.setColor(Color.GREEN);
        g2d.fillOval(ball.positionX, ball.positionY, BALL_DIAMETER, BALL_DIAMETER);

        // Draw score
        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Arial", Font.BOLD, 24));
        g2d.drawString("Score: " + score, 20, 30);

        // Draw lives
        g2d.drawString("Lives: " + lives, WIDTH - 100, 30);

        // Game over condition
        if (lives == 0) {
            g2d.setFont(new Font("Arial", Font.BOLD, 48));
            g2d.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
            timer.stop();
        }

        // Win condition
        if (bricks.stream().allMatch(brick -> brick.isBroken)) {
            g2d.setFont(new Font("Arial", Font.BOLD, 48));
            g2d.drawString("You Win!", WIDTH / 2 - 100, HEIGHT / 2);
            timer.stop();
        }
    }

    private void updateGame() {
        ball.move();

        if (ball.positionX <= 0 || ball.positionX >= WIDTH - BALL_DIAMETER) {
            ball.bounceX();
        }

        if (ball.positionY <= 0) {
            ball.bounceY();
        }

        if (ball.positionY >= HEIGHT - BALL_DIAMETER) {
            lives--;
            ball.resetPosition();
            paddle.resetPosition();
        }

        checkCollisions();
    }

    private void checkCollisions() {
        // Check collision with paddle
        if (ball.positionY + BALL_DIAMETER >= HEIGHT - PADDLE_HEIGHT - 10 &&
            ball.positionX + BALL_DIAMETER >= paddle.positionX &&
            ball.positionX <= paddle.positionX + PADDLE_WIDTH) {
            ball.bounceY();
        }

        // Check collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.positionX + BALL_DIAMETER > brick.positionX &&
                ball.positionX < brick.positionX + BRICK_WIDTH &&
                ball.positionY + BALL_DIAMETER > brick.positionY &&
                ball.positionY < brick.positionY + BRICK_HEIGHT) {
                brick.breakBrick();
                ball.bounceY();
                score += 10;
            }
        }
    }

    private void restartGame() {
        initializeGame();
        timer.start();
    }

    private void runTests() {
        // Placeholder for self-testing
        System.out.println("Running tests...");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        if (key == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        } else if (key == KeyEvent.VK_RIGHT) {
            paddle.moveRight();
        } else if (key == KeyEvent.VK_SPACE) {
            restartGame();
        } else if (key == KeyEvent.VK_T) {
            runTests();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Not used
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
    }

    class Brick {
        int positionX;
        int positionY;
        boolean isBroken;

        Brick(int x, int y) {
            positionX = x;
            positionY = y;
            isBroken = false;
        }

        void breakBrick() {
            isBroken = true;
        }
    }

    class Paddle {
        int positionX;

        Paddle(int x, int y) {
            positionX = x;
        }

        void moveLeft() {
            if (positionX > 0) {
                positionX -= 10;
            }
        }

        void moveRight() {
            if (positionX < WIDTH - PADDLE_WIDTH) {
                positionX += 10;
            }
        }

        void resetPosition() {
            positionX = WIDTH / 2 - PADDLE_WIDTH / 2;
        }
    }

    class Ball {
        int positionX;
        int positionY;
        int velocityX;
        int velocityY;

        Ball(int x, int y) {
            positionX = x;
            positionY = y;
            velocityX = 2;
            velocityY = -2;
        }

        void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        void bounceX() {
            velocityX = -velocityX;
        }

        void bounceY() {
            velocityY = -velocityY;
        }

        void resetPosition() {
            positionX = WIDTH / 2 - BALL_DIAMETER / 2;
            positionY = HEIGHT / 2 - BALL_DIAMETER / 2;
            velocityX = 2;
            velocityY = -2;
        }
    }
}