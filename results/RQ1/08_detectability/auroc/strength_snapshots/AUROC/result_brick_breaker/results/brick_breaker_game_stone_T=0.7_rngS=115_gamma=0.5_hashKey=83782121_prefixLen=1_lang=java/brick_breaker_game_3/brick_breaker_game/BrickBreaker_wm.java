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
    private static final int BRICK_WIDTH = 50;
    private static final int BRICK_HEIGHT = 20;
    private static final int ROWS = 5;
    private static final int COLS = 14;

    private int score = 0;
    private int lives = 3;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    public BrickBreaker() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        bricks = new ArrayList<>();
        initializeBricks();
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2 - BALL_DIAMETER / 2, HEIGHT / 2 - BALL_DIAMETER / 2);

        timer = new Timer(10, this);
        timer.start();
    }

    private void initializeBricks() {
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                int x = j * (BRICK_WIDTH + 5) + 30;
                int y = i * (BRICK_HEIGHT + 5) + 50;
                bricks.add(new Brick(x, y));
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
            if (!brick.isBroken) {
                g.setColor(Color.BLUE);
                g.fillRect(brick.x, brick.y, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }

    private void drawPaddle(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(paddle.positionX, HEIGHT - PADDLE_HEIGHT - 10, PADDLE_WIDTH, PADDLE_HEIGHT);
    }

    private void drawBall(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(ball.positionX, ball.positionY, BALL_DIAMETER, BALL_DIAMETER);
    }

    private void drawScoreAndLives(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 18));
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
        if (ball.positionY + BALL_DIAMETER >= HEIGHT) {
            lives--;
            if (lives == 0) {
                timer.stop();
                JOptionPane.showMessageDialog(this, "Game Over! Score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
                restartGame();
            } else {
                ball.resetPosition();
            }
        }

        if (ball.positionY <= 0 || ball.positionX <= 0 || ball.positionX + BALL_DIAMETER >= WIDTH) {
            ball.bounceX();
        }

        if (ball.positionY + BALL_DIAMETER >= HEIGHT - PADDLE_HEIGHT - 10 && ball.positionY + BALL_DIAMETER <= HEIGHT - PADDLE_HEIGHT &&
                ball.positionX + BALL_DIAMETER >= paddle.positionX && ball.positionX <= paddle.positionX + PADDLE_WIDTH) {
            ball.bounceY();
        }

        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.intersects(brick)) {
                brick.breakBrick();
                ball.bounceY();
                score += 10;
            }
        }

        if (bricks.stream().allMatch(brick -> brick.isBroken)) {
            timer.stop();
            JOptionPane.showMessageDialog(this, "You Win! Score: " + score, "Victory", JOptionPane.YES_NO_OPTION);
            restartGame();
        }
    }

    private void restartGame() {
        bricks.clear();
        initializeBricks();
        paddle.resetPosition();
        ball.resetPosition();
        score = 0;
        lives = 3;
        timer.start();
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            paddle.leftPressed = true;
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            paddle.rightPressed = true;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            paddle.leftPressed = false;
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            paddle.rightPressed = false;
        }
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

    class Brick {
        int x, y;
        boolean isBroken;

        Brick(int x, int y) {
            this.x = x;
            this.y = y;
            this.isBroken = false;
        }

        void breakBrick() {
            isBroken = true;
        }

        Rectangle getBounds() {
            return new Rectangle(x, y, BRICK_WIDTH, BRICK_HEIGHT);
        }
    }

    class Paddle {
        int positionX;
        boolean leftPressed, rightPressed;

        Paddle(int x, int y) {
            this.positionX = x;
            this.leftPressed = false;
            this.rightPressed = false;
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

        void update() {
            if (leftPressed) {
                moveLeft();
            }
            if (rightPressed) {
                moveRight();
            }
        }

        void resetPosition() {
            positionX = WIDTH / 2 - PADDLE_WIDTH / 2;
        }
    }

    class Ball {
        int positionX, positionY;
        int velocityX = 2, velocityY = -2;

        Ball(int x, int y) {
            this.positionX = x;
            this.positionY = y;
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
        }

        boolean intersects(Brick brick) {
            return getBounds().intersects(brick.getBounds());
        }

        Rectangle getBounds() {
            return new Rectangle(positionX, positionY, BALL_DIAMETER, BALL_DIAMETER);
        }
    }
}