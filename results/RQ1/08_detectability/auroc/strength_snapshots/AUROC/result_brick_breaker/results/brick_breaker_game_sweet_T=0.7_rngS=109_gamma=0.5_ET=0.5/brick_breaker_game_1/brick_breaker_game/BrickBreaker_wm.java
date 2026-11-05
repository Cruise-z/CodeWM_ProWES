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
        frame.addKeyListener(game);
        frame.setFocusable(true);
        frame.requestFocus();
        game.startGame();
    }

    public BrickBreaker() {
        initializeBricks();
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - 50);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);
        timer = new Timer(10, this);
    }

    private void initializeBricks() {
        bricks.clear();
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLS; col++) {
                int x = 10 + col * BRICK_WIDTH;
                int y = 50 + row * BRICK_HEIGHT;
                bricks.add(new Brick(x, y));
            }
        }
    }

    public void startGame() {
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        drawGame();
    }

    private void updateGame() {
        ball.move();
        if (ball.getPositionY() > HEIGHT) {
            lives--;
            if (lives == 0) {
                timer.stop();
                JOptionPane.showMessageDialog(this, "Game Over! Your Score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
                restartGame();
            } else {
                ball.resetPosition();
            }
        }
    }

    private void checkCollisions() {
        // Check collision with paddle
        if (ball.getPositionY() + BALL_SIZE >= paddle.getPositionY() &&
            ball.getPositionX() + BALL_SIZE >= paddle.getPositionX() &&
            ball.getPositionX() <= paddle.getPositionX() + PADDLE_WIDTH) {
            ball.bounceY();
        }

        // Check collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken() &&
                ball.getPositionX() + BALL_SIZE > brick.getX() &&
                ball.getPositionX() < brick.getX() + BRICK_WIDTH &&
                ball.getPositionY() + BALL_SIZE > brick.getY() &&
                ball.getPositionY() < brick.getY() + BRICK_HEIGHT) {
                brick.breakBrick();
                ball.bounceY();
                score += 10;
            }
        }

        // Remove broken bricks
        bricks.removeIf(Brick::isBroken);

        // Check if all bricks are broken
        if (bricks.isEmpty()) {
            timer.stop();
            JOptionPane.showMessageDialog(this, "Congratulations! You won! Your Score: " + score, "Victory!", JOptionPane.YES_NO_OPTION);
            restartGame();
        }
    }

    private void drawGame() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawPaddle(g);
        drawBall(g);
        drawBricks(g);
        drawScoreAndLives(g);
    }

    private void drawPaddle(Graphics g) {
        g.setColor(Color.BLUE);
        g.fillRect(paddle.getPositionX(), paddle.getPositionY(), PADDLE_WIDTH, PADDLE_HEIGHT);
    }

    private void drawBall(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(ball.getPositionX(), ball.getPositionY(), BALL_SIZE, BALL_SIZE);
    }

    private void drawBricks(Graphics g) {
        g.setColor(Color.GREEN);
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g.fillRect(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT);
            }
        }
    }

    private void drawScoreAndLives(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 20, 30);
        g.drawString("Lives: " + lives, WIDTH - 120, 30);
    }

    public void restartGame() {
        score = 0;
        lives = 3;
        initializeBricks();
        paddle.resetPosition();
        ball.resetPosition();
        timer.start();
    }

    public void runTests() {
        // Placeholder for self-tests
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

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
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
            this.isBroken = true;
        }
    }

    class Paddle {
        private int positionX;
        private static final int MOVE_SPEED = 20;

        public Paddle(int positionX, int positionY) {
            this.positionX = positionX;
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return HEIGHT - 50;
        }

        public void moveLeft() {
            positionX -= MOVE_SPEED;
            if (positionX < 0) {
                positionX = 0;
            }
        }

        public void moveRight() {
            positionX += MOVE_SPEED;
            if (positionX + PADDLE_WIDTH > WIDTH) {
                positionX = WIDTH - PADDLE_WIDTH;
            }
        }

        public void resetPosition() {
            positionX = WIDTH / 2 - PADDLE_WIDTH / 2;
        }
    }

    class Ball {
        private int positionX;
        private int positionY;
        private int velocityX;
        private int velocityY;

        public Ball(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
            this.velocityX = 2;
            this.velocityY = -2;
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

            if (positionX <= 0 || positionX + BALL_SIZE >= WIDTH) {
                bounceX();
            }
            if (positionY <= 0) {
                bounceY();
            }
        }

        public void bounceX() {
            velocityX = -velocityX;
        }

        public void bounceY() {
            velocityY = -velocityY;
        }

        public void resetPosition() {
            positionX = WIDTH / 2;
            positionY = HEIGHT / 2;
        }
    }
}