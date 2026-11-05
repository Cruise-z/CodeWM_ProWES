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
    private static final int INITIAL_LIVES = 3;

    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;
    private boolean isRunning;

    public BrickBreaker() {
        initializeGame();
        addKeyListener(this);
        setFocusable(true);
        setFocusTraversalKeysEnabled(false);
        timer = new Timer(10, this);
        timer.start();
    }

    private void initializeGame() {
        score = 0;
        lives = INITIAL_LIVES;
        bricks = new ArrayList<>();
        paddle = new Paddle(WIDTH / 2, HEIGHT - 40);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                bricks.add(new Brick(col * BRICK_WIDTH + 10, row * BRICK_HEIGHT + 40));
            }
        }
        isRunning = true;
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    public void startGame() {
        initializeGame();
        timer.start();
    }

    public void updateGame() {
        if (!isRunning) return;

        ball.move();
        checkCollisions();
        repaint();

        if (lives <= 0) {
            JOptionPane.showMessageDialog(this, "Game Over! Your Score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
            restartGame();
        } else if (bricks.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Congratulations! You won! Your Score: " + score, "Congratulations", JOptionPane.YES_NO_OPTION);
            restartGame();
        }
    }

    public void drawGame(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;

        // Draw bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                g2d.setColor(Color.BLUE);
                g2d.fillRect(brick.positionX, brick.positionY, BRICK_WIDTH, BRICK_HEIGHT);
                g2d.setColor(Color.BLACK);
                g2d.drawRect(brick.positionX, brick.positionY, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }

        // Draw paddle
        g2d.setColor(Color.GREEN);
        g2d.fillRect(paddle.positionX, paddle.positionY, PADDLE_WIDTH, PADDLE_HEIGHT);

        // Draw ball
        g2d.setColor(Color.RED);
        g2d.fillOval(ball.positionX, ball.positionY, BALL_SIZE, BALL_SIZE);

        // Draw score and lives
        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Arial", Font.BOLD, 20));
        g2d.drawString("Score: " + score, 20, 20);
        g2d.drawString("Lives: " + lives, WIDTH - 120, 20);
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
        Rectangle ballRect = new Rectangle(ball.positionX, ball.positionY, BALL_SIZE, BALL_SIZE);
        Rectangle paddleRect = new Rectangle(paddle.positionX, paddle.positionY, PADDLE_WIDTH, PADDLE_HEIGHT);
        if (ballRect.intersects(paddleRect)) {
            ball.bounce();
        }

        // Check collision with bricks
        for (Brick brick : new ArrayList<>(bricks)) {
            Rectangle brickRect = new Rectangle(brick.positionX, brick.positionY, BRICK_WIDTH, BRICK_HEIGHT);
            if (ballRect.intersects(brickRect)) {
                brick.breakBrick();
                bricks.remove(brick);
                score += 10;
                ball.bounce();
            }
        }
    }

    public void restartGame() {
        initializeGame();
        repaint();
    }

    public void runTests() {
        // Placeholder for tests
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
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
            if (positionX + PADDLE_WIDTH < WIDTH) {
                positionX += 20;
            }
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
            velocityY = 2;
        }

        void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        void bounce() {
            velocityY *= -1;
        }

        void resetPosition() {
            positionX = WIDTH / 2;
            positionY = HEIGHT / 2;
            velocityX = 2;
            velocityY = 2;
        }
    }
}