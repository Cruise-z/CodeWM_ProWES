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
    private static final int BRICK_WIDTH = 60;
    private static final int BRICK_HEIGHT = 20;
    private static final int BRICK_ROWS = 5;
    private static final int BRICK_COLS = 10;
    private static final int DELAY = 10;

    private int score = 0;
    private int lives = 3;
    private ArrayList<Brick> bricks = new ArrayList<>();
    private Paddle paddle;
    private Ball ball;
    private Timer timer;
    private boolean inGame = true;

    public BrickBreaker() {
        initBricks();
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - 50);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);

        addKeyListener(this);
        setFocusable(true);
        setFocusTraversalKeysEnabled(false);
        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void initBricks() {
        for (int i = 0; i < BRICK_ROWS; i++) {
            for (int j = 0; j < BRICK_COLS; j++) {
                bricks.add(new Brick(j * (BRICK_WIDTH + 5) + 30, i * (BRICK_HEIGHT + 5) + 50));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        if (inGame) {
            g.setColor(Color.GRAY);
            g.fillRect(0, 0, WIDTH, HEIGHT);

            g.setColor(Color.BLUE);
            g.fillRect(paddle.positionX, paddle.positionY, PADDLE_WIDTH, PADDLE_HEIGHT);

            g.setColor(Color.RED);
            g.fillOval(ball.positionX, ball.positionY, BALL_SIZE, BALL_SIZE);

            for (Brick brick : bricks) {
                if (!brick.isBroken) {
                    g.setColor(Color.GREEN);
                    g.fillRect(brick.positionX, brick.positionY, BRICK_WIDTH, BRICK_HEIGHT);
                }
            }

            g.setColor(Color.WHITE);
            g.drawString("Score: " + score, 30, 20);
            g.drawString("Lives: " + lives, WIDTH - 90, 20);
        } else {
            gameOver(g);
        }
    }

    private void gameOver(Graphics g) {
        String msg = "Game Over";
        Font small = new Font("Helvetica", Font.BOLD, 14);
        FontMetrics metr = this.getFontMetrics(small);

        g.setColor(Color.WHITE);
        g.setFont(small);
        g.drawString(msg, (WIDTH - metr.stringWidth(msg)) / 2, HEIGHT / 2);
    }

    public void actionPerformed(ActionEvent e) {
        if (inGame) {
            updateGame();
        }
        repaint();
    }

    private void updateGame() {
        ball.move();
        checkCollisions();
    }

    private void checkCollisions() {
        if (ball.positionY >= HEIGHT - BALL_SIZE) {
            lives--;
            if (lives == 0) {
                inGame = false;
            }
            ball.resetPosition();
        }

        if (ball.positionY <= 0) {
            ball.bounceVertical();
        }

        if (ball.positionX <= 0 || ball.positionX >= WIDTH - BALL_SIZE) {
            ball.bounceHorizontal();
        }

        Rectangle ballRect = new Rectangle(ball.positionX, ball.positionY, BALL_SIZE, BALL_SIZE);
        Rectangle paddleRect = new Rectangle(paddle.positionX, paddle.positionY, PADDLE_WIDTH, PADDLE_HEIGHT);

        if (ballRect.intersects(paddleRect)) {
            ball.bounceVertical();
        }

        for (Brick brick : bricks) {
            Rectangle brickRect = new Rectangle(brick.positionX, brick.positionY, BRICK_WIDTH, BRICK_HEIGHT);
            if (ballRect.intersects(brickRect)) {
                brick.breakBrick();
                score += 5;
                ball.bounceVertical();
                if (score == BRICK_ROWS * BRICK_COLS * 5) {
                    inGame = false;
                }
            }
        }
    }

    public void restartGame() {
        score = 0;
        lives = 3;
        initBricks();
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - 50);
        ball = new Ball(WIDTH / 2, HEIGHT / 2);
        inGame = true;
    }

    public void runTests() {
        // Placeholder for tests
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        if (key == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        }

        if (key == KeyEvent.VK_RIGHT) {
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
        boolean isBroken = false;

        public Brick(int x, int y) {
            positionX = x;
            positionY = y;
        }

        public void breakBrick() {
            isBroken = true;
        }
    }

    class Paddle {
        int positionX;
        int positionY;

        public Paddle(int x, int y) {
            positionX = x;
            positionY = y;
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
        int positionX;
        int positionY;
        int velocityX = 2;
        int velocityY = -2;

        public Ball(int x, int y) {
            positionX = x;
            positionY = y;
        }

        public void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        public void bounceHorizontal() {
            velocityX = -velocityX;
        }

        public void bounceVertical() {
            velocityY = -velocityY;
        }

        public void resetPosition() {
            positionX = WIDTH / 2;
            positionY = HEIGHT / 2;
            velocityX = 2;
            velocityY = -2;
        }
    }
}