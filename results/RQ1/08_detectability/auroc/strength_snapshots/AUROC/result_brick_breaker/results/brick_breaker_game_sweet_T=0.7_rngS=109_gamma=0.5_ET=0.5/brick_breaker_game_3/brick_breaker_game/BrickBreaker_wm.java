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

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setResizable(false);
    }

    public BrickBreaker() {
        initializeGame();
        setFocusable(true);
        addKeyListener(this);
        timer = new Timer(10, this);
        timer.start();
    }

    private void initializeGame() {
        score = 0;
        lives = 3;
        bricks.clear();
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                bricks.add(new Brick(col * BRICK_WIDTH + 10, row * BRICK_HEIGHT + 50));
            }
        }
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2 - BALL_SIZE / 2, HEIGHT / 2 - BALL_SIZE / 2);
    }

    public void startGame() {
        timer.start();
    }

    public void updateGame() {
        ball.move();
        checkCollisions();
        if (lives <= 0) {
            restartGame();
        }
    }

    public void drawGame(Graphics g) {
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, WIDTH, HEIGHT);

        g.setColor(Color.BLUE);
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                g.fillRect(brick.positionX, brick.positionY, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }

        g.setColor(Color.GREEN);
        g.fillRect(paddle.positionX, paddle.positionY, PADDLE_WIDTH, PADDLE_HEIGHT);

        g.setColor(Color.RED);
        g.fillOval(ball.positionX, ball.positionY, BALL_SIZE, BALL_SIZE);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 24));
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
            ball.resetPosition();
        }

        // Check collision with paddle
        if (ball.positionY + BALL_SIZE >= paddle.positionY &&
            ball.positionX + BALL_SIZE / 2 >= paddle.positionX &&
            ball.positionX + BALL_SIZE / 2 <= paddle.positionX + PADDLE_WIDTH) {
            ball.bounce();
        }

        // Check collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.positionY + BALL_SIZE > brick.positionY &&
                ball.positionY < brick.positionY + BRICK_HEIGHT &&
                ball.positionX + BALL_SIZE > brick.positionX &&
                ball.positionX < brick.positionX + BRICK_WIDTH) {
                brick.breakBrick();
                score += 10;
                ball.bounce();
            }
        }
    }

    public void restartGame() {
        initializeGame();
    }

    public void runTests() {
        // Placeholder for tests
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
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

    class Brick {
        int positionX;
        int positionY;
        boolean isBroken = false;

        Brick(int x, int y) {
            positionX = x;
            positionY = y;
        }

        void breakBrick() {
            isBroken = true;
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
                positionX -= 10;
            }
        }

        void moveRight() {
            if (positionX + PADDLE_WIDTH < WIDTH) {
                positionX += 10;
            }
        }
    }

    class Ball {
        int positionX;
        int positionY;
        int velocityX = 2;
        int velocityY = 2;

        Ball(int x, int y) {
            positionX = x;
            positionY = y;
        }

        void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        void bounce() {
            velocityY *= -1;
        }

        void resetPosition() {
            positionX = WIDTH / 2 - BALL_SIZE / 2;
            positionY = HEIGHT / 2 - BALL_SIZE / 2;
            velocityX = 2;
            velocityY = 2;
        }
    }
}