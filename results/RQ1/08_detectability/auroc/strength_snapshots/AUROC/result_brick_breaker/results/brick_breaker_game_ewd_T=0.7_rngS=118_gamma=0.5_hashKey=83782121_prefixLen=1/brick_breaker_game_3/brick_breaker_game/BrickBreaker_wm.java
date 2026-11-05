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
    private static final int BRICK_COLUMNS = 10;
    private static final int BRICK_WIDTH = (WIDTH - 50) / BRICK_COLUMNS;
    private static final int BRICK_HEIGHT = 20;

    private Timer timer;
    private int score = 0;
    private int lives = 3;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
    }

    public BrickBreaker() {
        setFocusable(true);
        addKeyListener(this);
        bricks = new ArrayList<>();
        initializeBricks();
        paddle = new Paddle((WIDTH - PADDLE_WIDTH) / 2, HEIGHT - PADDLE_HEIGHT - 50);
        ball = new Ball(WIDTH / 2, HEIGHT / 2, BALL_SPEED);
        timer = new Timer(10, this);
        timer.start();
    }

    private void initializeBricks() {
        bricks.clear();
        for (int i = 0; i < BRICK_ROWS; i++) {
            for (int j = 0; j < BRICK_COLUMNS; j++) {
                bricks.add(new Brick(j * BRICK_WIDTH + 25, i * BRICK_HEIGHT + 50));
            }
        }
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
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g.setColor(Color.RED);
                g.fillRect(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }

    private void drawPaddle(Graphics g) {
        g.setColor(Color.BLUE);
        g.fillRect(paddle.getPositionX(), HEIGHT - PADDLE_HEIGHT - 50, PADDLE_WIDTH, PADDLE_HEIGHT);
    }

    private void drawBall(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillOval(ball.getPositionX(), ball.getPositionY(), BALL_DIAMETER, BALL_DIAMETER);
    }

    private void drawScoreAndLives(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 14));
        g.drawString("Score: " + score, 10, 20);
        g.drawString("Lives: " + lives, WIDTH - 100, 20);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        repaint();
    }

    private void updateGame() {
        paddle.update();
        ball.move();
    }

    private void checkCollisions() {
        if (ball.getPositionX() <= 0 || ball.getPositionX() >= WIDTH - BALL_DIAMETER) {
            ball.reverseX();
        }
        if (ball.getPositionY() <= 0) {
            ball.reverseY();
        }
        if (ball.getPositionY() >= HEIGHT - BALL_DIAMETER) {
            lives--;
            if (lives == 0) {
                restartGame();
            } else {
                ball.resetPosition();
            }
        }

        if (ball.intersects(paddle)) {
            ball.reverseY();
        }

        bricks.removeIf(brick -> brick.intersects(ball) && brick.breakBrick());
        if (bricks.isEmpty()) {
            score += 100;
            initializeBricks();
        }
    }

    private void restartGame() {
        score = 0;
        lives = 3;
        initializeBricks();
        paddle.resetPosition();
        ball.resetPosition();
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

        public boolean intersects(Ball ball) {
            Rectangle brickRect = new Rectangle(x, y, BRICK_WIDTH, BRICK_HEIGHT);
            Rectangle ballRect = new Rectangle(ball.getPositionX(), ball.getPositionY(), BALL_DIAMETER, BALL_DIAMETER);
            return brickRect.intersects(ballRect);
        }

        public boolean breakBrick() {
            if (!isBroken) {
                isBroken = true;
                score += 10;
                return true;
            }
            return false;
        }
    }

    private class Paddle {
        private int positionX;

        public Paddle(int x, int y) {
            this.positionX = x;
        }

        public int getPositionX() {
            return positionX;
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

        public void update() {
            // Additional logic can be added here if needed
        }

        public void resetPosition() {
            positionX = (WIDTH - PADDLE_WIDTH) / 2;
        }
    }

    private class Ball {
        private int positionX;
        private int positionY;
        private int velocityX;
        private int velocityY;

        public Ball(int x, int y, int speed) {
            this.positionX = x;
            this.positionY = y;
            this.velocityX = speed;
            this.velocityY = -speed;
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

        public void reverseX() {
            velocityX = -velocityX;
        }

        public void reverseY() {
            velocityY = -velocityY;
        }

        public void bounce() {
            reverseX();
            reverseY();
        }

        public void resetPosition() {
            positionX = WIDTH / 2;
            positionY = HEIGHT / 2;
            velocityX = BALL_SPEED;
            velocityY = -BALL_SPEED;
        }

        public boolean intersects(Paddle paddle) {
            Rectangle ballRect = new Rectangle(positionX, positionY, BALL_DIAMETER, BALL_DIAMETER);
            Rectangle paddleRect = new Rectangle(paddle.getPositionX(), HEIGHT - PADDLE_HEIGHT - 50, PADDLE_WIDTH, PADDLE_HEIGHT);
            return ballRect.intersects(paddleRect);
        }
    }
}