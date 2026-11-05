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
    private static final int BALL_SPEED = 5;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLS = 10;
    private static final int BRICK_WIDTH = (WIDTH - 100) / BRICK_COLS;
    private static final int BRICK_HEIGHT = 20;

    private Timer timer;
    private int score = 0;
    private int lives = 3;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;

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
            for (int j = 0; j < BRICK_COLS; j++) {
                bricks.add(new Brick(j * BRICK_WIDTH + 50, i * BRICK_HEIGHT + 50));
            }
        }
        paddle = new Paddle((WIDTH - PADDLE_WIDTH) / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);
        timer = new Timer(1000 / 60, this); // 60 FPS
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        drawBricks(g);
        drawPaddle(g);
        drawBall(g);
        drawScoreAndLives(g);
    }

    private void drawBricks(Graphics g) {
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g.setColor(Color.RED);
                g.fillRect(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }

    private void drawPaddle(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(paddle.getPositionX(), paddle.getPositionY(), PADDLE_WIDTH, PADDLE_HEIGHT);
    }

    private void drawBall(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(ball.getPositionX(), ball.getPositionY(), BALL_DIAMETER, BALL_DIAMETER);
    }

    private void drawScoreAndLives(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 30);
        g.drawString("Lives: " + lives, WIDTH - 100, 30);
    }

    private void updateGame() {
        ball.move();
        checkCollisions();
    }

    private void checkCollisions() {
        if (ball.getPositionX() <= 0 || ball.getPositionX() >= WIDTH - BALL_DIAMETER) {
            ball.bounceX();
        }
        if (ball.getPositionY() <= 0) {
            ball.bounceY();
        }
        if (ball.getPositionY() >= HEIGHT - BALL_DIAMETER) {
            lives--;
            if (lives == 0) {
                restartGame();
            } else {
                resetBall();
            }
        }

        if (checkPaddleCollision()) {
            ball.bounceY();
        }

        checkBrickCollision();
    }

    private boolean checkPaddleCollision() {
        return ball.getPositionX() + BALL_DIAMETER >= paddle.getPositionX() &&
               ball.getPositionX() <= paddle.getPositionX() + PADDLE_WIDTH &&
               ball.getPositionY() + BALL_DIAMETER >= paddle.getPositionY();
    }

    private void checkBrickCollision() {
        for (Brick brick : bricks) {
            if (!brick.isBroken() && checkCollision(brick)) {
                brick.breakBrick();
                ball.bounceY();
                score += 10;
            }
        }
    }

    private boolean checkCollision(Brick brick) {
        return ball.getPositionX() + BALL_DIAMETER >= brick.getX() &&
               ball.getPositionX() <= brick.getX() + BRICK_WIDTH &&
               ball.getPositionY() + BALL_DIAMETER >= brick.getY() &&
               ball.getPositionY() <= brick.getY() + BRICK_HEIGHT;
    }

    private void resetBall() {
        ball.setPosition(WIDTH / 2, HEIGHT / 2);
        ball.setVelocity(BALL_SPEED, -BALL_SPEED);
    }

    private void restartGame() {
        score = 0;
        lives = 3;
        bricks.clear();
        initializeGame();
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

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private class Brick {
        private final int x;
        private final int y;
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

    private class Paddle {
        private int positionX;

        public Paddle(int positionX, int positionY) {
            this.positionX = positionX;
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return HEIGHT - PADDLE_HEIGHT - 10;
        }

        public void moveLeft() {
            if (positionX > 0) {
                positionX -= 10;
            }
        }

        public void moveRight() {
            if (positionX < WIDTH - PADDLE_WIDTH) {
                positionX += 10;
            }
        }
    }

    private class Ball {
        private int positionX;
        private int positionY;
        private int velocityX;
        private int velocityY;

        public Ball(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
            this.velocityX = BALL_SPEED;
            this.velocityY = -BALL_SPEED;
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public void setPosition(int x, int y) {
            this.positionX = x;
            this.positionY = y;
        }

        public void setVelocity(int vx, int vy) {
            this.velocityX = vx;
            this.velocityY = vy;
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void bounceX() {
            velocityX = -velocityX;
        }

        public void bounceY() {
            velocityY = -velocityY;
        }
    }
}