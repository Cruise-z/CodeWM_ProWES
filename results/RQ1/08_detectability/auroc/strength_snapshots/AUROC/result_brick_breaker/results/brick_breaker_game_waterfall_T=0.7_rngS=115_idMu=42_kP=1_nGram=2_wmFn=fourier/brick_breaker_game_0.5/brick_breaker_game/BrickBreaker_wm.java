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
    private static final int BRICK_WIDTH = 50;
    private static final int BRICK_HEIGHT = 20;
    private static final int ROWS = 5;
    private static final int COLS = 10;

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
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 20);
        ball = new Ball(WIDTH / 2 - BALL_DIAMETER / 2, HEIGHT / 2 - BALL_DIAMETER / 2);

        timer = new Timer(10, this);
        timer.start();
    }

    private void initializeBricks() {
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                int x = col * (BRICK_WIDTH + 5) + 30;
                int y = row * (BRICK_HEIGHT + 5) + 50;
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
                g.setColor(Color.RED);
                g.fillRect(brick.x, brick.y, BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }

    private void drawPaddle(Graphics g) {
        g.setColor(Color.BLUE);
        g.fillRect(paddle.positionX, HEIGHT - PADDLE_HEIGHT - 20, PADDLE_WIDTH, PADDLE_HEIGHT);
    }

    private void drawBall(Graphics g) {
        g.setColor(Color.WHITE);
        g.fillOval(ball.positionX, ball.positionY, BALL_DIAMETER, BALL_DIAMETER);
    }

    private void drawScoreAndLives(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 20, 30);
        g.drawString("Lives: " + lives, WIDTH - 100, 30);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        drawGame();
    }

    private void updateGame() {
        paddle.update();
        ball.move();
    }

    private void checkCollisions() {
        checkPaddleCollision();
        checkBrickCollision();
        checkWallCollision();
    }

    private void checkPaddleCollision() {
        if (ball.positionY + BALL_DIAMETER >= HEIGHT - PADDLE_HEIGHT - 20 &&
            ball.positionX + BALL_DIAMETER >= paddle.positionX &&
            ball.positionX <= paddle.positionX + PADDLE_WIDTH) {
            ball.bounce('y');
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
                ball.bounce('y');
                score += 10;
            }
        }
    }

    private void checkWallCollision() {
        if (ball.positionX <= 0 || ball.positionX + BALL_DIAMETER >= WIDTH) {
            ball.bounce('x');
        }
        if (ball.positionY <= 0) {
            ball.bounce('y');
        }
        if (ball.positionY + BALL_DIAMETER >= HEIGHT) {
            lives--;
            if (lives == 0) {
                restartGame();
            } else {
                ball.resetPosition();
            }
        }
    }

    private void drawGame() {
        repaint();
    }

    private void restartGame() {
        score = 0;
        lives = 3;
        bricks.clear();
        initializeBricks();
        paddle.resetPosition();
        ball.resetPosition();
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

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    private class Brick {
        int x;
        int y;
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
        private static final int VELOCITY = 10;

        Paddle(int positionX, int positionY) {
            this.positionX = positionX;
        }

        void moveLeft() {
            if (positionX > 0) {
                positionX -= VELOCITY;
            }
        }

        void moveRight() {
            if (positionX < WIDTH - PADDLE_WIDTH) {
                positionX += VELOCITY;
            }
        }

        void resetPosition() {
            positionX = WIDTH / 2 - PADDLE_WIDTH / 2;
        }

        void update() {
            // Update logic if needed
        }
    }

    private class Ball {
        int positionX;
        int positionY;
        int velocityX;
        int velocityY;

        Ball(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
            this.velocityX = 2;
            this.velocityY = 2;
        }

        void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        void bounce(char axis) {
            if (axis == 'x') {
                velocityX = -velocityX;
            } else if (axis == 'y') {
                velocityY = -velocityY;
            }
        }

        void resetPosition() {
            positionX = WIDTH / 2 - BALL_DIAMETER / 2;
            positionY = HEIGHT / 2 - BALL_DIAMETER / 2;
        }
    }
}