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
    private static final int INITIAL_BALL_SPEED = 2;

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
    }

    private void initializeGame() {
        score = 0;
        lives = 3;
        bricks = new ArrayList<>();
        createBricks();
        paddle = new Paddle(WIDTH / 2, HEIGHT - 50);
        ball = new Ball(WIDTH / 2, HEIGHT / 2, INITIAL_BALL_SPEED, -INITIAL_BALL_SPEED);
        isRunning = true;
    }

    private void createBricks() {
        int brickWidth = (WIDTH - 20) / BRICK_COLS;
        int brickHeight = 20;
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int x = 10 + col * brickWidth;
                int y = 50 + row * brickHeight;
                bricks.add(new Brick(x, y, brickWidth, brickHeight));
            }
        }
    }

    public void startGame() {
        timer.start();
    }

    public void updateGame() {
        if (!isRunning) return;

        ball.move();
        checkCollisions();

        if (ball.getPositionY() > HEIGHT) {
            lives--;
            if (lives == 0) {
                isRunning = false;
                timer.stop();
                JOptionPane.showMessageDialog(this, "Game Over! Your score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
                restartGame();
            } else {
                ball.reset(WIDTH / 2, HEIGHT / 2, INITIAL_BALL_SPEED, -INITIAL_BALL_SPEED);
            }
        }
    }

    public void drawGame(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;

        // Draw bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g2d.setColor(Color.BLUE);
                g2d.fillRect(brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight());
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
        g2d.setFont(new Font("Arial", Font.BOLD, 20));
        g2d.drawString("Score: " + score, 20, 30);
        g2d.drawString("Lives: " + lives, WIDTH - 100, 30);
    }

    public void checkCollisions() {
        // Check collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken() && ball.intersects(brick)) {
                brick.breakBrick();
                score += 10;
                ball.bounce(brick);
                if (bricks.stream().noneMatch(Brick::isBroken)) {
                    isRunning = false;
                    timer.stop();
                    JOptionPane.showMessageDialog(this, "Congratulations! You won! Your score: " + score, "Victory!", JOptionPane.YES_NO_OPTION);
                    restartGame();
                }
            }
        }

        // Check collision with walls
        if (ball.getPositionX() <= 0 || ball.getPositionX() + BALL_SIZE >= WIDTH) {
            ball.bounceHorizontal();
        }
        if (ball.getPositionY() <= 0) {
            ball.bounceVertical();
        }

        // Check collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounce(paddle);
        }
    }

    public void restartGame() {
        initializeGame();
        timer.start();
    }

    public void runTests() {
        // Placeholder for self-tests
        System.out.println("Running tests...");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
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
        frame.setVisible(true);
        game.startGame();
    }

    class Brick {
        private int x;
        private int y;
        private int width;
        private int height;
        private boolean isBroken;

        public Brick(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.isBroken = false;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public int getWidth() {
            return width;
        }

        public int getHeight() {
            return height;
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
        private int speed;

        public Paddle(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.speed = 10;
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public void moveLeft() {
            if (positionX - speed > 0) {
                positionX -= speed;
            }
        }

        public void moveRight() {
            if (positionX + speed + PADDLE_WIDTH < WIDTH) {
                positionX += speed;
            }
        }
    }

    class Ball {
        private int positionX;
        private int positionY;
        private int velocityX;
        private int velocityY;

        public Ball(int x, int y, int velocityX, int velocityY) {
            this.positionX = x;
            this.positionY = y;
            this.velocityX = velocityX;
            this.velocityY = velocityY;
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public void reset(int x, int y, int velocityX, int velocityY) {
            this.positionX = x;
            this.positionY = y;
            this.velocityX = velocityX;
            this.velocityY = velocityY;
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void bounceHorizontal() {
            velocityX *= -1;
        }

        public void bounceVertical() {
            velocityY *= -1;
        }

        public void bounce(Brick brick) {
            if (velocityX > 0 && positionX + BALL_SIZE > brick.getX() || velocityX < 0 && positionX < brick.getX() + brick.getWidth()) {
                bounceHorizontal();
            } else {
                bounceVertical();
            }
        }

        public void bounce(Paddle paddle) {
            if (velocityX > 0 && positionX + BALL_SIZE > paddle.getPositionX() || velocityX < 0 && positionX < paddle.getPositionX() + PADDLE_WIDTH) {
                bounceHorizontal();
            }
            bounceVertical();
        }

        public boolean intersects(Rectangle rect) {
            return new Rectangle(positionX, positionY, BALL_SIZE, BALL_SIZE).intersects(rect);
        }
    }
}