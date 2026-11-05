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
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int PADDLE_WIDTH = 100;
    private static final int PADDLE_HEIGHT = 10;
    private static final int BALL_DIAMETER = 15;
    private static final int BALL_SPEED = 3;
    private static final int PADDLE_SPEED = 5;
    private static final int INITIAL_LIVES = 3;

    private Timer timer;
    private int score;
    private int lives;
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
        frame.setResizable(false);
    }

    public BrickBreaker() {
        initializeGame();
        addKeyListener(this);
        setFocusable(true);
        timer = new Timer(10, this);
        timer.start();
    }

    private void initializeGame() {
        score = 0;
        lives = INITIAL_LIVES;
        bricks = new ArrayList<>();
        createBricks();
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 10);
        ball = new Ball(WIDTH / 2 - BALL_DIAMETER / 2, HEIGHT / 2 - BALL_DIAMETER / 2);
    }

    private void createBricks() {
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 5; j++) {
                bricks.add(new Brick(i * (BRICK_WIDTH + 5) + 30, j * (BRICK_HEIGHT + 5) + 50));
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        repaint();
    }

    private void updateGame() {
        ball.move();
        if (ball.getPositionY() > HEIGHT) {
            lives--;
            if (lives == 0) {
                restartGame();
            } else {
                ball.resetPosition(WIDTH / 2 - BALL_DIAMETER / 2, HEIGHT / 2 - BALL_DIAMETER / 2);
            }
        }
    }

    private void checkCollisions() {
        Rectangle ballRect = new Rectangle(ball.getPositionX(), ball.getPositionY(), BALL_DIAMETER, BALL_DIAMETER);
        Rectangle paddleRect = new Rectangle(paddle.getPositionX(), paddle.getPositionY(), PADDLE_WIDTH, PADDLE_HEIGHT);

        if (ballRect.intersects(paddleRect)) {
            ball.bounceY();
        }

        for (Brick brick : bricks) {
            Rectangle brickRect = new Rectangle(brick.getPositionX(), brick.getPositionY(), BRICK_WIDTH, BRICK_HEIGHT);
            if (ballRect.intersects(brickRect)) {
                brick.breakBrick();
                bricks.remove(brick);
                ball.bounceY();
                score++;
                break;
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        g.setColor(Color.GRAY);
        g.fillRect(0, 0, WIDTH, HEIGHT);

        g.setColor(Color.BLUE);
        for (Brick brick : bricks) {
            if (!brick.isBroken()) {
                g.fillRect(brick.getPositionX(), brick.getPositionY(), BRICK_WIDTH, BRICK_HEIGHT);
            }
        }

        g.setColor(Color.GREEN);
        g.fillRect(paddle.getPositionX(), paddle.getPositionY(), PADDLE_WIDTH, PADDLE_HEIGHT);

        g.setColor(Color.RED);
        g.fillOval(ball.getPositionX(), ball.getPositionY(), BALL_DIAMETER, BALL_DIAMETER);

        g.setColor(Color.WHITE);
        g.drawString("Score: " + score, 10, 20);
        g.drawString("Lives: " + lives, WIDTH - 70, 20);
    }

    private void restartGame() {
        initializeGame();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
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
        private int positionX;
        private int positionY;
        private boolean isBroken;

        public Brick(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.isBroken = false;
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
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

        public Paddle(int x, int y) {
            this.positionX = x;
            this.positionY = y;
        }

        public int getPositionX() {
            return positionX;
        }

        public int getPositionY() {
            return positionY;
        }

        public void moveLeft() {
            if (positionX > 0) {
                positionX -= PADDLE_SPEED;
            }
        }

        public void moveRight() {
            if (positionX < WIDTH - PADDLE_WIDTH) {
                positionX += PADDLE_SPEED;
            }
        }
    }

    class Ball {
        private int positionX;
        private int positionY;
        private int velocityX;
        private int velocityY;

        public Ball(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.velocityX = BALL_SPEED;
            this.velocityY = BALL_SPEED;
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

            if (positionX <= 0 || positionX >= WIDTH - BALL_DIAMETER) {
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

        public void resetPosition(int x, int y) {
            this.positionX = x;
            this.positionY = y;
            this.velocityX = BALL_SPEED;
            this.velocityY = BALL_SPEED;
        }
    }
}