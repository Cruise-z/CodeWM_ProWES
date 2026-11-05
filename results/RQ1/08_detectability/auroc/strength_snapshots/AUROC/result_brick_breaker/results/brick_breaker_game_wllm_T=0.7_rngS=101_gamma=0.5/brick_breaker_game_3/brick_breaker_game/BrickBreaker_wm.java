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
    private static final int PADDLE_HEIGHT = 20;
    private static final int BALL_SIZE = 20;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLS = 10;
    private static final int BRICK_WIDTH = (WIDTH - 20) / BRICK_COLS;
    private static final int BRICK_HEIGHT = 20;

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
        timer = new Timer(10, this);
        timer.start();
    }

    private void initializeGame() {
        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        for (int i = 0; i < BRICK_ROWS; i++) {
            for (int j = 0; j < BRICK_COLS; j++) {
                bricks.add(new Brick(j * BRICK_WIDTH + 10, i * BRICK_HEIGHT + 50));
            }
        }
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 20);
        ball = new Ball(WIDTH / 2, HEIGHT / 2, 2, -2);
    }

    public void startGame() {
        timer.start();
    }

    public void updateGame() {
        ball.move();
        checkCollisions();
        repaint();
    }

    public void drawGame(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g2d.setColor(Color.BLUE);
                g2d.fillRect(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT);
                g2d.setColor(Color.BLACK);
                g2d.drawRect(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT);
            }
        }

        // Draw paddle
        g2d.setColor(Color.GREEN);
        g2d.fillRect(paddle.getPositionX(), paddle.getPositionY(), PADDLE_WIDTH, PADDLE_HEIGHT);

        // Draw ball
        g2d.setColor(Color.RED);
        g2d.fillOval(ball.getPositionX(), ball.getPositionY(), BALL_SIZE, BALL_SIZE);

        // Draw score and lives
        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Arial", Font.BOLD, 24));
        g2d.drawString("Score: " + score, 20, 30);
        g2d.drawString("Lives: " + lives, WIDTH - 120, 30);
    }

    public void checkCollisions() {
        // Check ball collision with walls
        if (ball.getPositionX() <= 0 || ball.getPositionX() >= WIDTH - BALL_SIZE) {
            ball.bounceX();
        }
        if (ball.getPositionY() <= 0) {
            ball.bounceY();
        }
        if (ball.getPositionY() >= HEIGHT - BALL_SIZE) {
            lives--;
            if (lives == 0) {
                timer.stop();
                JOptionPane.showMessageDialog(this, "Game Over! Your Score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
                restartGame();
            } else {
                ball.reset(WIDTH / 2, HEIGHT / 2, 2, -2);
            }
        }

        // Check ball collision with paddle
        Rectangle ballRect = new Rectangle(ball.getPositionX(), ball.getPositionY(), BALL_SIZE, BALL_SIZE);
        Rectangle paddleRect = new Rectangle(paddle.getPositionX(), paddle.getPositionY(), PADDLE_WIDTH, PADDLE_HEIGHT);
        if (ballRect.intersects(paddleRect)) {
            ball.bounceY();
        }

        // Check ball collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                Rectangle brickRect = new Rectangle(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT);
                if (ballRect.intersects(brickRect)) {
                    brick.breakBrick();
                    score += 10;
                    ball.bounceY();
                    if (bricks.stream().noneMatch(Brick::isBroken)) {
                        JOptionPane.showMessageDialog(this, "Congratulations! You won! Your Score: " + score, "Win", JOptionPane.YES_NO_OPTION);
                        restartGame();
                    }
                }
            }
        }
    }

    public void restartGame() {
        initializeGame();
        timer.start();
    }

    public void runTests() {
        // Placeholder for running tests
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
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
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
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
        private int positionX;
        private int positionY;

        public Paddle(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public void moveLeft() {
            if (positionX > 0) {
                positionX -= 20;
            }
        }

        public void moveRight() {
            if (positionX < WIDTH - PADDLE_WIDTH) {
                positionX += 20;
            }
        }
    }

    class Ball {
        private int positionX;
        private int positionY;
        private int velocityX;
        private int velocityY;

        public Ball(int positionX, int positionY, int velocityX, int velocityY) {
            this.positionX = positionX;
            this.positionY = positionY;
            this.velocityX = velocityX;
            this.velocityY = velocityY;
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void bounceX() {
            velocityX *= -1;
        }

        public void bounceY() {
            velocityY *= -1;
        }

        public void reset(int x, int y, int vx, int vy) {
            positionX = x;
            positionY = y;
            velocityX = vx;
            velocityY = vy;
        }
    }
}