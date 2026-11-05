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
        initGame();
    }

    private void initGame() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        bricks = new ArrayList<>();
        createBricks();

        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - 50);
        ball = new Ball(WIDTH / 2 - BALL_DIAMETER / 2, HEIGHT / 2);

        score = 0;
        lives = 3;

        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void createBricks() {
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLUMNS; col++) {
                int x = col * (BRICK_WIDTH + 5) + 30;
                int y = row * (BRICK_HEIGHT + 5) + 50;
                bricks.add(new Brick(x, y));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        drawPaddle(g);
        drawBall(g);
        drawBricks(g);
        drawScoreAndLives(g);
    }

    private void drawPaddle(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(paddle.positionX, HEIGHT - PADDLE_HEIGHT, PADDLE_WIDTH, PADDLE_HEIGHT);
    }

    private void drawBall(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(ball.positionX, ball.positionY, BALL_DIAMETER, BALL_DIAMETER);
    }

    private void drawBricks(Graphics g) {
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                g.setColor(Color.RED);
                g.fillRect(brick.x, brick.y, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }

    private void drawScoreAndLives(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 20, 30);
        g.drawString("Lives: " + lives, WIDTH - 120, 30);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        repaint();
    }

    private void updateGame() {
        ball.move();
        if (ball.positionY > HEIGHT) {
            lives--;
            if (lives == 0) {
                restartGame();
            } else {
                ball.resetPosition();
            }
        }
    }

    private void checkCollisions() {
        checkPaddleCollision();
        checkBrickCollision();
    }

    private void checkPaddleCollision() {
        if (ball.positionY + BALL_DIAMETER >= HEIGHT - PADDLE_HEIGHT &&
            ball.positionX + BALL_DIAMETER >= paddle.positionX &&
            ball.positionX <= paddle.positionX + PADDLE_WIDTH) {
            ball.bounceY();
        }
    }

    private void checkBrickCollision() {
        for (Brick brick : bricks) {
            if (!brick.isBroken &&
                ball.positionX + BALL_DIAMETER > brick.x &&
                ball.positionX < brick.x + BRICK_WIDTH &&
                ball.positionY + BALL_DIAMETER > brick.y &&
                ball.positionY < brick.y + BRICK_HEIGHT) {
                brick.breakBrick();
                ball.bounce();
                score += 10;
            }
        }
    }

    private void restartGame() {
        bricks.clear();
        createBricks();
        paddle.resetPosition();
        ball.resetPosition();
        score = 0;
        lives = 3;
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
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private class Brick {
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
    }

    private class Paddle {
        int positionX;

        Paddle(int positionX) {
            this.positionX = positionX;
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

    private class Ball {
        int positionX, positionY;
        int velocityX = 2, velocityY = -2;

        Ball(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
        }

        void move() {
            positionX += velocityX;
            positionY += velocityY;

            if (positionX <= 0 || positionX >= WIDTH - BALL_DIAMETER) {
                bounceX();
            }
            if (positionY <= 0) {
                bounceY();
            }
        }

        void bounceX() {
            velocityX = -velocityX;
        }

        void bounceY() {
            velocityY = -velocityY;
        }

        void resetPosition() {
            positionX = WIDTH / 2 - BALL_DIAMETER / 2;
            positionY = HEIGHT / 2;
        }
    }
}