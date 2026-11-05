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
    private static final int BALL_SPEED_X = 2;
    private static final int BALL_SPEED_Y = 3;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLUMNS = 10;
    private static final int BRICK_WIDTH = 70;
    private static final int BRICK_HEIGHT = 20;
    private static final int BRICK_PADDING = 10;
    private static final int TIMER_DELAY = 10;

    private int score = 0;
    private int lives = 3;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    public BrickBreaker() {
        initializeGame();
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);
    }

    private void initializeGame() {
        bricks = new ArrayList<>();
        for (int i = 0; i < BRICK_ROWS; i++) {
            for (int j = 0; j < BRICK_COLUMNS; j++) {
                int brickX = BRICK_PADDING + (BRICK_WIDTH + BRICK_PADDING) * j;
                int brickY = BRICK_PADDING + (BRICK_HEIGHT + BRICK_PADDING) * i;
                bricks.add(new Brick(brickX, brickY, BRICK_WIDTH, BRICK_HEIGHT));
            }
        }
        paddle = new Paddle((WIDTH - PADDLE_WIDTH) / 2, HEIGHT - PADDLE_HEIGHT - BRICK_PADDING, PADDLE_WIDTH, PADDLE_HEIGHT);
        ball = new Ball(WIDTH / 2, HEIGHT / 2, BALL_DIAMETER, BALL_SPEED_X, BALL_SPEED_Y);
        timer = new Timer(TIMER_DELAY, this);
    }

    public void startGame() {
        timer.start();
    }

    public void updateGame() {
        ball.move();
        checkCollisions();
    }

    public void drawGame() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBricks(g);
        drawPaddle(g);
        drawBall(g);
        drawScoreAndLives(g);
    }

    private void drawBricks(Graphics g) {
        g.setColor(Color.BLUE);
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g.fillRect(brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight());
            }
        }
    }

    private void drawPaddle(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(paddle.getX(), paddle.getY(), paddle.getWidth(), paddle.getHeight());
    }

    private void drawBall(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(ball.getX(), ball.getY(), ball.getDiameter(), ball.getDiameter());
    }

    private void drawScoreAndLives(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 18));
        g.drawString("Score: " + score, 10, 20);
        g.drawString("Lives: " + lives, WIDTH - 100, 20);
    }

    public void checkCollisions() {
        checkBallCollisionWithPaddle();
        checkBallCollisionWithBricks();
        checkBallCollisionWithWalls();
    }

    private void checkBallCollisionWithPaddle() {
        if (ball.intersects(paddle)) {
            ball.setVelocityY(-ball.getVelocityY());
        }
    }

    private void checkBallCollisionWithBricks() {
        for (Brick brick : bricks) {
            if (!brick.isBroken() && ball.intersects(brick)) {
                brick.breakBrick();
                ball.bounce(brick);
                score += 10;
            }
        }
    }

    private void checkBallCollisionWithWalls() {
        if (ball.getX() <= 0 || ball.getX() >= WIDTH - ball.getDiameter()) {
            ball.setVelocityX(-ball.getVelocityX());
        }
        if (ball.getY() <= 0) {
            ball.setVelocityY(-ball.getVelocityY());
        }
        if (ball.getY() >= HEIGHT - ball.getDiameter()) {
            lives--;
            if (lives > 0) {
                resetBall();
            } else {
                timer.stop();
                JOptionPane.showMessageDialog(this, "Game Over! Your score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
                restartGame();
            }
        }
    }

    private void resetBall() {
        ball.setX(WIDTH / 2);
        ball.setY(HEIGHT / 2);
    }

    public void restartGame() {
        initializeGame();
        score = 0;
        lives = 3;
        timer.start();
    }

    public void runTests() {
        // Implement test cases here
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        drawGame();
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
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.startGame();
    }

    private class Brick {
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

        public void breakBrick() {
            isBroken = true;
        }

        public boolean isBroken() {
            return isBroken;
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

        public Rectangle getBounds() {
            return new Rectangle(x, y, width, height);
        }

        public boolean intersects(Ball ball) {
            return getBounds().intersects(ball.getBounds());
        }
    }

    private class Paddle {
        private int x;
        private int y;
        private int width;
        private int height;

        public Paddle(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
        }

        public void moveLeft() {
            if (x > 0) {
                x -= 10;
            }
        }

        public void moveRight() {
            if (x < WIDTH - width) {
                x += 10;
            }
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

        public Rectangle getBounds() {
            return new Rectangle(x, y, width, height);
        }
    }

    private class Ball {
        private int x;
        private int y;
        private int diameter;
        private int velocityX;
        private int velocityY;

        public Ball(int x, int y, int diameter, int velocityX, int velocityY) {
            this.x = x;
            this.y = y;
            this.diameter = diameter;
            this.velocityX = velocityX;
            this.velocityY = velocityY;
        }

        public void move() {
            x += velocityX;
            y += velocityY;
        }

        public void bounce(Brick brick) {
            Rectangle ballBounds = getBounds();
            Rectangle brickBounds = brick.getBounds();

            if (ballBounds.intersects(brickBounds)) {
                if (ballBounds.getMaxX() <= brickBounds.getX() || ballBounds.getX() >= brickBounds.getMaxX()) {
                    velocityX = -velocityX;
                } else {
                    velocityY = -velocityY;
                }
            }
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public int getDiameter() {
            return diameter;
        }

        public int getVelocityX() {
            return velocityX;
        }

        public int getVelocityY() {
            return velocityY;
        }

        public void setVelocityX(int velocityX) {
            this.velocityX = velocityX;
        }

        public void setVelocityY(int velocityY) {
            this.velocityY = velocityY;
        }

        public Rectangle getBounds() {
            return new Rectangle(x, y, diameter, diameter);
        }

        public boolean intersects(Paddle paddle) {
            return getBounds().intersects(paddle.getBounds());
        }
    }
}