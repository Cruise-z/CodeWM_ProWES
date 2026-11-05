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
    private static final int BALL_DIAMETER = 20;
    private static final int BRICK_WIDTH = 75;
    private static final int BRICK_HEIGHT = 20;
    private static final int ROWS = 5;
    private static final int COLS = 10;

    private int score = 0;
    private int lives = 3;
    private ArrayList<Brick> bricks = new ArrayList<>();
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    public BrickBreaker() {
        initializeGame();
        addKeyListener(this);
        setFocusable(true);
        setFocusTraversalKeysEnabled(false);
        timer = new Timer(10, this);
        timer.start();
    }

    private void initializeGame() {
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - 50);
        ball = new Ball(WIDTH / 2 - BALL_DIAMETER / 2, HEIGHT / 2 - BALL_DIAMETER / 2);
        createBricks();
    }

    private void createBricks() {
        bricks.clear();
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                bricks.add(new Brick(col * BRICK_WIDTH + 50, row * BRICK_HEIGHT + 50));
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

        if (lives == 0) {
            gameOver(g);
        } else if (bricks.isEmpty()) {
            winGame(g);
        }
    }

    private void drawPaddle(Graphics g) {
        g.setColor(Color.BLUE);
        g.fillRect(paddle.positionX, HEIGHT - PADDLE_HEIGHT, PADDLE_WIDTH, PADDLE_HEIGHT);
    }

    private void drawBall(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(ball.positionX, ball.positionY, BALL_DIAMETER, BALL_DIAMETER);
    }

    private void drawBricks(Graphics g) {
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                g.setColor(Color.GREEN);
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

    private void gameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        g.drawString("Game Over", WIDTH / 2 - 90, HEIGHT / 2);
    }

    private void winGame(Graphics g) {
        g.setColor(Color.GREEN);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        g.drawString("You Win!", WIDTH / 2 - 80, HEIGHT / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        checkCollisions();
        repaint();
    }

    private void updateGame() {
        if (lives > 0 && !bricks.isEmpty()) {
            ball.move();
        }
    }

    private void checkCollisions() {
        if (ball.positionX <= 0 || ball.positionX >= WIDTH - BALL_DIAMETER) {
            ball.bounceHorizontal();
        }
        if (ball.positionY <= 0) {
            ball.bounceVertical();
        }
        if (ball.positionY >= HEIGHT - BALL_DIAMETER) {
            lives--;
            restartGame();
        }

        Rectangle ballRect = new Rectangle(ball.positionX, ball.positionY, BALL_DIAMETER, BALL_DIAMETER);
        Rectangle paddleRect = new Rectangle(paddle.positionX, HEIGHT - PADDLE_HEIGHT, PADDLE_WIDTH, PADDLE_HEIGHT);

        if (ballRect.intersects(paddleRect)) {
            ball.bounceVertical();
        }

        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                Rectangle brickRect = new Rectangle(brick.getX(), brick.getY(), BRICK_WIDTH, BRICK_HEIGHT);
                if (ballRect.intersects(brickRect)) {
                    brick.breakBrick();
                    score += 10;
                    ball.bounceVertical();
                    break;
                }
            }
        }
    }

    private void restartGame() {
        ball = new Ball(WIDTH / 2 - BALL_DIAMETER / 2, HEIGHT / 2 - BALL_DIAMETER / 2);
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
        private int x;
        private int y;
        boolean isBroken = false;

        Brick(int x, int y) {
            this.x = x;
            this.y = y;
        }

        int getX() {
            return x;
        }

        int getY() {
            return y;
        }

        void breakBrick() {
            isBroken = true;
        }
    }

    class Paddle {
        int positionX;
        private static final int MOVE_DISTANCE = 10;

        Paddle(int positionX, int positionY) {
            this.positionX = positionX;
        }

        void moveLeft() {
            if (positionX > 0) {
                positionX -= MOVE_DISTANCE;
            }
        }

        void moveRight() {
            if (positionX < WIDTH - PADDLE_WIDTH) {
                positionX += MOVE_DISTANCE;
            }
        }
    }

    class Ball {
        int positionX;
        int positionY;
        private int velocityX = 2;
        private int velocityY = 2;

        Ball(int positionX, int positionY) {
            this.positionX = positionX;
            this.positionY = positionY;
        }

        void move() {
            positionX += velocityX;
            positionY += velocityY;
        }

        void bounceHorizontal() {
            velocityX = -velocityX;
        }

        void bounceVertical() {
            velocityY = -velocityY;
        }
    }
}