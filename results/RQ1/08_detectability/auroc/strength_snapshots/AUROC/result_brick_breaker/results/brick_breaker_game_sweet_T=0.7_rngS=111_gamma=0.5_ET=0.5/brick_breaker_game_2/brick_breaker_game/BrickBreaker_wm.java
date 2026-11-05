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
    private static final int BRICK_COLUMNS = 10;
    private static final int BRICK_WIDTH = (WIDTH - 20) / BRICK_COLUMNS;
    private static final int BRICK_HEIGHT = 20;
    private static final int INITIAL_LIVES = 3;
    private static final int INITIAL_SCORE = 0;

    private int score;
    private int lives;
    private ArrayList<Brick> bricks;
    private Paddle paddle;
    private Ball ball;
    private Timer timer;

    public BrickBreaker() {
        initializeGame();
        addKeyListener(this);
        setFocusable(true);
        timer = new Timer(10, this);
        timer.start();
    }

    private void initializeGame() {
        score = INITIAL_SCORE;
        lives = INITIAL_LIVES;
        bricks = new ArrayList<>();
        paddle = new Paddle(WIDTH / 2 - PADDLE_WIDTH / 2, HEIGHT - PADDLE_HEIGHT - 20, PADDLE_WIDTH, PADDLE_HEIGHT);
        ball = new Ball(WIDTH / 2, HEIGHT / 2, BALL_SIZE, BALL_SIZE);
        createBricks();
    }

    private void createBricks() {
        for (int row = 0; row < BRICK_ROWS; row++) {
            for (int col = 0; col < BRICK_COLUMNS; col++) {
                int x = 10 + col * BRICK_WIDTH;
                int y = 50 + row * BRICK_HEIGHT;
                bricks.add(new Brick(x, y, BRICK_WIDTH, BRICK_HEIGHT));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGame(g);
    }

    private void drawGame(Graphics g) {
        drawScore(g);
        drawLives(g);
        drawPaddle(g);
        drawBall(g);
        drawBricks(g);
    }

    private void drawScore(Graphics g) {
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 20, 30);
    }

    private void drawLives(Graphics g) {
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Lives: " + lives, WIDTH - 120, 30);
    }

    private void drawPaddle(Graphics g) {
        g.setColor(Color.BLUE);
        g.fillRect(paddle.positionX, paddle.positionY, paddle.width, paddle.height);
    }

    private void drawBall(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(ball.positionX, ball.positionY, ball.width, ball.height);
    }

    private void drawBricks(Graphics g) {
        g.setColor(Color.GREEN);
        for (Brick brick : bricks) {
            if (!brick.isBroken) {
                g.fillRect(brick.positionX, brick.positionY, brick.width, brick.height);
            }
        }
    }

    private void updateGame() {
        ball.move();
        checkCollisions();
    }

    private void checkCollisions() {
        // Check collision with walls
        if (ball.positionX <= 0 || ball.positionX >= WIDTH - ball.width) {
            ball.bounceHorizontal();
        }
        if (ball.positionY <= 0) {
            ball.bounceVertical();
        } else if (ball.positionY >= HEIGHT - ball.height) {
            lives--;
            if (lives == 0) {
                restartGame();
            } else {
                ball.resetPosition();
            }
        }

        // Check collision with paddle
        if (ball.intersects(paddle)) {
            ball.bounceVertical();
        }

        // Check collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isBroken && ball.intersects(brick)) {
                brick.breakBrick();
                score += 10;
                ball.bounceVertical();
            }
        }
    }

    private void restartGame() {
        initializeGame();
        repaint();
    }

    public void startGame() {
        // Start the game loop
        timer.start();
    }

    public void runTests() {
        // Implement test cases here
        System.out.println("Running tests...");
        // Example test: Check if ball bounces correctly off the walls
        ball.positionX = 0;
        ball.velocityX = -1;
        ball.move();
        assert ball.velocityX == 1 : "Ball did not bounce horizontally";

        ball.positionY = 0;
        ball.velocityY = -1;
        ball.move();
        assert ball.velocityY == 1 : "Ball did not bounce vertically";

        System.out.println("All tests passed.");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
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

    public static void main(String[] args) {
        JFrame frame = new JFrame("Brick Breaker Game");
        BrickBreaker game = new BrickBreaker();
        frame.add(game);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        // Uncomment the line below to run tests
        // game.runTests();
    }

    class Brick {
        int positionX;
        int positionY;
        int width;
        int height;
        boolean isBroken;

        Brick(int x, int y, int w, int h) {
            positionX = x;
            positionY = y;
            width = w;
            height = h;
            isBroken = false;
        }

        void breakBrick() {
            isBroken = true;
        }
    }

    class Paddle {
        int positionX;
        int positionY;
        int width;
        int height;
        int speed = 10;

        Paddle(int x, int y, int w, int h) {
            positionX = x;
            positionY = y;
            width = w;
            height = h;
        }

        void moveLeft() {
            if (positionX > 0) {
                positionX -= speed;
            }
        }

        void moveRight() {
            if (positionX < WIDTH - width) {
                positionX += speed;
            }
        }
    }

    class Ball {
        int positionX;
        int positionY;
        int width;
        int height;
        int velocityX = 2;
        int velocityY = 2;

        Ball(int x, int y, int w, int h) {
            positionX = x;
            positionY = y;
            width = w;
            height = h;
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

        boolean intersects(Rectangle rect) {
            return new Rectangle(positionX, positionY, width, height).intersects(rect);
        }

        void resetPosition() {
            positionX = WIDTH / 2;
            positionY = HEIGHT / 2;
        }
    }
}