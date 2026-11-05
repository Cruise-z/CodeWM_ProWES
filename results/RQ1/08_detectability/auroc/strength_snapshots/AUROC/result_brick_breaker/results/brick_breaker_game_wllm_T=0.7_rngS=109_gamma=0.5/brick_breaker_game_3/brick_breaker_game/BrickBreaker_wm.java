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
    private static final int PADDLE_HEIGHT = 20;
    private static final int BALL_SIZE = 20;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLS = 10;
    private static final int BRICK_WIDTH = (WIDTH - 20) / BRICK_COLS;
    private static final int BRICK_HEIGHT = 20;

    private int score = 0;
    private int lives = 3;
    private ArrayList<Brick> bricks = new ArrayList<>();
    private Paddle paddle;
    private Ball ball;
    private Timer timer;
    private boolean isRunning = false;

    public BrickBreaker() {
        initializeGame();
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);
        timer = new Timer(10, this);
        timer.start();
    }

    private void initializeGame() {
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 20);
        ball = new Ball(WIDTH / 2, HEIGHT / 2, -2, -2);

        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                bricks.add(new Brick(col * BRICK_WIDTH + 10, row * BRICK_HEIGHT + 40));
            }
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    public void startGame() {
        if (!isRunning) {
            isRunning = true;
            ball.resetBall();
            repaint();
        }
    }

    public void updateGame() {
        if (lives <= 0) {
            isRunning = false;
            return;
        }

        ball.move();
        checkCollisions();
    }

    public void drawGame(Graphics g) {
        // Draw bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                g.setColor(Color.BLUE);
                g.fillRect(brick.positionX, brick.positionY, BRICK_WIDTH, BRICK_HEIGHT);
                g.setColor(Color.WHITE);
                g.drawRect(brick.positionX, brick.positionY, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }

        // Draw paddle
        g.setColor(Color.GREEN);
        g.fillRect(paddle.positionX, paddle.positionY, PADDLE_WIDTH, PADDLE_HEIGHT);
        g.setColor(Color.WHITE);
        g.drawRect(paddle.positionX, paddle.positionY, PADDLE_WIDTH, PADDLE_HEIGHT);

        // Draw ball
        g.setColor(Color.RED);
        g.fillOval(ball.positionX, ball.positionY, BALL_SIZE, BALL_SIZE);
        g.setColor(Color.WHITE);
        g.drawOval(ball.positionX, ball.positionY, BALL_SIZE, BALL_SIZE);

        // Draw score and lives
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.setColor(Color.WHITE);
        g.drawString("Score: " + score, 20, 30);
        g.drawString("Lives: " + lives, WIDTH - 120, 30);
    }

    public void checkCollisions() {
        // Check collision with walls
        if (ball.positionX <= 0 || ball.positionX + BALL_SIZE >= WIDTH) {
            ball.velocityX *= -1;
        }
        if (ball.positionY <= 0) {
            ball.velocityY *= -1;
        }
        if (ball.positionY + BALL_SIZE >= HEIGHT) {
            lives--;
            ball.resetBall();
        }

        // Check collision with paddle
        if (ball.positionY + BALL_SIZE >= paddle.positionY && ball.positionY + BALL_SIZE <= paddle.positionY + PADDLE_HEIGHT &&
            ball.positionX + BALL_SIZE / 2 >= paddle.positionX && ball.positionX + BALL_SIZE / 2 <= paddle.positionX + PADDLE_WIDTH) {
            ball.bounce();
        }

        // Check collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.positionX + BALL_SIZE > brick.positionX &&
                ball.positionX < brick.positionX + BRICK_WIDTH &&
                ball.positionY + BALL_SIZE > brick.positionY &&
                ball.positionY < brick.positionY + BRICK_HEIGHT) {
                brick.isBroken = true;
                score += 10;
                ball.bounce();
            }
        }
    }

    public void restartGame() {
        score = 0;
        lives = 3;
        bricks.clear();
        initializeGame();
        startGame();
    }

    public void runTests() {
        // Placeholder for running tests
        System.out.println("Running tests...");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (isRunning) {
            updateGame();
            repaint();
        }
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
            case KeyEvent.VK_SPACE:
                if (!isRunning) {
                    startGame();
                }
                break;
            case KeyEvent.VK_R:
                restartGame();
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

    class Brick {
        int positionX;
        int positionY;
        boolean isBroken = false;

        Brick(int x, int y) {
            positionX = x;
            positionY = y;
        }
    }

    class Paddle {
        int positionX;
        int positionY;

        Paddle(int x, int y) {
            positionX = x;
            positionY = y;
        }

        void moveLeft() {
            if (positionX > 0) {
                positionX -= 20;
            }
        }

        void moveRight() {
            if (positionX < WIDTH - PADDLE_WIDTH) {
                positionX += 20;
            }
        }
    }

    class Ball {
        int positionX;
        int positionY;
        int velocityX;
        int velocityY;

        Ball(int x, int y, int vx, int vy) {
            positionX = x;
            positionY = y;
            velocityX = vx;
            velocityY = vy;
        }

        void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        void bounce() {
            velocityY *= -1;
        }

        void resetBall() {
            positionX = WIDTH / 2;
            positionY = HEIGHT / 2;
            velocityX = -2;
            velocityY = -2;
        }
    }
}